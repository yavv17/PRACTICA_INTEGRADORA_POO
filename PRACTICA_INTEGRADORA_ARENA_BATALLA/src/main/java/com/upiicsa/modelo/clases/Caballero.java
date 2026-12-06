package com.upiicsa.modelo.clases;

import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.util.LinkedHashMap;
import java.util.Map;

public class Caballero extends PersonajeBase {

    private int armadura;
    private int resistencia;
    private boolean escudo;
    private String criaturaApoyo;

    public Caballero(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, int armadura, int resistencia, boolean escudo, String criaturaApoyo) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.armadura = armadura;
        this.resistencia = resistencia;
        this.escudo = escudo;
        this.criaturaApoyo = criaturaApoyo;
    }

    public Caballero(Caballero original) {
        super((PersonajeBase) original);
        this.armadura = original.getArmadura();
        this.resistencia = original.getResistencia();
        this.escudo = original.isEscudo();
        this.criaturaApoyo = original.getCriaturaApoyo();
    }

    public Caballero(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getArmadura() / 6;
        return getNombre() + " ataca con " + getArma() + ". " + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Bloquear y montar criatura";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return bloquearYMontarCriatura(objetivo);
    }

    public String bloquearYMontarCriatura(PersonajeBase objetivo) {
        String escudo = "";
        if (isEscudo()) {
            setDefensa(Math.min(RangoEstadistica.DEFENSA.getMaximo(), getDefensa() + getArmadura() / 3));
            escudo = " se cubre con su escudo (defensa " + getDefensa() + ") y";
        }
        int dano = (int) ((getFuerza() + getPoder() / 2) * 1.3) + getArmadura() / 6;
        return getNombre() + escudo + " embiste montando a " + getCriaturaApoyo() + ". "
                + objetivo.recibirDano(dano);
    }

    @Override
    public String getTipoClase() {
        return "Caballero";
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Caballero(this);
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("armadura", getArmadura());
        atributos.put("resistencia", getResistencia());
        atributos.put("criaturaApoyo", getCriaturaApoyo());
        atributos.put("escudo", isEscudo());
        return atributos;
    }

    public int getArmadura() {
        return armadura;
    }

    public void setArmadura(int armadura) {
        this.armadura = armadura;
    }

    public int getResistencia() {
        return resistencia;
    }

    public void setResistencia(int resistencia) {
        this.resistencia = resistencia;
    }

    public boolean isEscudo() {
        return escudo;
    }

    public void setEscudo(boolean escudo) {
        this.escudo = escudo;
    }

    public String getCriaturaApoyo() {
        return criaturaApoyo;
    }

    public void setCriaturaApoyo(String criaturaApoyo) {
        this.criaturaApoyo = criaturaApoyo;
    }

}
