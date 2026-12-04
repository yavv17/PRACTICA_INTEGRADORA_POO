package com.upiicsa.controlador;

import com.upiicsa.modelo.GestorArenaModelo;
import com.upiicsa.modelo.HistorialBatalla;
import com.upiicsa.persistencia.DTO.CombatientePodioDTO;
import com.upiicsa.vista.PanelHistorialBatallas;
import com.upiicsa.componentes.DialogoCarga;

import java.beans.PropertyChangeEvent;
import java.beans.PropertyChangeListener;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.swing.JOptionPane;

public class PanelHistorialBatallasControlador
        implements PropertyChangeListener {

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

        // Escuchar cambios en el calendario
        this.vista.setControlador(this);

    }

    @Override
    public void propertyChange(PropertyChangeEvent evento) {

        if ("date".equals(evento.getPropertyName())) {

            Date fecha = (Date) evento.getNewValue();

            filtrarPorFecha(fecha);
        }
    }

    void cargarHistorial() {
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

        actualizarDatosEstadisticasBatallas();
        actualizarPodio();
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

    private void actualizarPodio() {
        try {
            List<CombatientePodioDTO> podio = modelo.obtenerTopTres();
            vista.actualizarPodio(podio);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(
                    vista,
                    "Error al obtener el podio : " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    public void limpiarFiltroFecha() {
        vista.limpiarDatePicker();
    }
}
