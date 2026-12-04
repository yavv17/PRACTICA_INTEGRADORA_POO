package com.upiicsa.vista;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.HistorialBatalla;
import com.upiicsa.modelo.PersonajeBase;
import com.upiicsa.persistencia.DTO.CombatientePodioDTO;
import com.upiicsa.componentes.BatallaCellRender;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.beans.PropertyChangeListener;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.swingx.JXMonthView;
import org.jdesktop.swingx.JXTableHeader;
import org.jdesktop.swingx.decorator.ColorHighlighter;
import org.jdesktop.swingx.decorator.HighlightPredicate;
import com.upiicsa.utilidades.FechaUtilidades;
import com.upiicsa.utilidades.ImagenUtilidades;
import javax.swing.SwingConstants;
import org.jdesktop.swingx.JXDatePicker;

public class PanelHistorialBatallas extends org.jdesktop.swingx.JXPanel {

    private final ImagenUtilidades imagenUtilidades = new ImagenUtilidades();
    private final FechaUtilidades fechaUtilidades = new FechaUtilidades();

    public PanelHistorialBatallas() {
        initComponents();
        configurarRenderizadores();
        configurarHeaderTabla();
        configurarEstiloTabla();
        configurarPanelHoy();
        configurarCalendario();
        configurarBotonDatePicker();
        configurarDatePicker();
    }

    public void setControlador(PropertyChangeListener listener) {
        DatePickerFiltroFecha.addPropertyChangeListener("date", listener);
    }

    public void agregarBatalla(
            String fechaHora,
            PersonajeBase ganador,
            PersonajeBase perdedor,
            int turnos,
            String resumen) {

        DefaultTableModel modelo
                = (DefaultTableModel) TableBitacora.getModel();

        modelo.addRow(new Object[]{
            fechaHora,
            ganador,
            perdedor,
            turnos,
            resumen
        });
    }

    public void refrescarTabla(List<HistorialBatalla> batallas,
            GestorArenaModelo modelo) {

        DefaultTableModel modeloTabla
                = (DefaultTableModel) TableBitacora.getModel();

        modeloTabla.setRowCount(0);

        for (HistorialBatalla batalla : batallas) {

            PersonajeBase ganador
                    = modelo.buscarPorId(batalla.getIdGanador());

            Object[] fila = {
                fechaUtilidades.fechaSqlAfechaNormal(
                batalla.getFechaRegistro()
                ),
                ganador,
                batalla.getNombrePerdedor(),
                batalla.getTurnosTotales(),
                batalla.getResumenCombate()
            };

            modeloTabla.addRow(fila);
        }
    }

    public void actualizarTotalBatallas(int totBatallas) {
        lblCantidadTotalDeBatallas.setText(
                String.valueOf(totBatallas)
        );
    }

    public void actualizarBatallaMasLarga(HistorialBatalla batalla) {

        if (batalla == null) {
            lblCantidadBatallaMasLarga.setText("Sin registros");
            return;
        }

        lblCantidadBatallaMasLarga.setText(
                String.valueOf(batalla.getTurnosTotales())
        );
    }

    public void actualizarPodio(List<CombatientePodioDTO> podio) {

        actualizarCombatienteTop(
                podio.size() > 0 ? podio.get(0) : null,
                lblAvatarCombatienteTop1,
                lblNombreCombatienteTop1,
                lblClaseCombatienteTop1,
                lblVictoriasCombatienteTop1
        );

        actualizarCombatienteTop(
                podio.size() > 1 ? podio.get(1) : null,
                lblAvatarCombatienteTop2,
                lblNombreCombatienteTop2,
                lblClaseCombatienteTop2,
                lblVictoriasCombatienteTop2
        );

        actualizarCombatienteTop(
                podio.size() > 2 ? podio.get(2) : null,
                lblAvatarCombatienteTop3,
                lblNombreCombatienteTop3,
                lblClaseCombatienteTop3,
                lblVictoriasCombatienteTop3
        );
    }

