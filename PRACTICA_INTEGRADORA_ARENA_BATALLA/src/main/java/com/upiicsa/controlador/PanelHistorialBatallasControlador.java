package com.upiicsa.controlador;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.HistorialBatalla;
import com.upiicsa.vista.PanelHistorialBatallas;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PanelHistorialBatallasControlador
        implements PropertyChangeListener {

    private final GestorArenaModelo modelo;
    private final PanelHistorialBatallas vista;

    public PanelHistorialBatallasControlador(
            GestorArenaModelo modelo,
            PanelHistorialBatallas vista) {

        this.modelo = modelo;
        this.vista = vista;

        // Escuchar cambios en el calendario
        this.vista.agregarListenerFecha(this);

        // Mostrar inicialmente todas las batallas
        cargarHistorial();
    }
    
    private void cargarHistorial() {

        try {
            modelo.cargarCombates();
            refrescarTabla();

        } catch (Exception e) {

            javax.swing.JOptionPane.showMessageDialog(
                    vista,
                    "Error al cargar el historial de batallas: " + e.getMessage(),
                    "Error",
                    javax.swing.JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void refrescarTabla() {

        List<HistorialBatalla> batallas = modelo.obtenerCombates();

        vista.refrescarTabla(batallas, modelo);
    }

    private void filtrarPorFecha(Date fecha) {
        if (fecha == null) {
            refrescarTabla();
            return;
        }

        LocalDate fechaSeleccionada = fecha.toInstant()
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        List<HistorialBatalla> batallasFiltradas = new ArrayList<>();

        for (HistorialBatalla batalla : modelo.obtenerCombates()) {

            if (batalla.getFechaRegistro() != null
                    && batalla.getFechaRegistro().toLocalDate()
                            .equals(fechaSeleccionada)) {

                batallasFiltradas.add(batalla);
            }
        }

        vista.refrescarTabla(batallasFiltradas, modelo);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evento) {

        if ("date".equals(evento.getPropertyName())) {

            Date fecha = (Date) evento.getNewValue();

            filtrarPorFecha(fecha);
        }
    }
}
