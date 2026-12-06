package com.upiicsa.validacion;

import com.upiicsa.excepciones.PersonajeException;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorPersonajeTest {

    @Test
    void idConFormatoCorrectoEsValido() {
        assertTrue(ValidadorPersonaje.esIdValido("PER-001"));
        assertTrue(ValidadorPersonaje.esIdValido(" PER-999 "));
    }

    @Test
    void idConFormatoIncorrectoNoEsValido() {
        assertFalse(ValidadorPersonaje.esIdValido("per-001"));
        assertFalse(ValidadorPersonaje.esIdValido("PER-01"));
        assertFalse(ValidadorPersonaje.esIdValido("PER-0001"));
        assertFalse(ValidadorPersonaje.esIdValido("PER001"));
        assertFalse(ValidadorPersonaje.esIdValido(""));
        assertFalse(ValidadorPersonaje.esIdValido(null));
    }

    @Test
    void nombreQueEmpiezaConMayusculaEsValido() {
        assertTrue(ValidadorPersonaje.esNombreValido("Goku"));
        assertTrue(ValidadorPersonaje.esNombreValido("Ángel Guerrero"));
    }

    @Test
    void nombreInvalidoEsRechazado() {
        assertFalse(ValidadorPersonaje.esNombreValido("goku"));                       
        assertFalse(ValidadorPersonaje.esNombreValido("Al"));                          
        assertFalse(ValidadorPersonaje.esNombreValido("Goku!"));                      
        assertFalse(ValidadorPersonaje.esNombreValido("Abcdefghijklmnopqrstuvwxyz")); 
        assertFalse(ValidadorPersonaje.esNombreValido(null));
    }

    @Test
    void soloSeAceptanImagenesPngYJpg() {
        assertTrue(ValidadorPersonaje.esImagenValida("avatar.png"));
        assertTrue(ValidadorPersonaje.esImagenValida("C:/fotos/AVATAR.JPG"));
        assertTrue(ValidadorPersonaje.esImagenValida("avatar.jpeg"));
        assertFalse(ValidadorPersonaje.esImagenValida("avatar.gif"));
        assertFalse(ValidadorPersonaje.esImagenValida("avatar"));
    }

    @Test
    void estadisticasDentroDeRangoNoLanzanExcepcion() {
        assertDoesNotThrow(() -> ValidadorPersonaje.validarEstadisticas(50, 10, 10, 0, "Espada"));
        assertDoesNotThrow(() -> ValidadorPersonaje.validarEstadisticas(1000, 250, 250, 150, "Espada"));
    }

    @Test
    void estadisticasFueraDeRangoLanzanExcepcionConMensajeClaro() {
        PersonajeException ex = assertThrows(PersonajeException.class,
                () -> ValidadorPersonaje.validarEstadisticas(49, 100, 100, 50, "Espada"));

        assertEquals("Vida debe estar entre 50 y 1000.", ex.getMessage());

        assertThrows(PersonajeException.class,
                () -> ValidadorPersonaje.validarEstadisticas(500, 251, 100, 50, "Espada"));
        assertThrows(PersonajeException.class,
                () -> ValidadorPersonaje.validarEstadisticas(500, 100, 9, 50, "Espada"));
        assertThrows(PersonajeException.class,
                () -> ValidadorPersonaje.validarEstadisticas(500, 100, 100, 151, "Espada"));
    }

    @Test
    void atributosDeArqueroValidos() {
        assertDoesNotThrow(() -> ValidadorPersonaje.validarHabilidadesEspeciales("Arquero",
                List.of("5", "Flecha de fuego", "10", "Vacio")));
    }

    @Test
    void municionConFormatoIncorrectoEsRechazada() {
        assertThrows(PersonajeException.class, () -> ValidadorPersonaje.validarHabilidadesEspeciales("Arquero",
                List.of("5", "Bala de plata", "10", "Vacio")));
    }

    @Test
    void atributosNuevosFueraDeRangoSonRechazados() {
        assertThrows(PersonajeException.class, () -> ValidadorPersonaje.validarHabilidadesEspeciales("Arquero",
                List.of("5", "Flecha de fuego", "11", "Vacio")));

        assertThrows(PersonajeException.class, () -> ValidadorPersonaje.validarHabilidadesEspeciales("Bardo",
                List.of("50", "0", "Vacio", "Vacio")));

        assertThrows(PersonajeException.class, () -> ValidadorPersonaje.validarHabilidadesEspeciales("Polinene",
                List.of("500", "50", "101", "Vacio")));
    }

    @Test
    void textoEnCampoNumericoLanzaNumberFormatException() {
        assertThrows(NumberFormatException.class, () -> ValidadorPersonaje.validarHabilidadesEspeciales("Bardo",
                List.of("abc", "5", "Vacio", "Vacio")));
    }
}