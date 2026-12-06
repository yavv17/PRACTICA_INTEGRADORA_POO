package com.upiicsa.controlador;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.vista.PanelHistorialBatallas;
import com.upiicsa.componentes.DialogoCarga;
import com.upiicsa.excepciones.PersistenciaException;
import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class PanelHistorialBatallasControlador implements PropertyChangeListener {

    private final GestorArenaModelo modelo;
    private final PanelHistorialBatallas vista;
    private final DialogoCarga dialogoCarga;

    public PanelHistorialBatallasControlador(
            GestorArenaModelo modelo,
            PanelHistorialBatallas vista,
            DialogoCarga dialogoCarga) {

        this.modelo = modelo;
        this.vista = vista;
        this.dialogoCarga = dialogoCarga;
        this.vista.setControlador(this);
    }

    @Override
    public void propertyChange(PropertyChangeEvent evento) {
        if ("date".equals(evento.getPropertyName())) {
            Date fecha = (Date) evento.getNewValue();
            filtrarPorFecha(fecha);
        }
    }

    public void initHistorialBatallas() {
        try {
            limpiarFiltroFecha();

            dialogoCarga.cambiarMensaje("Cargando historial de batallas...");
            dialogoCarga.ejecutar(() -> {
                modelo.cargarCombates();
                return null;
            });

            refrescarTabla();

        } catch (PersistenciaException ex) {
            vista.mostrarError(
                    "Error al cargar el historial de batallas: "
                    + ex.getMessage()
            );
        } catch (Exception ex) {
            vista.mostrarError(
                    "Ocurrió un error inesperado al cargar el historial: "
                    + ex.getMessage()
            );
        }
    }

    private void refrescarTabla() {
        List<HistorialBatalla> batallas = modelo.obtenerCombates();
        vista.refrescarTabla(batallas);
        actualizarDatosEstadisticasBatallas();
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

        vista.refrescarTabla(batallasFiltradas);
    }

    private void actualizarDatosEstadisticasBatallas() {
        List<HistorialBatalla> batallas = modelo.obtenerCombates();

        // Total de batallas registradas.
        vista.actualizarTotalBatallas(batallas.size());

        // Buscar la batalla con mayor cantidad de turnos.
        HistorialBatalla batallaMasLarga = null;

        for (HistorialBatalla batalla : batallas) {

            if (batallaMasLarga == null
                    || batalla.getTurnosTotales()
                    > batallaMasLarga.getTurnosTotales()) {

                batallaMasLarga = batalla;
            }
        }

        vista.actualizarBatallaMasLarga(batallaMasLarga);
    }

    public void limpiarFiltroFecha() {
        vista.limpiarDatePicker();
    }
}
