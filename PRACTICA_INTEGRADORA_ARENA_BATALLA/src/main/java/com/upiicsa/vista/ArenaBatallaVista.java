package com.upiicsa.vista;

import javax.swing.*;
import java.awt.*;
import javax.swing.event.ChangeListener;

public final class ArenaBatallaVista extends javax.swing.JFrame {

    private final PanelForjaDePersonajes panelForjaDePersonajes;
    private final PanelCargaDeCombatientes panelCargaDeCombatientes;
    private final PanelHistorialBatallas panelHistorialBatallasNuevo;

    public ArenaBatallaVista() {
        initComponents();
        configurarEstiloTabbedPane();
        TabbedPaneArena.updateUI();
        panelForjaDePersonajes = new PanelForjaDePersonajes();
        TabbedPaneArena.addTab("1.- Nuevo Forja de Personajes", panelForjaDePersonajes);
        panelCargaDeCombatientes = new PanelCargaDeCombatientes();
        TabbedPaneArena.addTab("2.- Nuevo Carga de Combatientes", panelCargaDeCombatientes);
        panelHistorialBatallasNuevo = new PanelHistorialBatallas();
        TabbedPaneArena.addTab("3.- Nuevo Historial Batallas", panelHistorialBatallasNuevo);
        TabbedPaneArena.revalidate();
        TabbedPaneArena.repaint();
        pack();
        setLocationRelativeTo(null);
    }

    public void setControlador(ChangeListener changeListener) {
        // TODO: Registrar 'actionListener' en todos los botones (Guardar, Actualizar, Eliminar, Subir Avatar, Atacar, Especial);
        TabbedPaneArena.addChangeListener(changeListener);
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

    public boolean esPestanaForjaSeleccionada() {
        return getTabbedPaneArena().getSelectedIndex() == 0;
    }

    public boolean esPestanaCombateSeleccionada() {
        return getTabbedPaneArena().getSelectedIndex() == 1;
    }

    public boolean esPestanaHistorialSeleccionada() {
        return getTabbedPaneArena().getSelectedIndex() == 2;
    }

    public void mostrarPestanaRegistro() {
        getTabbedPaneArena().setSelectedIndex(0);
    }

    public JTabbedPane getTabbedPaneArena() {
        return TabbedPaneArena;
    }

    public PanelHistorialBatallas getPanelHistorialBatallas() {
        return panelHistorialBatallasNuevo;
    }

    public PanelHistorialBatallas getPanelHistorialBatallaNuevo() {
        return panelHistorialBatallasNuevo;
    }

    public PanelForjaDePersonajes getPanelForjaDePersonajes() {
        return panelForjaDePersonajes;
    }

    public PanelCargaDeCombatientes getPanelCargaCombatientes() {
        return panelCargaDeCombatientes;
    }

    private void configurarEstiloTabbedPane() {
        Color fondoSeleccionado = new Color(6, 182, 212);
        Color textoSeleccionado = new Color(0, 66, 79);
        Color fondoNormal = new Color(11, 19, 38);

        // Pestaña seleccionada
        UIManager.put("TabbedPane.selectedBackground", fondoSeleccionado);
        UIManager.put("TabbedPane.selectedForeground", textoSeleccionado);

        // Pestaña seleccionada con foco
        UIManager.put("TabbedPane.focusColor", fondoSeleccionado);
        UIManager.put("TabbedPane.focusForeground", textoSeleccionado);

        // Cursor encima de cualquier pestaña
        UIManager.put("TabbedPane.hoverColor", fondoSeleccionado);
        UIManager.put("TabbedPane.hoverForeground", textoSeleccionado);

        // Pestañas normales
        UIManager.put("TabbedPane.background", fondoNormal);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        PanelFondoTabbedPane = new javax.swing.JPanel();
        TabbedPaneArena = new javax.swing.JTabbedPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Arena de Batalla POO - UPIICSA");
        setBackground(new java.awt.Color(7, 15, 34));

        PanelFondoTabbedPane.setBackground(new java.awt.Color(7, 15, 34));

        TabbedPaneArena.setBackground(new java.awt.Color(19, 28, 48));
        TabbedPaneArena.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));
        TabbedPaneArena.setForeground(new java.awt.Color(241, 245, 249));
        TabbedPaneArena.setPreferredSize(new java.awt.Dimension(1475, 776));

        javax.swing.GroupLayout PanelFondoTabbedPaneLayout = new javax.swing.GroupLayout(PanelFondoTabbedPane);
        PanelFondoTabbedPane.setLayout(PanelFondoTabbedPaneLayout);
        PanelFondoTabbedPaneLayout.setHorizontalGroup(
            PanelFondoTabbedPaneLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(TabbedPaneArena, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelFondoTabbedPaneLayout.setVerticalGroup(
            PanelFondoTabbedPaneLayout.createParallelGroup(
                javax.swing.GroupLayout.Alignment.LEADING
            )
            .addComponent(
                TabbedPaneArena,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                Short.MAX_VALUE
            )
        );
        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelFondoTabbedPane, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(PanelFondoTabbedPane,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                javax.swing.GroupLayout.DEFAULT_SIZE,
                Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelFondoTabbedPane;
    private javax.swing.JTabbedPane TabbedPaneArena;
    // End of variables declaration//GEN-END:variables

    public void diagnosticarDimensiones() {
        System.out.println("JFrame: " + getSize());

        System.out.println(
                "ContentPane: " + getContentPane().getSize()
        );

        System.out.println(
                "PanelFondoTabbedPane: " + PanelFondoTabbedPane.getSize()
        );

        System.out.println(
                "TabbedPaneArena: " + TabbedPaneArena.getSize()
        );

        System.out.println(
                "PanelForjaDePersonajes: "
                + panelForjaDePersonajes.getSize()
        );

        System.out.println(
                "Viewport JScrollPane: "
                + panelForjaDePersonajes.getScrollPaneFondoForjaDePersonajes().getViewport().getSize()
        );
    }

    public PanelCargaDeCombatientes getPanelCargaDeCombatientes() {
        return panelCargaDeCombatientes;
    }

    public PanelHistorialBatallas getPanelHistorialBatallasNuevo() {
        return panelHistorialBatallasNuevo;
    }
    
    
}