    private void actualizarCombatienteTop(
            CombatientePodioDTO combatiente,
            JLabel lblAvatar,
            JLabel lblNombre,
            JLabel lblClase,
            JLabel lblVictorias) {

        if (combatiente == null) {
            lblAvatar.setIcon(null);
            lblAvatar.setText("?");

            lblNombre.setText("Sin registros");
            lblClase.setText("");
            lblVictorias.setText("0");

            return;
        }

        PersonajeBase personaje = combatiente.getPersonaje();

        lblNombre.setText(personaje.getNombre());
        lblClase.setText(personaje.getTipoClase());
        lblVictorias.setText(
                String.valueOf(combatiente.getTotalVictorias())
        );

        lblAvatar.setIcon(null);
        lblAvatar.setText("?");

        String rutaImagen = personaje.getRutaImagen();

        if (rutaImagen != null && !rutaImagen.isBlank()) {

            int ancho = lblAvatar.getWidth();
            int alto = lblAvatar.getHeight();

            if (ancho <= 0) {
                ancho = lblAvatar.getPreferredSize().width;
            }

            if (alto <= 0) {
                alto = lblAvatar.getPreferredSize().height;
            }

            if (ancho > 0 && alto > 0) {
                ImageIcon imagen = imagenUtilidades.escalarImagen(
                        rutaImagen,
                        ancho,
                        alto
                );

                if (imagen != null) {
                    lblAvatar.setIcon(imagen);
                    lblAvatar.setText("");
                }
            }
        }
    }

