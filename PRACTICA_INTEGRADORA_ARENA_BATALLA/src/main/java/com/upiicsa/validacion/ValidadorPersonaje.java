package com.upiicsa.validacion;

import com.upiicsa.excepciones.PersonajeException;
import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.regex.Pattern;

public class ValidadorPersonaje {

    private static final Pattern PATRON_ID
            = Pattern.compile("^PER-\\d{3}$");

    private static final Pattern PATRON_NOMBRE
            = Pattern.compile("^[A-ZÁÉÍÓÚÑ][a-zA-ZáéíóúñÑ0-9\\s]{2,24}$");

    private static final Pattern PATRON_IMAGEN
            = Pattern.compile("^.+\\.(png|jpg|jpeg)$", Pattern.CASE_INSENSITIVE);

    private static final Pattern PATRON_TEXTO
            = Pattern.compile("^[\\p{L}0-9][\\p{L}0-9\\s.'’-]{1,29}$");

    private static final Pattern PATRON_FRASE
            = Pattern.compile("^[\\p{L}0-9][\\p{L}0-9\\s.,;:!?¿¡'\"()’-]{1,99}$");

    private static final Pattern PATRON_MUNICION
            = Pattern.compile("^Flecha\\s+de\\s+[\\p{L}0-9][\\p{L}0-9\\s-]{1,20}$",
                    Pattern.CASE_INSENSITIVE);

    public static boolean esIdValido(String id) {
        return id != null && PATRON_ID.matcher(id.trim()).matches();
    }

    public static boolean esNombreValido(String nombre) {
        return nombre != null && PATRON_NOMBRE.matcher(nombre.trim()).matches();
    }

    public static boolean esImagenValida(String ruta) {
        return ruta != null && PATRON_IMAGEN.matcher(ruta.trim()).matches();
    }

    public static void validarEstadisticasGenerales(
            int vida,
            int fuerza,
            int poder,
            int defensa,
            String arma) {

        validarRango(vida, RangoEstadistica.VIDA);
        validarRango(fuerza, RangoEstadistica.FUERZA);
        validarRango(poder, RangoEstadistica.PODER);
        validarRango(defensa, RangoEstadistica.DEFENSA);

        validarTexto(arma, "Arma");
    }

    public static void validarHabilidadesEspeciales(
            String clase,
            List<String> habilidades) {

        String habilidadExtra1 = habilidades.get(0);
        String habilidadExtra2 = habilidades.get(1);
        String habilidadExtra3 = habilidades.get(2);
        String habilidadExtra4 = habilidades.get(3);

        ClaseCombatiente claseE = ClaseCombatiente.valueOf(
                clase.toUpperCase()
        );

        switch (claseE) {

            case ARQUERO:
                validarEstadisticasArquero(
                        habilidadExtra1, habilidadExtra2);
                break;

            case BARBARO:
                validarEstadisticasBarbaro(
                        habilidadExtra1, habilidadExtra2, habilidadExtra3);
                break;

            case BARDO:
                validarEstadisticasBardo(habilidadExtra1);
                break;

            case CABALLERO:
                validarEstadisticasCaballero(
                        habilidadExtra1, habilidadExtra2, habilidadExtra3);
                break;

            case GOLEM:
                validarEstadisticasGolem(
                        habilidadExtra1, habilidadExtra2);
                break;

            case NINFA:
                validarEstadisticasNinfa(
                        habilidadExtra1, habilidadExtra2, habilidadExtra3);
                break;

            case ORCO:
                validarEstadisticasOrco(
                        habilidadExtra1, habilidadExtra2,
                        habilidadExtra3, habilidadExtra4);
                break;

            case POLINENE:
                validarEstadisticasPolinene(
                        habilidadExtra1, habilidadExtra2);
                break;

            case SAIYAN:
                validarEstadisticasSaiyan(
                        habilidadExtra1, habilidadExtra2, habilidadExtra3);
                break;

            case STAND:
                validarEstadisticasStand(
                        habilidadExtra1, habilidadExtra2,
                        habilidadExtra3, habilidadExtra4);
                break;
        }
    }

    public static void validarEstadisticas(String clase,
            int vida, int fuerza, int poder, int defensa, String arma,
            List<String> habilidades) {

        validarEstadisticasGenerales(
                vida, fuerza, poder, defensa, arma
        );

        validarHabilidadesEspeciales(clase, habilidades);
    }

