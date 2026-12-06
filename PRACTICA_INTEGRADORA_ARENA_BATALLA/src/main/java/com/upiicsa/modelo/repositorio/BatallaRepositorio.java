package com.upiicsa.modelo.repositorio;

import com.upiicsa.modelo.clases.HistorialBatalla;
import java.time.LocalDate;
import java.util.List;

public interface BatallaRepositorio {

    List<HistorialBatalla> obtenerHistorial();

    void registrarBatalla(HistorialBatalla batalla);

    List<HistorialBatalla> obtenerHistorialFecha(LocalDate fecha);
}