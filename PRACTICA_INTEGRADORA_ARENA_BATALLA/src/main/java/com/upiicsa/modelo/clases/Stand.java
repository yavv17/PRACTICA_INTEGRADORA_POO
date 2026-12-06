package com.upiicsa.modelo.clases;

import java.util.LinkedHashMap;
import java.util.Map;

public class Stand extends PersonajeBase {

    private int rango;
    private String tipo;
    private String frase;
    private String usuario;

    public Stand(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int rango, String tipo, String frase, String usuario) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.rango = rango;
        this.tipo = tipo;
        this.frase = frase;
        this.usuario = usuario;
    }

    public Stand(Stand original) {
        super((PersonajeBase) original);
        this.rango = original.getRango();
        this.tipo = original.getTipo();
        this.frase = original.getFrase();
        this.usuario = original.getUsuario();
    }

    public Stand(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getRango() * 2;
        return getNombre() + " y su Stand de tipo " + getTipo() + " atacan. " + objetivo.recibirDano(dano);
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return manifestarRafaga(objetivo);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Manifestar rafaga";
    }

    public String manifestarRafaga(PersonajeBase objetivo) {
        int vidaAntes = objetivo.getVida();
        int danoGolpe = (int) ((getFuerza() + getPoder() / 2) * 0.55) + getRango();
        for (int i = 0; i < 3; i++) {
            objetivo.recibirDano(danoGolpe);
        }
        int total = vidaAntes - objetivo.getVida();
        return getNombre() + " y " + getUsuario() + " gritan ¡" + getFrase() + "! Ráfaga de 3 golpes: "
                + objetivo.getNombre() + " recibe " + total + " pts de daño (HP: "
                + objetivo.getVida() + "/" + objetivo.getVidaMaxima() + ")";
    }

    @Override
    public String getTipoClase() {
        return "Stand";
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("rango", getRango());
        atributos.put("tipo", getTipo());
        atributos.put("frase", getFrase());
        atributos.put("usuario", getUsuario());
        return atributos;
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Stand(this);
    }

    public int getRango() {
        return rango;
    }

    public void setRango(int rango) {
        this.rango = rango;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getFrase() {
        return frase;
    }

    public void setFrase(String frase) {
        this.frase = frase;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

}