    private static void validarEstadisticasArquero(
            String rango, String municion) {

        validarRango(rango, RangoEstadistica.RANGO);
        validarPatron(municion, "Munición", PATRON_MUNICION);
    }

    private static void validarEstadisticasBarbaro(
            String estamina, String resistencia, String armaAdicional) {

        validarRango(estamina, RangoEstadistica.ESTAMINA);
        validarRango(resistencia, RangoEstadistica.RESISTENCIA);
        validarTexto(armaAdicional, "Arma Adicional");
    }

    private static void validarEstadisticasBardo(String inspiracion) {

        validarRango(inspiracion, RangoEstadistica.INSPIRACION);
    }

    private static void validarEstadisticasCaballero(
            String armadura,
            String resistencia,
            String criaturaApoyo) {

        validarRango(armadura, RangoEstadistica.ARMADURA);
        validarRango(resistencia, RangoEstadistica.RESISTENCIA);

        validarTexto(criaturaApoyo, "Criatura de Apoyo");
    }

    private static void validarEstadisticasGolem(
            String resistencia, String elemento) {

        validarRango(resistencia, RangoEstadistica.RESISTENCIA);
        validarTexto(elemento, "Elemento");
    }

    private static void validarEstadisticasNinfa(
            String elemento, String nivelSeduccion, String experiencia) {

        validarTexto(elemento, "Elemento");

        validarRango(nivelSeduccion, RangoEstadistica.NIVEL_SEDUCCION);

        validarRango(experiencia, RangoEstadistica.EXPERIENCIA);
    }

    private static void validarEstadisticasOrco(
            String colmillos, String tamano, String color, String aditamento) {

        validarRango(colmillos, RangoEstadistica.COLMILLOS);
        validarTexto(tamano, "Tamaño");
        validarTexto(color, "Color");
        validarTexto(aditamento, "Aditamento");
    }

    private static void validarEstadisticasPolinene(
            String cantidadPolimonedas, String inteligencia) {

        validarRango(cantidadPolimonedas, RangoEstadistica.POLIMONEDAS);

        validarRango(inteligencia, RangoEstadistica.INTELIGENCIA);
    }

    private static void validarEstadisticasSaiyan(
            String celulasZ, String zenkai, String ki) {

        validarRango(celulasZ, RangoEstadistica.CELULAS_Z);

        validarRango(zenkai, RangoEstadistica.ZENKAI);

        validarRango(ki, RangoEstadistica.KI);
    }

    private static void validarEstadisticasStand(
            String rango, String tipo, String frase, String usuario) {

        validarRango(rango, RangoEstadistica.RANGO);
        validarTexto(tipo, "Tipo");
        validarFrase(frase, "Frase");
        validarTexto(usuario, "Usuario");
    }

    private static void validarRango(
            String valor,
            RangoEstadistica estadistica) {

        int numero = Integer.parseInt(valor.trim());
        validarRango(numero, estadistica);
    }

    private static void validarRango(
            int valor,
            RangoEstadistica estadistica) {

        if (valor < estadistica.getMinimo()
                || valor > estadistica.getMaximo()) {

            throw new PersonajeException(
                    estadistica.getNombreAtributo() + " debe estar entre "
                    + estadistica.getMinimo() + " y "
                    + estadistica.getMaximo() + "."
            );
        }
    }

    private static void validarTexto(String valor, String atributo) {
        validarPatron(valor, atributo, PATRON_TEXTO);
    }

    private static void validarFrase(String valor, String atributo) {
        validarPatron(valor, atributo, PATRON_FRASE);
    }

    private static void validarPatron(
            String valor, String atributo, Pattern patron) {

        if (valor == null || !patron.matcher(valor.trim()).matches()) {
            throw new PersonajeException(
                    atributo + " no tiene un formato valido o excede la longitud permitida.");
        }
    }

    public static boolean validarFormatoFecha(String fecha) {
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        formato.setLenient(false);

        try {
            ParsePosition posicion = new ParsePosition(0);
            Date resultado = formato.parse(fecha, posicion);

            return resultado != null
                    && posicion.getIndex() == fecha.length();

        } catch (Exception e) {
            return false;
        }
    }
}
