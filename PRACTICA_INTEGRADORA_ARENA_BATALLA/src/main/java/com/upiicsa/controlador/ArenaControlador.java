package com.upiicsa.controlador;

import com.upiicsa.excepciones.ArenaException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.upiicsa.modelo.*;
import com.upiicsa.vista.ArenaBatallaVista;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.util.List;
import java.io.IOException;

public class ArenaControlador implements ChangeListener{

    private final GestorArenaModelo modelo;
    private final ArenaBatallaVista vista;
    private final PanelForjaDeCombatientesControlador forjaControlador;
    private final PanelHistorialBatallasControlador historialControlador;
    private final PanelCargaDeCombatientesControlador cargaDeCombatientesControlador;
    private HistorialBatalla batallaActual;

    public ArenaControlador(GestorArenaModelo modelo, ArenaBatallaVista vista) throws IOException {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this);
        forjaControlador = new PanelForjaDeCombatientesControlador(
            modelo,
            vista.getPanelForjaDePersonajes()
        );
        historialControlador = new PanelHistorialBatallasControlador(
                modelo,
                vista.getPanelHistorialBatallas()
        );
        cargaDeCombatientesControlador = new PanelCargaDeCombatientesControlador(
                modelo,
                vista.getPanelCargaCombatientes()
        );
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        Object fuente = e.getSource();
        if (fuente == vista.getTabbedPaneArena()) {
            try {
                if (vista.esPestanaCombateSeleccionada()) {
                    
                }else if(vista.esPestanaHistorialSeleccionada()){
                    historialControlador.cargarHistorial();
                }
            } catch (ArenaException ex) {
                    vista.mostrarAdvertencia(ex.getMessage());
                    vista.mostrarPestanaRegistro();
            }
        }
    }
    
}
