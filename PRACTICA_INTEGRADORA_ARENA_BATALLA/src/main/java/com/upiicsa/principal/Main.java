package com.upiicsa.principal;

import com.formdev.flatlaf.FlatDarkLaf;
import com.upiicsa.controlador.ArenaControlador;
import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.vista.ArenaBatallaVista;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {

        java.awt.EventQueue.invokeLater(() -> {
            FlatDarkLaf.setup();
            JFrame.setDefaultLookAndFeelDecorated(true);
            UIManager.put("TitlePane.background", new java.awt.Color(11, 19, 38));
            UIManager.put("TitlePane.foreground", java.awt.Color.WHITE);

//            try {
//                UIManager.setLookAndFeel(
//                    UIManager.getSystemLookAndFeelClassName()
//                );
//            } catch (Exception e) {
//                System.err.println(
//                    "No se pudo cargar Radiance: " + e.getMessage()
//                );
//            }
            GestorArenaModelo modelo = new GestorArenaModelo();

            ArenaBatallaVista vista = new ArenaBatallaVista();
            
            // Activar las decoraciones de FlatLaf para esta ventana
            vista.getRootPane().putClientProperty(
                "JRootPane.useWindowDecorations", Boolean.TRUE
            );

            // Color de la barra de título
            vista.getRootPane().putClientProperty(
                "JRootPane.titleBarBackground",
                new java.awt.Color(11, 19, 38)
            );

            // Color del título y los iconos
            vista.getRootPane().putClientProperty(
                "JRootPane.titleBarForeground",
                java.awt.Color.WHITE
            );
            
            UIManager.put(
                "RootPane.activeBorderColor",
                new java.awt.Color(11, 19, 38)
            );

            UIManager.put(
                "RootPane.inactiveBorderColor",
                new java.awt.Color(11, 19, 38)
            );


            try {
                ArenaControlador controlador = new ArenaControlador(modelo, vista);
            } catch (IOException ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            } catch (Exception ex) {
                Logger.getLogger(Main.class.getName()).log(Level.SEVERE, null, ex);
            }

            vista.setLocationRelativeTo(null);
            vista.setVisible(true);
        });
    }
}
