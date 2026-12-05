package com.upiicsa.vista;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.componentes.renders.BatallaCellRender;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.beans.PropertyChangeListener;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.swingx.JXMonthView;
import org.jdesktop.swingx.JXTableHeader;
import org.jdesktop.swingx.decorator.ColorHighlighter;
import org.jdesktop.swingx.decorator.HighlightPredicate;
import com.upiicsa.utilidades.FechaUtilidades;
import com.upiicsa.utilidades.ImagenUtilidades;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

public class PanelHistorialBatallas extends org.jdesktop.swingx.JXPanel {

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

            Object[] fila = {
                fechaUtilidades.fechaSqlAfechaNormal(
                batalla.getFechaRegistro()
                ),
                batalla.getNombreGanador(),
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

    public void limpiarDatePicker() {
        DatePickerFiltroFecha.setDate(null);
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Validación",
                JOptionPane.WARNING_MESSAGE
        );
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoHistorialBatallas = new javax.swing.JScrollPane();
        PanelFondoHistorialBatallas = new javax.swing.JPanel();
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

        PanelFondoHistorialBatallas.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoHistorialBatallas.setPreferredSize(new java.awt.Dimension(1450, 1000));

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
            .addComponent(ScrollPaneTablaBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, 1448, Short.MAX_VALUE)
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
                .addComponent(ScrollPaneTablaBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, 703, Short.MAX_VALUE)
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
                .addContainerGap(311, Short.MAX_VALUE))
        );
        jXPanel1Layout.setVerticalGroup(
            jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addGroup(jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel1Layout.createSequentialGroup()
                        .addComponent(lblTotalBatallasRegistradas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblCantidadTotalDeBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(39, Short.MAX_VALUE))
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
                .addContainerGap(410, Short.MAX_VALUE))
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
                    .addComponent(PanelBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                        .addComponent(jXPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        PanelFondoHistorialBatallasLayout.setVerticalGroup(
            PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(PanelFondoTituloHistorialBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jXPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(PanelBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        PanelFondoHistorialBatallasLayout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {jXPanel1, jXPanel2});

        ScrollPaneFondoHistorialBatallas.setViewportView(PanelFondoHistorialBatallas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(
                    ScrollPaneFondoHistorialBatallas,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    Short.MAX_VALUE
                )
        );

        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(
                    ScrollPaneFondoHistorialBatallas,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    javax.swing.GroupLayout.DEFAULT_SIZE,
                    Short.MAX_VALUE
                )
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.jdesktop.swingx.JXDatePicker DatePickerFiltroFecha;
    private org.jdesktop.swingx.JXPanel PanelBitacora;
    private javax.swing.JPanel PanelFondoHistorialBatallas;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloHistorialBatallas;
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
    private org.jdesktop.swingx.JXLabel lblBatallaMasLarga;
    private org.jdesktop.swingx.JXLabel lblBitacora;
    private org.jdesktop.swingx.JXLabel lblCantidadBatallaMasLarga;
    private org.jdesktop.swingx.JXLabel lblCantidadTotalDeBatallas;
    private org.jdesktop.swingx.JXLabel lblFiltrarPorFecha;
    private org.jdesktop.swingx.JXLabel lblHistorialDeBatallas;
    private org.jdesktop.swingx.JXLabel lblTotalBatallasRegistradas;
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

    public void diagnosticarDimensiones() {
        System.out.println("=== HISTORIAL ===");
        System.out.println("Panel: " + getSize());
        System.out.println("ScrollPane: " + ScrollPaneFondoHistorialBatallas.getSize());
        System.out.println("Viewport: " + ScrollPaneFondoHistorialBatallas.getViewport().getSize());
        System.out.println("PanelFondo: " + PanelFondoHistorialBatallas.getSize());
        System.out.println("Preferred PanelFondo: " + PanelFondoHistorialBatallas.getPreferredSize());
        System.out.println("=================");
    }

}
