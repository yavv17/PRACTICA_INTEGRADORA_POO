package com.upiicsa.modelo.clases;

import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.util.LinkedHashMap;
import java.util.Map;

public class Golem extends PersonajeBase {

    private int resistencia;
    private String elemento;

    public Golem(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int resistencia, String elemento) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.resistencia = resistencia;
        this.elemento = elemento;
    }

    public Golem(Golem original) {
        super((PersonajeBase) original);
        this.resistencia = original.getResistencia();
        this.elemento = original.getElemento();
    }

    public Golem(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getResistencia() / 2;
        return getNombre() + " golpea con su cuerpo de " + getElemento() + ". " + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Mitosis y Hivemind";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return mitosisYHivemind(objetivo);
    }

    public String mitosisYHivemind(PersonajeBase objetivo) {
        int vidaAnterior = getVida();
        setDefensa(Math.min(getDefensa() * 2, RangoEstadistica.DEFENSA.getMaximo()));
        setResistencia(Math.min(getResistencia() * 2, RangoEstadistica.RESISTENCIA.getMaximo()));
        setVida(Math.min(getVidaMaxima(), getVida() + getVidaMaxima() * 35 / 100));
        return getNombre() + " se divide y regenera " + (getVida() - vidaAnterior) + " de vida (defensa "
                + getDefensa() + ", resistencia " + getResistencia() + ").";
    }

    @Override
    public String getTipoClase() {
        return "Golem";
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Golem(this);
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("resistencia", getResistencia());
        atributos.put("elemento", getElemento());
        return atributos;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public String getElemento() {
        return elemento;
    }

    public void setElemento(String elemento) {
        this.elemento = elemento;
    }

}