    public void limpiarDatePicker() {
        DatePickerFiltroFecha.setDate(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoHistorialBatallas = new javax.swing.JScrollPane();
        PanelFondoHistorialBatallas = new javax.swing.JPanel();
        PanelPodio = new org.jdesktop.swingx.JXPanel();
        PanelPodio3 = new org.jdesktop.swingx.JXPanel();
        lblNumPodio3 = new org.jdesktop.swingx.JXLabel();
        PanelPodio2 = new org.jdesktop.swingx.JXPanel();
        lblNumPodio2 = new org.jdesktop.swingx.JXLabel();
        PanelPodio1 = new org.jdesktop.swingx.JXPanel();
        lblNumPodio1 = new org.jdesktop.swingx.JXLabel();
        lblHistorialDeBatallas1 = new org.jdesktop.swingx.JXLabel();
        JPanelFondoTercerLugarCombatiente = new org.jdesktop.swingx.JXPanel();
        lblAvatarCombatienteTop3 = new javax.swing.JLabel();
        lblNombreCombatienteTop3 = new javax.swing.JLabel();
        lblClaseCombatienteTop3 = new javax.swing.JLabel();
        lblVictoriasCombatienteTop3 = new javax.swing.JLabel();
        JPanelFondoPrimerLugarCombatiente = new org.jdesktop.swingx.JXPanel();
        lblAvatarCombatienteTop1 = new javax.swing.JLabel();
        lblNombreCombatienteTop1 = new javax.swing.JLabel();
        lblClaseCombatienteTop1 = new javax.swing.JLabel();
        lblVictoriasCombatienteTop1 = new javax.swing.JLabel();
        JPanelFondoSegundoLugarCombatiente = new org.jdesktop.swingx.JXPanel();
        lblAvatarCombatienteTop2 = new javax.swing.JLabel();
        lblNombreCombatienteTop2 = new javax.swing.JLabel();
        lblClaseCombatienteTop2 = new javax.swing.JLabel();
        lblVictoriasCombatienteTop2 = new javax.swing.JLabel();
        PanelFondoTituloHistorialBatallas = new org.jdesktop.swingx.JXPanel();
        lblHistorialDeBatallas = new org.jdesktop.swingx.JXLabel();
        PanelBitacora = new org.jdesktop.swingx.JXPanel();
        lblBitacora = new org.jdesktop.swingx.JXLabel();
        ScrollPaneTablaBitacora = new javax.swing.JScrollPane();
        TableBitacora = new org.jdesktop.swingx.JXTable();
        lblFiltrarPorFecha = new org.jdesktop.swingx.JXLabel();
        DatePickerFiltroFecha = new org.jdesktop.swingx.JXDatePicker();
        jXLabel2 = new org.jdesktop.swingx.JXLabel();
        jXLabel3 = new org.jdesktop.swingx.JXLabel();
        jXPanel1 = new org.jdesktop.swingx.JXPanel();
        lblTotalBatallasRegistradas = new org.jdesktop.swingx.JXLabel();
        lblCantidadTotalDeBatallas = new org.jdesktop.swingx.JXLabel();
        jXLabel5 = new org.jdesktop.swingx.JXLabel();
        jXPanel2 = new org.jdesktop.swingx.JXPanel();
        lblBatallaMasLarga = new org.jdesktop.swingx.JXLabel();
        lblCantidadBatallaMasLarga = new org.jdesktop.swingx.JXLabel();
        jXLabel1 = new org.jdesktop.swingx.JXLabel();
        jXLabel4 = new org.jdesktop.swingx.JXLabel();

        setBackground(new java.awt.Color(7, 15, 34));
        setRequestFocusEnabled(false);

        ScrollPaneFondoHistorialBatallas.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoHistorialBatallas.setBorder(null);
        ScrollPaneFondoHistorialBatallas.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoHistorialBatallas.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        PanelFondoHistorialBatallas.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoHistorialBatallas.setPreferredSize(new java.awt.Dimension(1450, 1000));

        PanelPodio.setBackground(new java.awt.Color(19, 27, 46));

        PanelPodio3.setBackground(new java.awt.Color(152, 99, 66));

        lblNumPodio3.setForeground(new java.awt.Color(255, 255, 255));
        lblNumPodio3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNumPodio3.setText("3");
        lblNumPodio3.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout PanelPodio3Layout = new javax.swing.GroupLayout(PanelPodio3);
        PanelPodio3.setLayout(PanelPodio3Layout);
        PanelPodio3Layout.setHorizontalGroup(
            PanelPodio3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNumPodio3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelPodio3Layout.setVerticalGroup(
            PanelPodio3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPodio3Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblNumPodio3, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        PanelPodio2.setBackground(new java.awt.Color(100, 116, 139));

        lblNumPodio2.setForeground(new java.awt.Color(255, 255, 255));
        lblNumPodio2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNumPodio2.setText("2");
        lblNumPodio2.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout PanelPodio2Layout = new javax.swing.GroupLayout(PanelPodio2);
        PanelPodio2.setLayout(PanelPodio2Layout);
        PanelPodio2Layout.setHorizontalGroup(
            PanelPodio2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNumPodio2, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
        );
        PanelPodio2Layout.setVerticalGroup(
            PanelPodio2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPodio2Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblNumPodio2, javax.swing.GroupLayout.PREFERRED_SIZE, 109, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        PanelPodio1.setBackground(new java.awt.Color(184, 137, 50));

        lblNumPodio1.setForeground(new java.awt.Color(255, 255, 255));
        lblNumPodio1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNumPodio1.setText("1");
        lblNumPodio1.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout PanelPodio1Layout = new javax.swing.GroupLayout(PanelPodio1);
        PanelPodio1.setLayout(PanelPodio1Layout);
        PanelPodio1Layout.setHorizontalGroup(
            PanelPodio1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblNumPodio1, javax.swing.GroupLayout.DEFAULT_SIZE, 250, Short.MAX_VALUE)
        );
        PanelPodio1Layout.setVerticalGroup(
            PanelPodio1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPodio1Layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(lblNumPodio1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        lblHistorialDeBatallas1.setForeground(new java.awt.Color(218, 226, 253));
        lblHistorialDeBatallas1.setText("Podio de campeones");
        lblHistorialDeBatallas1.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        JPanelFondoTercerLugarCombatiente.setBackground(new java.awt.Color(19, 27, 46));

        lblAvatarCombatienteTop3.setForeground(new java.awt.Color(255, 255, 255));
        lblAvatarCombatienteTop3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvatarCombatienteTop3.setText("Imagen");

        lblNombreCombatienteTop3.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreCombatienteTop3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreCombatienteTop3.setText("Nombre ");

        lblClaseCombatienteTop3.setForeground(new java.awt.Color(255, 255, 255));
        lblClaseCombatienteTop3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblClaseCombatienteTop3.setText("Clase");

        lblVictoriasCombatienteTop3.setForeground(new java.awt.Color(255, 255, 255));
        lblVictoriasCombatienteTop3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVictoriasCombatienteTop3.setText("V: ");

        javax.swing.GroupLayout JPanelFondoTercerLugarCombatienteLayout = new javax.swing.GroupLayout(JPanelFondoTercerLugarCombatiente);
        JPanelFondoTercerLugarCombatiente.setLayout(JPanelFondoTercerLugarCombatienteLayout);
        JPanelFondoTercerLugarCombatienteLayout.setHorizontalGroup(
            JPanelFondoTercerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoTercerLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPanelFondoTercerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvatarCombatienteTop3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNombreCombatienteTop3, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 238, Short.MAX_VALUE)
                    .addComponent(lblClaseCombatienteTop3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblVictoriasCombatienteTop3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        JPanelFondoTercerLugarCombatienteLayout.setVerticalGroup(
            JPanelFondoTercerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoTercerLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAvatarCombatienteTop3, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNombreCombatienteTop3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblClaseCombatienteTop3)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblVictoriasCombatienteTop3)
                .addContainerGap(19, Short.MAX_VALUE))
        );

        JPanelFondoPrimerLugarCombatiente.setBackground(new java.awt.Color(19, 27, 46));

        lblAvatarCombatienteTop1.setForeground(new java.awt.Color(255, 255, 255));
        lblAvatarCombatienteTop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvatarCombatienteTop1.setText("Imagen");

        lblNombreCombatienteTop1.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreCombatienteTop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreCombatienteTop1.setText("Nombre ");

        lblClaseCombatienteTop1.setForeground(new java.awt.Color(255, 255, 255));
        lblClaseCombatienteTop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblClaseCombatienteTop1.setText("Clase");

        lblVictoriasCombatienteTop1.setForeground(new java.awt.Color(255, 255, 255));
        lblVictoriasCombatienteTop1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVictoriasCombatienteTop1.setText("V: ");

        javax.swing.GroupLayout JPanelFondoPrimerLugarCombatienteLayout = new javax.swing.GroupLayout(JPanelFondoPrimerLugarCombatiente);
        JPanelFondoPrimerLugarCombatiente.setLayout(JPanelFondoPrimerLugarCombatienteLayout);
        JPanelFondoPrimerLugarCombatienteLayout.setHorizontalGroup(
            JPanelFondoPrimerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoPrimerLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPanelFondoPrimerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvatarCombatienteTop1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNombreCombatienteTop1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(lblClaseCombatienteTop1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblVictoriasCombatienteTop1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        JPanelFondoPrimerLugarCombatienteLayout.setVerticalGroup(
            JPanelFondoPrimerLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoPrimerLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAvatarCombatienteTop1, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNombreCombatienteTop1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblClaseCombatienteTop1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblVictoriasCombatienteTop1)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        JPanelFondoSegundoLugarCombatiente.setBackground(new java.awt.Color(19, 27, 46));

        lblAvatarCombatienteTop2.setForeground(new java.awt.Color(255, 255, 255));
        lblAvatarCombatienteTop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblAvatarCombatienteTop2.setText("Imagen");

        lblNombreCombatienteTop2.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreCombatienteTop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreCombatienteTop2.setText("Nombre ");

        lblClaseCombatienteTop2.setForeground(new java.awt.Color(255, 255, 255));
        lblClaseCombatienteTop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblClaseCombatienteTop2.setText("Clase");

        lblVictoriasCombatienteTop2.setForeground(new java.awt.Color(255, 255, 255));
        lblVictoriasCombatienteTop2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblVictoriasCombatienteTop2.setText("V: ");

        javax.swing.GroupLayout JPanelFondoSegundoLugarCombatienteLayout = new javax.swing.GroupLayout(JPanelFondoSegundoLugarCombatiente);
        JPanelFondoSegundoLugarCombatiente.setLayout(JPanelFondoSegundoLugarCombatienteLayout);
        JPanelFondoSegundoLugarCombatienteLayout.setHorizontalGroup(
            JPanelFondoSegundoLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoSegundoLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(JPanelFondoSegundoLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblAvatarCombatienteTop2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblNombreCombatienteTop2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                    .addComponent(lblClaseCombatienteTop2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblVictoriasCombatienteTop2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        JPanelFondoSegundoLugarCombatienteLayout.setVerticalGroup(
            JPanelFondoSegundoLugarCombatienteLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(JPanelFondoSegundoLugarCombatienteLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblAvatarCombatienteTop2, javax.swing.GroupLayout.PREFERRED_SIZE, 65, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblNombreCombatienteTop2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblClaseCombatienteTop2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblVictoriasCombatienteTop2)
                .addContainerGap(7, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PanelPodioLayout = new javax.swing.GroupLayout(PanelPodio);
        PanelPodio.setLayout(PanelPodioLayout);
        PanelPodioLayout.setHorizontalGroup(
            PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelPodioLayout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblHistorialDeBatallas1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(PanelPodioLayout.createSequentialGroup()
                        .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(JPanelFondoSegundoLugarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(PanelPodio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(PanelPodio1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(JPanelFondoPrimerLugarCombatiente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(PanelPodio3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(JPanelFondoTercerLugarCombatiente, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap(79, Short.MAX_VALUE))
        );
        PanelPodioLayout.setVerticalGroup(
            PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelPodioLayout.createSequentialGroup()
                .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PanelPodioLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(lblHistorialDeBatallas1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                        .addComponent(JPanelFondoSegundoLugarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(PanelPodio2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelPodioLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PanelPodioLayout.createSequentialGroup()
                                .addComponent(JPanelFondoTercerLugarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(PanelPodio3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelPodioLayout.createSequentialGroup()
                                .addComponent(JPanelFondoPrimerLugarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(PanelPodio1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                .addContainerGap())
        );

        PanelFondoTituloHistorialBatallas.setBackground(new java.awt.Color(19, 27, 46));

        lblHistorialDeBatallas.setForeground(new java.awt.Color(218, 226, 253));
        lblHistorialDeBatallas.setText("Historial de Batallas ");
        lblHistorialDeBatallas.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout PanelFondoTituloHistorialBatallasLayout = new javax.swing.GroupLayout(PanelFondoTituloHistorialBatallas);
        PanelFondoTituloHistorialBatallas.setLayout(PanelFondoTituloHistorialBatallasLayout);
        PanelFondoTituloHistorialBatallasLayout.setHorizontalGroup(
            PanelFondoTituloHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloHistorialBatallasLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblHistorialDeBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelFondoTituloHistorialBatallasLayout.setVerticalGroup(
            PanelFondoTituloHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoTituloHistorialBatallasLayout.createSequentialGroup()
                .addComponent(lblHistorialDeBatallas, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                .addContainerGap())
        );

        PanelBitacora.setBackground(new java.awt.Color(19, 27, 46));

        lblBitacora.setForeground(new java.awt.Color(218, 226, 253));
        lblBitacora.setText("Bitácora de Encuentros Recientes");
        lblBitacora.setFont(new java.awt.Font("Sora", 1, 14)); // NOI18N

        TableBitacora.setBackground(new java.awt.Color(28, 36, 55));
        TableBitacora.setForeground(new java.awt.Color(93, 136, 151));
        TableBitacora.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Fecha y Hora", "Ganador", "Perdedor", "Turnos", "Resumen "
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TableBitacora.setToolTipText("");
        TableBitacora.setAutoscrolls(false);
        TableBitacora.setColumnControlVisible(true);
        TableBitacora.setHorizontalScrollEnabled(true);
        TableBitacora.setRowHeight(65);
        ScrollPaneTablaBitacora.setViewportView(TableBitacora);
        if (TableBitacora.getColumnModel().getColumnCount() > 0) {
            TableBitacora.getColumnModel().getColumn(0).setMinWidth(160);
            TableBitacora.getColumnModel().getColumn(0).setPreferredWidth(160);
            TableBitacora.getColumnModel().getColumn(0).setMaxWidth(160);
            TableBitacora.getColumnModel().getColumn(1).setMinWidth(350);
            TableBitacora.getColumnModel().getColumn(1).setPreferredWidth(210);
            TableBitacora.getColumnModel().getColumn(1).setMaxWidth(490);
            TableBitacora.getColumnModel().getColumn(2).setMinWidth(210);
            TableBitacora.getColumnModel().getColumn(2).setPreferredWidth(105);
            TableBitacora.getColumnModel().getColumn(2).setMaxWidth(210);
            TableBitacora.getColumnModel().getColumn(3).setMinWidth(100);
            TableBitacora.getColumnModel().getColumn(3).setPreferredWidth(55);
            TableBitacora.getColumnModel().getColumn(3).setMaxWidth(120);
            TableBitacora.getColumnModel().getColumn(4).setMinWidth(450);
            TableBitacora.getColumnModel().getColumn(4).setPreferredWidth(350);
            TableBitacora.getColumnModel().getColumn(4).setMaxWidth(550);
        }

        lblFiltrarPorFecha.setForeground(new java.awt.Color(134, 137, 125));
        lblFiltrarPorFecha.setText("FILTRAR POR FECHA ");
        lblFiltrarPorFecha.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        DatePickerFiltroFecha.setBackground(new java.awt.Color(7, 14, 32));
        DatePickerFiltroFecha.setForeground(new java.awt.Color(255, 255, 255));
        DatePickerFiltroFecha.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        jXLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_reloj.png"))); // NOI18N

        jXLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_calendar.png"))); // NOI18N

        javax.swing.GroupLayout PanelBitacoraLayout = new javax.swing.GroupLayout(PanelBitacora);
        PanelBitacora.setLayout(PanelBitacoraLayout);
        PanelBitacoraLayout.setHorizontalGroup(
            PanelBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneTablaBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, 1438, Short.MAX_VALUE)
            .addGroup(PanelBitacoraLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblFiltrarPorFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(DatePickerFiltroFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        PanelBitacoraLayout.setVerticalGroup(
            PanelBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelBitacoraLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addGroup(PanelBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblFiltrarPorFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DatePickerFiltroFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(ScrollPaneTablaBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, 439, Short.MAX_VALUE)
                .addContainerGap())
        );

        jXPanel1.setBackground(new java.awt.Color(19, 27, 46));

        lblTotalBatallasRegistradas.setForeground(new java.awt.Color(134, 137, 125));
        lblTotalBatallasRegistradas.setText("TOTAL DE BATALLAS REGISTRADAS ");
        lblTotalBatallasRegistradas.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        lblCantidadTotalDeBatallas.setForeground(new java.awt.Color(255, 255, 255));
        lblCantidadTotalDeBatallas.setText("48");
        lblCantidadTotalDeBatallas.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        jXLabel5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_40X40/Image_icono_batallas.png"))); // NOI18N

        javax.swing.GroupLayout jXPanel1Layout = new javax.swing.GroupLayout(jXPanel1);
        jXPanel1.setLayout(jXPanel1Layout);
        jXPanel1Layout.setHorizontalGroup(
            jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel1Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalBatallasRegistradas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblCantidadTotalDeBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(171, Short.MAX_VALUE))
        );
        jXPanel1Layout.setVerticalGroup(
            jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblTotalBatallasRegistradas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblCantidadTotalDeBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(15, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27))
        );

        jXPanel2.setBackground(new java.awt.Color(19, 27, 46));

        lblBatallaMasLarga.setForeground(new java.awt.Color(134, 137, 125));
        lblBatallaMasLarga.setText("BATALLA MÁS LARGA");
        lblBatallaMasLarga.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        lblCantidadBatallaMasLarga.setForeground(new java.awt.Color(253, 180, 88));
        lblCantidadBatallaMasLarga.setText("48");
        lblCantidadBatallaMasLarga.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        jXLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jXLabel1.setText("Turnos");
        jXLabel1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        jXLabel4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_40X40/Image_icono_temporizador.png"))); // NOI18N

        javax.swing.GroupLayout jXPanel2Layout = new javax.swing.GroupLayout(jXPanel2);
        jXPanel2.setLayout(jXPanel2Layout);
        jXPanel2Layout.setHorizontalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jXPanel2Layout.createSequentialGroup()
                        .addComponent(lblCantidadBatallaMasLarga, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lblBatallaMasLarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jXPanel2Layout.setVerticalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addGap(23, 23, 23)
                .addGroup(jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel2Layout.createSequentialGroup()
                        .addComponent(lblBatallaMasLarga, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCantidadBatallaMasLarga, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap(38, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PanelFondoHistorialBatallasLayout = new javax.swing.GroupLayout(PanelFondoHistorialBatallas);
        PanelFondoHistorialBatallas.setLayout(PanelFondoHistorialBatallasLayout);
        PanelFondoHistorialBatallasLayout.setHorizontalGroup(
            PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelFondoTituloHistorialBatallas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                        .addComponent(PanelPodio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(jXPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jXPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(9, 9, 9))
                    .addComponent(PanelBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        PanelFondoHistorialBatallasLayout.setVerticalGroup(
            PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(PanelFondoTituloHistorialBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(PanelPodio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))
                    .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                        .addGap(42, 42, 42)
                        .addComponent(jXPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(70, 70, 70)))
                .addComponent(PanelBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        ScrollPaneFondoHistorialBatallas.setViewportView(PanelFondoHistorialBatallas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoHistorialBatallas)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoHistorialBatallas)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.jdesktop.swingx.JXDatePicker DatePickerFiltroFecha;
    private org.jdesktop.swingx.JXPanel JPanelFondoPrimerLugarCombatiente;
    private org.jdesktop.swingx.JXPanel JPanelFondoSegundoLugarCombatiente;
    private org.jdesktop.swingx.JXPanel JPanelFondoTercerLugarCombatiente;
    private org.jdesktop.swingx.JXPanel PanelBitacora;
    private javax.swing.JPanel PanelFondoHistorialBatallas;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloHistorialBatallas;
    private org.jdesktop.swingx.JXPanel PanelPodio;
    private org.jdesktop.swingx.JXPanel PanelPodio1;
    private org.jdesktop.swingx.JXPanel PanelPodio2;
    private org.jdesktop.swingx.JXPanel PanelPodio3;
    private javax.swing.JScrollPane ScrollPaneFondoHistorialBatallas;
    private javax.swing.JScrollPane ScrollPaneTablaBitacora;
    private org.jdesktop.swingx.JXTable TableBitacora;
    private org.jdesktop.swingx.JXLabel jXLabel1;
    private org.jdesktop.swingx.JXLabel jXLabel2;
    private org.jdesktop.swingx.JXLabel jXLabel3;
    private org.jdesktop.swingx.JXLabel jXLabel4;
    private org.jdesktop.swingx.JXLabel jXLabel5;
    private org.jdesktop.swingx.JXPanel jXPanel1;
    private org.jdesktop.swingx.JXPanel jXPanel2;
    private javax.swing.JLabel lblAvatarCombatienteTop1;
    private javax.swing.JLabel lblAvatarCombatienteTop2;
    private javax.swing.JLabel lblAvatarCombatienteTop3;
    private org.jdesktop.swingx.JXLabel lblBatallaMasLarga;
    private org.jdesktop.swingx.JXLabel lblBitacora;
    private org.jdesktop.swingx.JXLabel lblCantidadBatallaMasLarga;
    private org.jdesktop.swingx.JXLabel lblCantidadTotalDeBatallas;
    private javax.swing.JLabel lblClaseCombatienteTop1;
    private javax.swing.JLabel lblClaseCombatienteTop2;
    private javax.swing.JLabel lblClaseCombatienteTop3;
    private org.jdesktop.swingx.JXLabel lblFiltrarPorFecha;
    private org.jdesktop.swingx.JXLabel lblHistorialDeBatallas;
    private org.jdesktop.swingx.JXLabel lblHistorialDeBatallas1;
    private javax.swing.JLabel lblNombreCombatienteTop1;
    private javax.swing.JLabel lblNombreCombatienteTop2;
    private javax.swing.JLabel lblNombreCombatienteTop3;
    private org.jdesktop.swingx.JXLabel lblNumPodio1;
    private org.jdesktop.swingx.JXLabel lblNumPodio2;
    private org.jdesktop.swingx.JXLabel lblNumPodio3;
    private org.jdesktop.swingx.JXLabel lblTotalBatallasRegistradas;
    private javax.swing.JLabel lblVictoriasCombatienteTop1;
    private javax.swing.JLabel lblVictoriasCombatienteTop2;
    private javax.swing.JLabel lblVictoriasCombatienteTop3;
    // End of variables declaration//GEN-END:variables

    private void configurarHeaderTabla() {

        JXTableHeader header
                = (JXTableHeader) TableBitacora.getTableHeader();

        header.setBackground(new Color(28, 36, 55));
        header.setForeground(new Color(110, 146, 151));
        header.setFont(new Font("Segoe UI", Font.BOLD, 12));

        header.setOpaque(true);
        header.setReorderingAllowed(false);

        // Eliminar bordes del encabezado
        header.setBorder(BorderFactory.createEmptyBorder());

        // Eliminar el borde del renderizador de cada encabezado
        for (int i = 0; i < header.getColumnModel().getColumnCount(); i++) {

            header.getColumnModel().getColumn(i)
                    .setHeaderRenderer((tabla, valor, seleccionado,
                            tieneFoco, fila, columna) -> {

                        JLabel etiqueta = new JLabel(valor.toString());

                        etiqueta.setOpaque(true);
                        etiqueta.setBackground(new Color(28, 36, 55));
                        etiqueta.setForeground(new Color(110, 146, 151));
                        etiqueta.setFont(new Font("Segoe UI", Font.BOLD, 12));
                        etiqueta.setBorder(BorderFactory.createEmptyBorder(8, 10, 8, 10));

                        return etiqueta;
                    });
        }
    }

    private void configurarEstiloTabla() {
        TableBitacora.setColumnControlVisible(false);
        TableBitacora.setIntercellSpacing(new Dimension(0, 0));

        // Quitar bordes de la tabla
        TableBitacora.setBorder(BorderFactory.createEmptyBorder());

        // Desactivar líneas divisorias
        TableBitacora.setShowHorizontalLines(false);
        TableBitacora.setShowVerticalLines(false);

        // Quitar borde del encabezado
        TableBitacora.getTableHeader().setBorder(
                BorderFactory.createEmptyBorder()
        );

        // Desactivar separadores del encabezado
        TableBitacora.getTableHeader().setResizingAllowed(false);

        // Colores base
        TableBitacora.setBackground(new Color(15, 23, 42));
        TableBitacora.setForeground(new Color(110, 146, 151));

        // Colores alternados
        TableBitacora.setHighlighters(
                new ColorHighlighter(
                        HighlightPredicate.EVEN,
                        new Color(15, 23, 42),
                        null
                ),
                new ColorHighlighter(
                        HighlightPredicate.ODD,
                        new Color(19, 27, 46),
                        null
                )
        );

        // Quitar borde del JScrollPane
        ScrollPaneTablaBitacora.setBorder(
                BorderFactory.createEmptyBorder()
        );

        ScrollPaneTablaBitacora.setBorder(
                BorderFactory.createEmptyBorder()
        );
    }

    private void configurarBotonDatePicker() {
        DatePickerFiltroFecha.putClientProperty(
                "FlatLaf.style",
                "buttonBackground: #1C2437;"
                + "buttonArrowColor: #6E9297;"
                + "buttonHoverArrowColor: #E2E8F0;"
                + "buttonPressedArrowColor: #FFFFFF;"
                + "arrowType: chevron;"
                + "padding: 5, 8, 5, 8;"
                + "borderColor: #334155;"
        );
    }

    private void configurarDatePicker() {
        DatePickerFiltroFecha.getEditor().setEditable(false);

        DatePickerFiltroFecha.setFormats(
                new SimpleDateFormat(
                        "d 'de' MMMM 'de' yyyy",
                        new Locale("es", "MX")
                )
        );
    }

    private void configurarPanelHoy() {

        // Obtener el panel inferior
        JPanel panelHoy = DatePickerFiltroFecha.getLinkPanel();

        panelHoy.setBackground(new Color(28, 36, 55));
        panelHoy.setOpaque(true);

        // Personalizar sus componentes
        for (Component componente : panelHoy.getComponents()) {

            if (componente instanceof JLabel etiqueta) {

                etiqueta.setForeground(new Color(110, 146, 151));

                etiqueta.setFont(
                        new Font("Segoe UI", Font.PLAIN, 12)
                );
            }
        }
    }

    private void configurarCalendario() {

        JXMonthView calendario
                = DatePickerFiltroFecha.getMonthView();

        // Espaciado de las celdas
        calendario.setBoxPaddingX(8);
        calendario.setBoxPaddingY(8);

        // Fondo general
        calendario.setBackground(new Color(15, 23, 42));
        calendario.setForeground(new Color(226, 232, 240));

        // Encabezado del mes
        calendario.setMonthStringBackground(new Color(28, 36, 55));
        calendario.setMonthStringForeground(new Color(110, 146, 151));

        // Días de la semana
        calendario.setDaysOfTheWeekForeground(
                new Color(110, 146, 151)
        );

        // Día seleccionado
        calendario.setSelectionBackground(new Color(37, 99, 235));
        calendario.setSelectionForeground(Color.WHITE);

        // Día actual
        calendario.setTodayBackground(new Color(56, 189, 248));

        // Espaciado
        calendario.setBoxPaddingY(5);

    }

    private void configurarRenderizadores() {

        TableBitacora.getColumnModel()
                .getColumn(1)
                .setCellRenderer(
                        new BatallaCellRender(
                                new Color(34, 197, 94),
                                SwingConstants.LEFT
                        )
                );

        TableBitacora.getColumnModel()
                .getColumn(2)
                .setCellRenderer(
                        new BatallaCellRender(
                                new Color(248, 113, 113),
                                SwingConstants.LEFT
                        )
                );

        TableBitacora.getColumnModel()
                .getColumn(3)
                .setCellRenderer(
                        new BatallaCellRender(
                                new Color(254, 184, 94),
                                SwingConstants.LEFT
                        )
                );
    }

}
