package com.upiicsa.modelo.clases;

import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.util.LinkedHashMap;
import java.util.Map;

public class Bardo extends PersonajeBase {

    private int inspiracion;
    private int velocidadAtaque;

    public Bardo(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int inspiracion, int velocidadAtaque) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.inspiracion = inspiracion;
        this.velocidadAtaque = velocidadAtaque;
    }

    public Bardo(Bardo original) {
        super((PersonajeBase) original);
        this.inspiracion = original.getInspiracion();
        this.velocidadAtaque = original.getVelocidadAtaque();
    }

    public Bardo(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getPoder() + getFuerza() / 2 + getInspiracion() / 4 + getVelocidadAtaque() * 3;
        return getNombre() + " toca una melodia ofensiva (velocidad " + getVelocidadAtaque() + "). "
                + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Buff e inspirar";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return buffEInspirar(objetivo);
    }

    public String buffEInspirar(PersonajeBase objetivo) {
        int vidaAnterior = getVida();
        setVida(Math.min(getVidaMaxima(), getVida() + getVidaMaxima() / 10 + getInspiracion()));

        setVelocidadAtaque(Math.min(RangoEstadistica.VELOCIDAD_ATAQUE.getMaximo(), getVelocidadAtaque() + 2));

        int dano = (getPoder() + getFuerza() / 2) * 7 / 10 + getInspiracion() / 2;
        return getNombre() + " toca una melodia inspiradora: recupera " + (getVida() - vidaAnterior)
                + " de vida y su velocidad sube a " + getVelocidadAtaque() + ". " + objetivo.recibirDano(dano);
    }

    @Override
    public String getTipoClase() {
        return "Bardo";
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("inspiracion", getInspiracion());
        atributos.put("velocidadAtaque", getVelocidadAtaque());
        return atributos;
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Bardo(this);
    }

    public int getInspiracion() {
        return inspiracion;
    }

    public void setInspiracion(int inspiracion) {
        this.inspiracion = inspiracion;
    }

    public int getVelocidadAtaque() {
        return velocidadAtaque;
    }

    public void setVelocidadAtaque(int velocidadAtaque) {
        this.velocidadAtaque = velocidadAtaque;
    }

}
