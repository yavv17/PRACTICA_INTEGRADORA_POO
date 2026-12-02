package com.upiicsa.modelo.enumeraciones;

public enum RangoEstadistica {

    VIDA("Vida", 50, 1000),
    FUERZA("Fuerza", 10, 250),
    PODER("Poder", 10, 250),
    DEFENSA("Defensa", 0, 150),

    RANGO("Rango", 1, 10),

    ESTAMINA("Estamina", 0, 100),
    RESISTENCIA("Resistencia", 0, 150),

    INSPIRACION("Inspiración", 1, 100),

    ARMADURA("Armadura", 0, 150),

    NIVEL_SEDUCCION("Nivel de Seducción", 1, 100),
    EXPERIENCIA("Experiencia", 0, 10000),

    COLMILLOS("Colmillos", 1, 20),

    POLIMONEDAS("Cantidad de Polimonedas", 0, 100000),
    INTELIGENCIA("Inteligencia", 1, 100),

    CELULAS_Z("Células Z", 0, 10),
    ZENKAI("Zenkai", 0, 100),
    KI("Ki", 0, 1000);

    private final String nombreAtributo;
    private final int minimo;
    private final int maximo;

    RangoEstadistica(String nombreAtributo, int minimo, int maximo) {
        this.nombreAtributo = nombreAtributo;
        this.minimo = minimo;
        this.maximo = maximo;
    }

    public String getNombreAtributo() {
        return nombreAtributo;
    }

    public int getMinimo() {
        return minimo;
    }

    public int getMaximo() {
        return maximo;
    }
}