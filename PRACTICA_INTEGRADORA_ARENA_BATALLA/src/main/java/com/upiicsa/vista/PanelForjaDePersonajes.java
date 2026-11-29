package com.upiicsa.vista;

public class PanelForjaDePersonajes extends javax.swing.JPanel {

    public PanelForjaDePersonajes() {
        initComponents();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoForjaDePersonajes = new javax.swing.JScrollPane();
        PanelFondoForjaDePersonajes = new javax.swing.JPanel();
        PanelFondoTituloForjaDePersonajes = new org.jdesktop.swingx.JXPanel();
        lblForjaDePersonajes = new org.jdesktop.swingx.JXLabel();

        setPreferredSize(new java.awt.Dimension(1481, 797));

        ScrollPaneFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoForjaDePersonajes.setBorder(null);
        ScrollPaneFondoForjaDePersonajes.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoForjaDePersonajes.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        PanelFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoForjaDePersonajes.setPreferredSize(new java.awt.Dimension(1450, 1000));

        PanelFondoTituloForjaDePersonajes.setBackground(new java.awt.Color(19, 27, 46));

        lblForjaDePersonajes.setForeground(new java.awt.Color(76, 215, 213));
        lblForjaDePersonajes.setText("Forja de personajes");
        lblForjaDePersonajes.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout PanelFondoTituloForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoTituloForjaDePersonajes);
        PanelFondoTituloForjaDePersonajes.setLayout(PanelFondoTituloForjaDePersonajesLayout);
        PanelFondoTituloForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(1079, Short.MAX_VALUE))
        );
        PanelFondoTituloForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, 59, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout PanelFondoForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoForjaDePersonajes);
        PanelFondoForjaDePersonajes.setLayout(PanelFondoForjaDePersonajesLayout);
        PanelFondoForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PanelFondoForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(916, Short.MAX_VALUE))
        );

        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel PanelFondoForjaDePersonajes;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloForjaDePersonajes;
    private javax.swing.JScrollPane ScrollPaneFondoForjaDePersonajes;
    private org.jdesktop.swingx.JXLabel lblForjaDePersonajes;
    // End of variables declaration//GEN-END:variables
}
