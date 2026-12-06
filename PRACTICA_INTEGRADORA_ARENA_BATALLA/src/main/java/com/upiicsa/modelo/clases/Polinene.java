package com.upiicsa.modelo.clases;

import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.util.LinkedHashMap;
import java.util.Map;

public class Polinene extends PersonajeBase {

    private int cantidadPolimonedas;
    private int inteligencia;
    private boolean tamear;
    private int nivelAura;

    public Polinene(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int cantidadPolimonedas, int inteligencia, boolean tamear, int nivelAura) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.cantidadPolimonedas = cantidadPolimonedas;
        this.inteligencia = inteligencia;
        this.tamear = tamear;
        this.nivelAura = nivelAura;
    }

    public Polinene(Polinene original) {
        super((PersonajeBase) original);
        this.cantidadPolimonedas = original.getCantidadPolimonedas();
        this.inteligencia = original.getInteligencia();
        this.tamear = original.isTamear();
        this.nivelAura = original.getNivelAura();
    }

    public Polinene(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Estudiar y tamear burrito";
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getPoder() + getFuerza() / 2 + getInteligencia() / 4;
        return getNombre() + " ejecuta un ataque estrategico IPN. " + objetivo.recibirDano(dano);
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return estudiarYTamearBurrito(objetivo);
    }

    public String estudiarYTamearBurrito(PersonajeBase objetivo) {
        int costo = 100;
        if (getCantidadPolimonedas() < costo) {
            return getNombre() + " no tiene suficientes Polimonedas (" + getCantidadPolimonedas() + "/" + costo + ").";
        }
        if (!isTamear()) {
            setTamear(true);
            return getNombre() + " estudia y tamea a su burrito; el ataque estara listo en su proximo turno.";
        }

        setTamear(false);
        setCantidadPolimonedas(getCantidadPolimonedas() - costo);
        setInteligencia(Math.min(RangoEstadistica.INTELIGENCIA.getMaximo(), getInteligencia() + 10));
        setNivelAura(Math.min(RangoEstadistica.NIVEL_AURA.getMaximo(), getNivelAura() + 10));

        int dano = (int) ((getPoder() + getFuerza() / 2) * 1.8) + getInteligencia() * 2 + getNivelAura();
        return getNombre() + " ataca montado en su burrito (aura " + getNivelAura() + ", inteligencia "
                + getInteligencia() + ", -" + costo + " Polimonedas). " + objetivo.recibirDano(dano);
    }

    @Override
    public String getTipoClase() {
        return "Polinene";
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("cantidadPolimonedas", getCantidadPolimonedas());
        atributos.put("inteligencia", getInteligencia());
        atributos.put("nivelAura", getNivelAura());
        atributos.put("tamear", isTamear());
        return atributos;
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Polinene(this);
    }

    public int getCantidadPolimonedas() {
        return cantidadPolimonedas;
    }

    public void setCantidadPolimonedas(int cantidadPolimonedas) {
        this.cantidadPolimonedas = cantidadPolimonedas;
    }

    public int getInteligencia() {
        return inteligencia;
    }

    public void setInteligencia(int inteligencia) {
        this.inteligencia = inteligencia;
    }

    public boolean isTamear() {
        return tamear;
    }

    public void setTamear(boolean tamear) {
        this.tamear = tamear;
    }

    public int getNivelAura() {
        return nivelAura;
    }

    public void setNivelAura(int nivelAura) {
        this.nivelAura = nivelAura;
    }

}
