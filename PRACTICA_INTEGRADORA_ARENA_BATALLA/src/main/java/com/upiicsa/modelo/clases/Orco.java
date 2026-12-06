package com.upiicsa.modelo.clases;

import java.util.LinkedHashMap;
import java.util.Map;

public class Orco extends PersonajeBase {

    private int colmillos;
    private String tamano;
    private String color;
    private String aditamento;

    public Orco(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int colmillos, String tamano, String color, String aditamento) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.colmillos = colmillos;
        this.tamano = tamano;
        this.color = color;
        this.aditamento = aditamento;
    }

    public Orco(Orco original) {
        super((PersonajeBase) original);
        this.colmillos = original.getColmillos();
        this.tamano = original.getTamano();
        this.color = original.getColor();
        this.aditamento = original.getAditamento();
    }

    public Orco(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getColmillos() * 2;
        return getNombre() + " ataca brutalmente con " + getArma() + ". " + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Wagh";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return wagh(objetivo);
    }

    public String wagh(PersonajeBase objetivo) {
        int fuerzaOriginal = getFuerza();
        try {
            setFuerza(fuerzaOriginal + fuerzaOriginal / 2);
            int dano = getFuerza() + getPoder() / 2 + getColmillos() * 2;
            return getNombre() + " grita ¡WAAAGH! y su fuerza sube a " + getFuerza() + ". "
                    + objetivo.recibirDano(dano);
        } finally {
            setFuerza(fuerzaOriginal);
        }
    }

    @Override
    public String getTipoClase() {
        return "Orco";
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Orco(this);
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("colmillos", getColmillos());
        atributos.put("tamano", getTamano());
        atributos.put("color", getColor());
        atributos.put("aditamento", getAditamento());
        return atributos;
    }

    public int getColmillos() {
        return colmillos;
    }

    public void setColmillos(int colmillos) {
        this.colmillos = colmillos;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getAditamento() {
        return aditamento;
    }

    public void setAditamento(String aditamento) {
        this.aditamento = aditamento;
    }

}
