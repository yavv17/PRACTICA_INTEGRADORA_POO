package com.upiicsa.principal;

import com.formdev.flatlaf.FlatDarkLaf;
import com.upiicsa.controlador.ArenaControlador;
import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.repositorio.BatallaRepositorio;
import com.upiicsa.modelo.repositorio.PersonajeRepositorio;
import com.upiicsa.persistencia.BatallaHibernateDAO;
import com.upiicsa.persistencia.PersonajeDAO;
import com.upiicsa.vista.ArenaBatallaVista;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        PersonajeRepositorio personajeDAO = new PersonajeDAO();
        BatallaRepositorio batallaDAO = new BatallaHibernateDAO();

        java.awt.EventQueue.invokeLater(() -> {
            FlatDarkLaf.setup();
            JFrame.setDefaultLookAndFeelDecorated(true);
            UIManager.put("TitlePane.background", new java.awt.Color(11, 19, 38));
            UIManager.put("TitlePane.foreground", java.awt.Color.WHITE);

            GestorArenaModelo modelo = new GestorArenaModelo(
                    personajeDAO, batallaDAO
            );

            ArenaBatallaVista vista = new ArenaBatallaVista();

            vista.getRootPane().putClientProperty(
                    "JRootPane.useWindowDecorations", Boolean.TRUE
            );

            vista.getRootPane().putClientProperty(
                    "JRootPane.titleBarBackground",
                    new java.awt.Color(11, 19, 38)
            );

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

            vista.addWindowStateListener(e -> {
                if (e.getNewState() == JFrame.MAXIMIZED_BOTH) {
                    SwingUtilities.invokeLater(vista::diagnosticarDimensiones);
                    SwingUtilities.invokeLater(vista.getPanelForjaDePersonajes()::diagnosticarAnchos);
                }
            });
        });
    }
}
