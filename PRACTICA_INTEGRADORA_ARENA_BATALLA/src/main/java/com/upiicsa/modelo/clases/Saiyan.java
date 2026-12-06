package com.upiicsa.modelo.clases;

import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.util.LinkedHashMap;
import java.util.Map;

public class Saiyan extends PersonajeBase {

    private boolean cola;
    private int celulasZ;
    private int zenkai;
    private int ki;

    public Saiyan(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen, boolean cola, int celulasZ, int zenkai, int ki) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
        this.cola = cola;
        this.celulasZ = celulasZ;
        this.zenkai = zenkai;
        this.ki = ki;
    }

    public Saiyan(Saiyan original) {
        super((PersonajeBase) original);
        this.cola = original.isCola();
        this.celulasZ = original.getCelulasZ();
        this.zenkai = original.getZenkai();
        this.ki = original.ki;
    }

    public Saiyan(String id, String nombre, int vida, int fuerza, int poder, int defensa, String arma, String rutaImagen) {
        super(id, nombre, vida, fuerza, poder, defensa, arma, rutaImagen);
    }

    @Override
    public String ejecutarAtaque(PersonajeBase objetivo) {
        int dano = getFuerza() + getPoder() / 2 + getKi() / 40;
        return getNombre() + " lanza un ataque de energía Saiyan. " + objetivo.recibirDano(dano);
    }

    @Override
    public String getHabilidadEspecial() {
        return "Cargar ki y transformar";
    }

    @Override
    public String ejecutarHabilidadEspecial(PersonajeBase objetivo) {
        return cargarKiYTransformar(objetivo);
    }

    public String cargarKiYTransformar(PersonajeBase objetivo) {
        setKi(Math.min(RangoEstadistica.KI.getMaximo(), getKi() + getCelulasZ() * 10));
        int fuerzaOriginal = getFuerza();
        int poderOriginal = getPoder();
        try {
            setFuerza((int) (fuerzaOriginal * 1.3));
            setPoder((int) (poderOriginal * 1.3));
            String zenkai = "";
            if (getVida() * 100 / getVidaMaxima() < 30) {
                setFuerza(getFuerza() + getZenkai() / 2);
                setPoder(getPoder() + getZenkai() / 2);
                zenkai = " ¡Zenkai +" + getZenkai() / 2 + "!";
            }
            int dano = getFuerza() + getPoder() / 2 + getKi() / 40;
            return getNombre() + (isCola() ? ", con la cola erizada," : "") + " carga su ki a " + getKi()
                    + " y se transforma." + zenkai + " " + objetivo.recibirDano(dano);
        } finally {
            setFuerza(fuerzaOriginal);
            setPoder(poderOriginal);
        }
    }

    @Override
    public String getTipoClase() {
        return "Saiyan";
    }

    @Override
    public PersonajeBase crearCopia() {
        return new Saiyan(this);
    }

    @Override
    public Map<String, Object> getAtributosClase() {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("celulasZ", getCelulasZ());
        atributos.put("zenkai", getZenkai());
        atributos.put("ki", getKi());
        atributos.put("cola", isCola());
        return atributos;
    }

    public boolean isCola() {
        return cola;
    }

    public void setCola(boolean cola) {
        this.cola = cola;
    }

    public int getCelulasZ() {
        return celulasZ;
    }

    public void setCelulasZ(int celulasZ) {
        this.celulasZ = celulasZ;
    }

    public int getZenkai() {
        return zenkai;
    }

    public void setZenkai(int zenkai) {
        this.zenkai = zenkai;
    }

    public int getKi() {
        return ki;
    }

    public void setKi(int ki) {
        this.ki = ki;
    }

}
