package com.upiicsa.modelo.clases;

import java.util.LinkedHashMap;
import java.util.Map;

public class Arquero extends PersonajeBase {

    private int rango;
    private String municion;
    private int cantidadMunicion;

    public Arquero(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int rango, String municion, int cantidadMunicion) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.rango = rango;
        this.municion = municion;
        this.cantidadMunicion = cantidadMunicion;
    }

    public Arquero(Arquero original) {
        super((PersonajeBase) original);
        this.rango = original.getRango();
        this.municion = original.getMunicion();
        this.cantidadMunicion = original.getCantidadMunicion();
    }

    public Arquero(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getRango() * 2;
        return getNombre() + " dispara con " + getArma() + ". " + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Disparo perforante";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return disparoPerforante(objetivo);
    }

    public String disparoPerforante(PersonajeBase objetivo) {
        if (getCantidadMunicion() < 1) {
            return getNombre() + " no tiene municion de " + getMunicion() + " para el disparo perforante.";
        }

        setCantidadMunicion(getCantidadMunicion() - 1);

        int defensaOriginal = objetivo.getDefensa();
        try {
            objetivo.setDefensa(defensaOriginal / 2);
            int dano = (int) ((getFuerza() + getPoder() / 2) * 1.45) + getRango() * 3;
            return getNombre() + " lanza un disparo perforante de " + getMunicion()
                    + " (quedan " + getCantidadMunicion() + ") que ignora la mitad de la defensa. "
                    + objetivo.recibirDano(dano);
        } finally {
            objetivo.setDefensa(defensaOriginal);
        }
    }

    @Override
    public String getTipoClase() {
        return "Arquero";
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Arquero(this);
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("rango", getRango());
        atributos.put("municion", getMunicion());
        atributos.put("cantidadMunicion", getCantidadMunicion());
        return atributos;
    }

    public int getRango() {
        return rango;
    }

    public void setRango(int rango) {
        this.rango = rango;
    }

    public String getMunicion() {
        return municion;
    }

    public void setMunicion(String municion) {
        this.municion = municion;
    }

    public int getCantidadMunicion() {
        return cantidadMunicion;
    }

    public void setCantidadMunicion(int cantidadMunicion) {
        this.cantidadMunicion = cantidadMunicion;
    }

}
