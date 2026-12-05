package com.upiicsa.modelo.repositorio;

import com.upiicsa.excepciones.PersistenciaException;
import com.upiicsa.modelo.clases.HistorialBatalla;
import java.time.LocalDate;
import java.util.List;

public interface BatallaRepositorio {

    List<HistorialBatalla> obtenerHistorial()
            throws PersistenciaException;

    void registrarBatalla(HistorialBatalla batalla)
            throws PersistenciaException;

    List<HistorialBatalla> obtenerHistorialFecha(LocalDate fecha)
            throws PersistenciaException;
}