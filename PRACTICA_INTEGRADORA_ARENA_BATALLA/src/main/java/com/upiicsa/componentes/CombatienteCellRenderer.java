
package com.upiicsa.componentes;

import com.upiicsa.modelo.PersonajeBase;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.TableCellRenderer;
import java.awt.Image;
import com.upiicsa.utilidades.ImagenUtilidades;

public class CombatienteCellRenderer extends JPanel implements TableCellRenderer {

    private final JLabel lblAvatar;
    private final JLabel lblNombre;
    private final JLabel lblEstado;
    private final JLabel lblClaseNivel;
    private final ImagenUtilidades imagenUtilidades = new ImagenUtilidades();

    private final boolean esGanador;

    public CombatienteCellRenderer(boolean esGanador) {

        this.esGanador = esGanador;

        setLayout(new BorderLayout(10, 0));
        setOpaque(true);
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        // Avatar
        lblAvatar = new JLabel();
        lblAvatar.setHorizontalAlignment(SwingConstants.CENTER);
        lblAvatar.setPreferredSize(new Dimension(44, 44));
        lblAvatar.setOpaque(true);
        lblAvatar.setBackground(new Color(55, 65, 81));
        lblAvatar.setForeground(Color.WHITE);
        lblAvatar.setText("?");

        // Panel de información
        JPanel panelInformacion = new JPanel(new BorderLayout(0, 4));
        panelInformacion.setOpaque(false);

        // Nombre y estado
        JPanel panelSuperior = new JPanel(new FlowLayout(FlowLayout.LEFT, 7, 0));
        panelSuperior.setOpaque(false);

        lblNombre = new JLabel();
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));

        lblEstado = new JLabel();
        lblEstado.setFont(new Font("Segoe UI", Font.BOLD, 9));
        lblEstado.setOpaque(true);
        lblEstado.setBorder(
            BorderFactory.createEmptyBorder(3, 6, 3, 6)
        );

        panelSuperior.add(lblNombre);
        panelSuperior.add(lblEstado);

        // Clase y nivel
        lblClaseNivel = new JLabel();
        lblClaseNivel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblClaseNivel.setForeground(new Color(145, 155, 170));

        panelInformacion.add(panelSuperior, BorderLayout.NORTH);
        panelInformacion.add(lblClaseNivel, BorderLayout.SOUTH);

        add(lblAvatar, BorderLayout.WEST);
        add(panelInformacion, BorderLayout.CENTER);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable tabla,
            Object valor,
            boolean seleccionado,
            boolean tieneFoco,
            int fila,
            int columna) {

        // Colores de la celda
        Color fondo = seleccionado
                ? tabla.getSelectionBackground()
                : tabla.getBackground();

        Color texto = seleccionado
                ? tabla.getSelectionForeground()
                : tabla.getForeground();

        setBackground(fondo);
        lblNombre.setForeground(texto);

        // Configurar ganador
        if (valor instanceof PersonajeBase) {

            PersonajeBase personaje = (PersonajeBase) valor;

            lblNombre.setText(personaje.getNombre());
            lblClaseNivel.setText(personaje.getTipoClase());

            lblEstado.setText("VICTORIA");
            lblEstado.setForeground(new Color(34, 197, 94));
            lblEstado.setBackground(new Color(20, 65, 48));

            lblAvatar.setVisible(true);
            lblClaseNivel.setVisible(true);

            // Avatar
            lblAvatar.setIcon(null);
            lblAvatar.setText("?");

            if (personaje.getRutaImagen() != null
                    && !personaje.getRutaImagen().isBlank()) {

                ImageIcon icono = imagenUtilidades.escalarImagen(
                        personaje.getRutaImagen(),
                        44,
                        44
                );

                if (icono != null) {
                    lblAvatar.setIcon(icono);
                    lblAvatar.setText("");
                }
            }

        } // Configurar perdedor
        else if (valor instanceof String) {

            lblNombre.setText((String) valor);
            lblClaseNivel.setText("");

            lblEstado.setText("DERROTA");
            lblEstado.setForeground(new Color(248, 113, 113));
            lblEstado.setBackground(new Color(75, 35, 40));

            lblAvatar.setVisible(false);
            lblClaseNivel.setVisible(false);

            lblAvatar.setIcon(null);
            lblAvatar.setText("");

        } // Celda vacía o valor inesperado
        else {

            lblNombre.setText("");
            lblClaseNivel.setText("");
            lblEstado.setText("");

            lblAvatar.setVisible(true);
            lblClaseNivel.setVisible(true);

            lblAvatar.setIcon(null);
            lblAvatar.setText("?");
        }

        return this;
    }
    
}
