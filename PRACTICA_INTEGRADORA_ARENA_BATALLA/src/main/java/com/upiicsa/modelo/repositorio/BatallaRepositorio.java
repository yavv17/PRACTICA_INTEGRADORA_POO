package com.upiicsa.modelo.repositorio;

import com.upiicsa.modelo.clases.HistorialBatalla;
import java.util.List;

public interface BatallaRepositorio {

    List<HistorialBatalla> obtenerHistorial();

    void registrarBatalla(HistorialBatalla batalla);
}