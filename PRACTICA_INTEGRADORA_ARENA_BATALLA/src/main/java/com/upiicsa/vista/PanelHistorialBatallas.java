package com.upiicsa.vista;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.HistorialBatalla;
import com.upiicsa.modelo.PersonajeBase;
import componentes.CombatienteCellRenderer;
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
import utilidades.FechaUtilidades;

public class PanelHistorialBatallas extends org.jdesktop.swingx.JXPanel {

    FechaUtilidades fechaUtilidades = new FechaUtilidades();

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

        // Columna GANADOR
        TableBitacora.getColumnModel()
                .getColumn(1)
                .setCellRenderer(new CombatienteCellRenderer(true));

        // Columna PERDEDOR
        TableBitacora.getColumnModel()
                .getColumn(2)
                .setCellRenderer(new CombatienteCellRenderer(false));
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

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoHistorialBatallas = new javax.swing.JScrollPane();
        PanelFondoHistorialBatallas = new javax.swing.JPanel();
        PanelPodio = new org.jdesktop.swingx.JXPanel();
        PanelFondoTituloHistorialBatallas = new org.jdesktop.swingx.JXPanel();
        lblHistorialDeBatallas = new org.jdesktop.swingx.JXLabel();
        PanelFiltros = new org.jdesktop.swingx.JXPanel();
        DatePickerFiltroFecha = new org.jdesktop.swingx.JXDatePicker();
        lblFiltrarPorFecha = new org.jdesktop.swingx.JXLabel();
        PanelBitacora = new org.jdesktop.swingx.JXPanel();
        lblBitacora = new org.jdesktop.swingx.JXLabel();
        ScrollPaneTablaBitacora = new javax.swing.JScrollPane();
        TableBitacora = new org.jdesktop.swingx.JXTable();

        setBackground(new java.awt.Color(7, 15, 34));
        setRequestFocusEnabled(false);

        ScrollPaneFondoHistorialBatallas.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoHistorialBatallas.setBorder(null);
        ScrollPaneFondoHistorialBatallas.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoHistorialBatallas.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        PanelFondoHistorialBatallas.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoHistorialBatallas.setPreferredSize(new java.awt.Dimension(1450, 1000));

        PanelPodio.setBackground(new java.awt.Color(19, 27, 46));

        javax.swing.GroupLayout PanelPodioLayout = new javax.swing.GroupLayout(PanelPodio);
        PanelPodio.setLayout(PanelPodioLayout);
        PanelPodioLayout.setHorizontalGroup(
            PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 846, Short.MAX_VALUE)
        );
        PanelPodioLayout.setVerticalGroup(
            PanelPodioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 260, Short.MAX_VALUE)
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

        PanelFiltros.setBackground(new java.awt.Color(19, 27, 46));

        DatePickerFiltroFecha.setBackground(new java.awt.Color(7, 14, 32));
        DatePickerFiltroFecha.setForeground(new java.awt.Color(255, 255, 255));
        DatePickerFiltroFecha.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblFiltrarPorFecha.setForeground(new java.awt.Color(134, 137, 125));
        lblFiltrarPorFecha.setText("FILTRAR POR FECHA ");
        lblFiltrarPorFecha.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        javax.swing.GroupLayout PanelFiltrosLayout = new javax.swing.GroupLayout(PanelFiltros);
        PanelFiltros.setLayout(PanelFiltrosLayout);
        PanelFiltrosLayout.setHorizontalGroup(
            PanelFiltrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFiltrosLayout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(PanelFiltrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFiltrarPorFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(DatePickerFiltroFecha, javax.swing.GroupLayout.PREFERRED_SIZE, 291, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelFiltrosLayout.setVerticalGroup(
            PanelFiltrosLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFiltrosLayout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblFiltrarPorFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(DatePickerFiltroFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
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
        TableBitacora.setColumnControlVisible(true);
        TableBitacora.setRowHeight(65);
        ScrollPaneTablaBitacora.setViewportView(TableBitacora);
        if (TableBitacora.getColumnModel().getColumnCount() > 0) {
            TableBitacora.getColumnModel().getColumn(0).setMinWidth(160);
            TableBitacora.getColumnModel().getColumn(0).setPreferredWidth(190);
            TableBitacora.getColumnModel().getColumn(0).setMaxWidth(220);
            TableBitacora.getColumnModel().getColumn(1).setMinWidth(200);
            TableBitacora.getColumnModel().getColumn(1).setPreferredWidth(260);
            TableBitacora.getColumnModel().getColumn(1).setMaxWidth(350);
            TableBitacora.getColumnModel().getColumn(2).setMinWidth(180);
            TableBitacora.getColumnModel().getColumn(2).setPreferredWidth(180);
            TableBitacora.getColumnModel().getColumn(2).setMaxWidth(250);
            TableBitacora.getColumnModel().getColumn(3).setMinWidth(55);
            TableBitacora.getColumnModel().getColumn(3).setPreferredWidth(55);
            TableBitacora.getColumnModel().getColumn(3).setMaxWidth(65);
            TableBitacora.getColumnModel().getColumn(4).setMinWidth(200);
            TableBitacora.getColumnModel().getColumn(4).setPreferredWidth(400);
            TableBitacora.getColumnModel().getColumn(4).setMaxWidth(600);
        }

        javax.swing.GroupLayout PanelBitacoraLayout = new javax.swing.GroupLayout(PanelBitacora);
        PanelBitacora.setLayout(PanelBitacoraLayout);
        PanelBitacoraLayout.setHorizontalGroup(
            PanelBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelBitacoraLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addComponent(lblBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1173, Short.MAX_VALUE))
            .addComponent(ScrollPaneTablaBitacora)
        );
        PanelBitacoraLayout.setVerticalGroup(
            PanelBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelBitacoraLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(ScrollPaneTablaBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(55, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PanelFondoHistorialBatallasLayout = new javax.swing.GroupLayout(PanelFondoHistorialBatallas);
        PanelFondoHistorialBatallas.setLayout(PanelFondoHistorialBatallasLayout);
        PanelFondoHistorialBatallasLayout.setHorizontalGroup(
            PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(PanelFiltros, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(PanelFondoTituloHistorialBatallas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                        .addComponent(PanelPodio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(PanelBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        PanelFondoHistorialBatallasLayout.setVerticalGroup(
            PanelFondoHistorialBatallasLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoHistorialBatallasLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(PanelFondoTituloHistorialBatallas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(PanelFiltros, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PanelPodio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(PanelBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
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
    private org.jdesktop.swingx.JXPanel PanelBitacora;
    private org.jdesktop.swingx.JXPanel PanelFiltros;
    private javax.swing.JPanel PanelFondoHistorialBatallas;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloHistorialBatallas;
    private org.jdesktop.swingx.JXPanel PanelPodio;
    private javax.swing.JScrollPane ScrollPaneFondoHistorialBatallas;
    private javax.swing.JScrollPane ScrollPaneTablaBitacora;
    private org.jdesktop.swingx.JXTable TableBitacora;
    private org.jdesktop.swingx.JXLabel lblBitacora;
    private org.jdesktop.swingx.JXLabel lblFiltrarPorFecha;
    private org.jdesktop.swingx.JXLabel lblHistorialDeBatallas;
    // End of variables declaration//GEN-END:variables
}
