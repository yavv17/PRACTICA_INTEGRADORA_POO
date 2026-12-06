package com.upiicsa.componentes;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Window;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
import javax.swing.SwingWorker;
import org.jdesktop.swingx.JXBusyLabel;

public class DialogoCarga extends JDialog {

    private static final Color COLOR_FONDO = new Color(8, 16, 35);
    private static final Color COLOR_TEXTO = new Color(182, 195, 199);

    private final JXBusyLabel indicadorCarga;
    private final JLabel lblMensaje;

    public DialogoCarga(Window propietario, String mensaje) {

        super(propietario, "Procesando...", ModalityType.APPLICATION_MODAL);

        indicadorCarga = new JXBusyLabel();
        lblMensaje = new JLabel(mensaje);

        configurarVentana();
        configurarComponentes();
    }

    private void configurarVentana() {

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setResizable(false);

        getContentPane().setBackground(COLOR_FONDO);
        getContentPane().setLayout(new BorderLayout());

        setPreferredSize(new Dimension(370, 145));
    }

    private void configurarComponentes() {

        JPanel panel = new JPanel(new BorderLayout(15, 0));
        panel.setBackground(COLOR_FONDO);

        panel.setBorder(
                BorderFactory.createEmptyBorder(25, 30, 25, 30)
        );

        // Indicador animado
        indicadorCarga.setPreferredSize(new Dimension(55, 55));
        indicadorCarga.setBusy(true);
        indicadorCarga.setOpaque(false);

        // Mensaje
        lblMensaje.setForeground(COLOR_TEXTO);
        lblMensaje.setFont(
                new Font("Sora", Font.BOLD, 15)
        );
        lblMensaje.setHorizontalAlignment(SwingConstants.CENTER);

        panel.add(indicadorCarga, BorderLayout.WEST);
        panel.add(lblMensaje, BorderLayout.CENTER);

        getContentPane().add(panel, BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(getOwner());
    }

    public <T> T ejecutar(Callable<T> tarea) throws Exception {

        if (!SwingUtilities.isEventDispatchThread()) {
            throw new IllegalStateException(
                    "El diálogo debe ejecutarse desde el hilo EDT."
            );
        }
        
        indicadorCarga.setBusy(true);

        SwingWorker<T, Void> trabajador = new SwingWorker<T, Void>() {

            @Override
            protected T doInBackground() throws Exception {
                return tarea.call();
            }

            @Override
            protected void done() {
                indicadorCarga.setBusy(false);
                dispose();
            }
        };

        // Iniciar el trabajo en segundo plano
        SwingUtilities.invokeLater(trabajador::execute);

        // Mostrar el diálogo modal
        setVisible(true);

        try {
            return trabajador.get();

        } catch (InterruptedException ex) {

            Thread.currentThread().interrupt();
            throw ex;

        } catch (ExecutionException ex) {

            Throwable causa = ex.getCause();

            if (causa instanceof Exception) {
                throw (Exception) causa;
            }

            if (causa instanceof Error) {
                throw (Error) causa;
            }

            throw new RuntimeException(causa);
        }
    }

    public void cambiarMensaje(String mensaje) {
        lblMensaje.setText(mensaje);
    }
}
