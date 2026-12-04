package com.upiicsa.controlador;

import com.upiicsa.excepciones.ArenaException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.upiicsa.modelo.*;
import com.upiicsa.vista.ArenaBatallaVista;
import com.upiicsa.componentes.DialogoCarga;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.util.List;
import java.io.IOException;

public class ArenaControlador implements ChangeListener {

    private final GestorArenaModelo modelo;
    private final ArenaBatallaVista vista;
    private final PanelForjaDeCombatientesControlador forjaControlador;
    private final PanelHistorialBatallasControlador historialControlador;
    private final PanelCargaDeCombatientesControlador cargaDeCombatientesControlador;
    private final DialogoCarga dialogoCarga;

    public ArenaControlador(GestorArenaModelo modelo, ArenaBatallaVista vista) throws IOException, Exception {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this);

        this.dialogoCarga = new DialogoCarga(
                vista,
                "Procesando..."
        );

        forjaControlador = new PanelForjaDeCombatientesControlador(
                modelo,
                vista.getPanelForjaDePersonajes(),
                this.dialogoCarga
        );
        historialControlador = new PanelHistorialBatallasControlador(
                modelo,
                vista.getPanelHistorialBatallas(),
                this.dialogoCarga
        );
        cargaDeCombatientesControlador = new PanelCargaDeCombatientesControlador(
                modelo,
                vista.getPanelCargaCombatientes(),
                this.dialogoCarga
        );
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        Object fuente = e.getSource();
        if (fuente == vista.getTabbedPaneArena()) {
            try {
                if (vista.esPestanaCombateSeleccionada()) {

                } else if (vista.esPestanaHistorialSeleccionada()) {
                    historialControlador.limpiarFiltroFecha();
                    historialControlador.cargarHistorial();
                }
            } catch (ArenaException ex) {
                vista.mostrarAdvertencia(ex.getMessage());
                vista.mostrarPestanaRegistro();
            }
        }
    }

}
