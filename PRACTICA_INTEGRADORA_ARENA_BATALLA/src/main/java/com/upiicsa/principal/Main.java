package com.upiicsa.principal;

import com.formdev.flatlaf.FlatDarkLaf;
import com.upiicsa.controlador.ArenaControlador;
import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.repositorio.BatallaRepositorio;
import com.upiicsa.modelo.repositorio.PersonajeRepositorio;
import com.upiicsa.persistencia.BatallaHibernateDAO;
import com.upiicsa.persistencia.PersonajeDAO;
import com.upiicsa.vista.ArenaBatallaVista;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FlatDarkLaf.setup();
            JFrame.setDefaultLookAndFeelDecorated(true);
            UIManager.put("TitlePane.background", new java.awt.Color(11, 19, 38));
            UIManager.put("TitlePane.foreground", java.awt.Color.WHITE);
            UIManager.put(
                    "RootPane.activeBorderColor",
                    new java.awt.Color(11, 19, 38)
            );

            UIManager.put(
                    "RootPane.inactiveBorderColor",
                    new java.awt.Color(11, 19, 38)
            );

            try {
                PersonajeRepositorio personajeDAO = new PersonajeDAO();
                BatallaRepositorio batallaDAO = new BatallaHibernateDAO();
                GestorArenaModelo modelo = new GestorArenaModelo(personajeDAO, batallaDAO);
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

                new ArenaControlador(modelo, vista);
                vista.setLocationRelativeTo(null);
                vista.setVisible(true);
            } catch (Exception | ExceptionInInitializerError ex) {
                Throwable causa = (ex.getCause() != null) ? ex.getCause() : ex;
                JOptionPane.showMessageDialog(null,
                        "No se pudo iniciar la aplicación. Revisa tu conexión a internet.\n" + causa,
                        "Error al iniciar", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
