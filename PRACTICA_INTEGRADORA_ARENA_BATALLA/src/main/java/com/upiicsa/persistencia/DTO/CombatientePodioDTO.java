package com.upiicsa.persistencia.DTO;

import com.upiicsa.modelo.PersonajeBase;

public class CombatientePodioDTO {

    private PersonajeBase personaje;
    private long totalVictorias;

    public CombatientePodioDTO(PersonajeBase personaje, long totalVictorias) {
        this.personaje = personaje;
        this.totalVictorias = totalVictorias;
    }

    public PersonajeBase getPersonaje() {
        return personaje;
    }

    public long getTotalVictorias() {
        return totalVictorias;
    }
}