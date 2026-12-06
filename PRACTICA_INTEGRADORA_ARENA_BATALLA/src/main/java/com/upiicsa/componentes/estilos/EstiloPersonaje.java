package com.upiicsa.componentes.estilos;

import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import java.awt.Color;
import javax.swing.ImageIcon;

public final class EstiloPersonaje {

    private EstiloPersonaje() {
    }
    private static final Color COLOR_DEFAULT = Color.WHITE;
    private static final Color COLOR_ARQUERO = new Color(76, 151, 174);
    private static final Color COLOR_BARBARO = new Color(199, 162, 107);
    private static final Color COLOR_BARDO = new Color(180, 154, 216);
    private static final Color COLOR_CABALLERO = new Color(62, 119, 110);
    private static final Color COLOR_GOLEM = new Color(154, 166, 184);
    private static final Color COLOR_NINFA = new Color(229, 160, 192);
    private static final Color COLOR_ORCO = new Color(205, 105, 105);
    private static final Color COLOR_POLINENE = new Color(214, 193, 111);
    private static final Color COLOR_SAIYAN = new Color(230, 149, 75);
    private static final Color COLOR_STAND = new Color(105, 145, 220);

    private static final String RUTA_ICONOS = "src/main/resources/iconos/boton_habilidad_clase_40X40/";

    private static final ImageIcon ICONO_ARQUERO = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_arquero.png");
    private static final ImageIcon ICONO_BARBARO = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_barbaro.png");
    private static final ImageIcon ICONO_BARDO = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_bardo.png");
    private static final ImageIcon ICONO_CABALLERO = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_caballero.png");
    private static final ImageIcon ICONO_GOLEM = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_golem.png");
    private static final ImageIcon ICONO_NINFA = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_ninfa.png");
    private static final ImageIcon ICONO_ORCO = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_orco.png");
    private static final ImageIcon ICONO_POLINENE = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_polinene.png");
    private static final ImageIcon ICONO_SAIYAN = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_saiyan.png");
    private static final ImageIcon ICONO_STAND = new ImageIcon(RUTA_ICONOS + "icono_habilidad_clase_stand.png");

    public static Color colorDe(ClaseCombatiente clase) {
        if (clase == null) {
            return COLOR_DEFAULT;
        }
        return switch (clase) {
            case ARQUERO ->
                COLOR_ARQUERO;
            case BARBARO ->
                COLOR_BARBARO;
            case BARDO ->
                COLOR_BARDO;
            case CABALLERO ->
                COLOR_CABALLERO;
            case GOLEM ->
                COLOR_GOLEM;
            case NINFA ->
                COLOR_NINFA;
            case ORCO ->
                COLOR_ORCO;
            case POLINENE ->
                COLOR_POLINENE;
            case SAIYAN ->
                COLOR_SAIYAN;
            case STAND ->
                COLOR_STAND;
        };
    }

    public static Color colorDe(Object valor) {
        return colorDe(buscarClase(valor));
    }

    public static ImageIcon iconoDe(ClaseCombatiente clase) {
        if (clase == null) {
            return null;
        }
        return switch (clase) {
            case ARQUERO ->
                ICONO_ARQUERO;
            case BARBARO ->
                ICONO_BARBARO;
            case BARDO ->
                ICONO_BARDO;
            case CABALLERO ->
                ICONO_CABALLERO;
            case GOLEM ->
                ICONO_GOLEM;
            case NINFA ->
                ICONO_NINFA;
            case ORCO ->
                ICONO_ORCO;
            case POLINENE ->
                ICONO_POLINENE;
            case SAIYAN ->
                ICONO_SAIYAN;
            case STAND ->
                ICONO_STAND;
        };
    }

    public static ImageIcon iconoDe(Object valor) {
        return iconoDe(buscarClase(valor));
    }

    private static ClaseCombatiente buscarClase(Object valor) {
        if (valor == null) {
            return null;
        }
        for (ClaseCombatiente c : ClaseCombatiente.values()) {
            if (c.name().equalsIgnoreCase(valor.toString().trim())) {
                return c;
            }
        }
        return null;
    }

    public static String nombreLegible(String clave) {
        String nombre = clave.substring(0, 1).toUpperCase() + clave.substring(1);
        return nombre.replaceAll("([a-z])([A-Z])", "$1 $2");
    }

    public static String valorLegible(Object valor) {
        if (valor instanceof Boolean) {
            return (Boolean) valor ? "Si" : "No";
        }
        return String.valueOf(valor);
    }
}
