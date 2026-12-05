package com.upiicsa.modelo.repositorio;

import com.upiicsa.excepciones.PersistenciaException;
import com.upiicsa.modelo.clases.PersonajeBase;
import java.util.List;

public interface PersonajeRepositorio {

    void insertar(PersonajeBase personaje) throws PersistenciaException;

    PersonajeBase buscarPorId(String id) throws PersistenciaException;

    boolean actualizar(PersonajeBase personaje) throws PersistenciaException;

    boolean eliminar(String id) throws PersistenciaException;

    List<PersonajeBase> listarTodos() throws PersistenciaException;

    void intercambiarArmas(
            String id1,
            String arma1,
            String id2,
            String arma2
    ) throws PersistenciaException;
}
