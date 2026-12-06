package com.upiicsa.modelo.repositorio;

import com.upiicsa.modelo.clases.PersonajeBase;
import java.util.List;

public interface PersonajeRepositorio {

    void insertar(PersonajeBase personaje) ;

    PersonajeBase buscarPorId(String id) ;

    boolean actualizar(PersonajeBase personaje) ;

    boolean eliminar(String id) ;

    List<PersonajeBase> listarTodos() ;

    void intercambiarArmas(
            String id1,
            String arma1,
            String id2,
            String arma2
    );
}
