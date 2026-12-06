package com.upiicsa.modelo.enumeraciones;

public enum TipoEntradaBitacora {

    ATAQUE("ATAQUE NORMAL"),
    HABILIDAD("HABILIDAD ESPECIAL"),
    INTERCAMBIO("INTERCAMBIO DE ARMAS"),
    FIN("FIN DEL COMBATE");

    private final String texto;

    TipoEntradaBitacora(String texto) {
        this.texto = texto;
    }

    public String getTexto() {
        return texto;
    }
}