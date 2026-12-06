package com.upiicsa.modelo;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upiicsa.componentes.estilos.EstiloPersonaje;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.utilidades.FabricaPersonajes;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AtributosClaseTest {

    private final FabricaPersonajes fabrica = new FabricaPersonajes();
    private final ObjectMapper mapper = new ObjectMapper();

    // Hace lo mismo que la app:
    // 1. Crea el personaje con FabricaPersonajes (como cuando se lee de la BD)
    // 2. Revisa que getAtributosClase() regrese los mismos datos y en el mismo orden
    // 3. Lo convierte a JSON y de regreso (como el DAO) y revisa que no se pierda nada
    private void verificarClase(String clase, Map<String, Object> esperados) throws Exception {
        PersonajeBase personaje = crear(clase, esperados);

        assertEquals(clase, personaje.getTipoClase());
        assertEquals(new ArrayList<>(esperados.keySet()),
                new ArrayList<>(personaje.getAtributosClase().keySet()),
                "Orden de los atributos de " + clase);
        assertEquals(esperados, personaje.getAtributosClase(),
                "Valores de los atributos de " + clase);

        String json = mapper.writeValueAsString(personaje.getAtributosClase());
        PersonajeBase reconstruido = crear(clase, leerJson(json));

        assertEquals(personaje.getAtributosClase(), reconstruido.getAtributosClase(),
                "Guardar y leer en JSON cambió los datos de " + clase);
    }

    private PersonajeBase crear(String clase, Map<String, Object> atributos) {
        return fabrica.crear(clase, "PER-001", "Prueba", 100, 50, 50, 20,
                "Espada", "avatar.png", atributos);
    }

    private Map<String, Object> leerJson(String json) throws Exception {
        return mapper.readValue(json, new TypeReference<Map<String, Object>>() {
        });
    }

    // Arma un LinkedHashMap rápido: mapa("clave1", valor1, "clave2", valor2...)
    private Map<String, Object> mapa(Object... claveValor) {
        Map<String, Object> m = new LinkedHashMap<>();
        for (int i = 0; i < claveValor.length; i += 2) {
            m.put((String) claveValor[i], claveValor[i + 1]);
        }
        return m;
    }

    @Test
    void arquero() throws Exception {
        verificarClase("Arquero", mapa("rango", 5, "municion", "Flecha de fuego", "cantidadMunicion", 8));
    }

    @Test
    void barbaro() throws Exception {
        verificarClase("Barbaro", mapa("estamina", 80, "resistencia", 60, "armaAdicional", "Hacha"));
    }

    @Test
    void bardo() throws Exception {
        verificarClase("Bardo", mapa("inspiracion", 70, "velocidadAtaque", 3));
    }

    @Test
    void caballero() throws Exception {
        verificarClase("Caballero", mapa("armadura", 90, "resistencia", 50,
                "criaturaApoyo", "Grifo", "escudo", true));
    }

    @Test
    void golem() throws Exception {
        verificarClase("Golem", mapa("resistencia", 120, "elemento", "Roca"));
    }

    @Test
    void ninfa() throws Exception {
        verificarClase("Ninfa", mapa("elemento", "Agua", "nivelSeduccion", 40, "experiencia", 3000));
    }

    @Test
    void orco() throws Exception {
        verificarClase("Orco", mapa("colmillos", 4, "tamano", "Grande",
                "color", "Verde", "aditamento", "Casco"));
    }

    @Test
    void polinene() throws Exception {
        verificarClase("Polinene", mapa("cantidadPolimonedas", 500, "inteligencia", 90,
                "nivelAura", 20, "tamear", false));
    }

    @Test
    void saiyan() throws Exception {
        verificarClase("Saiyan", mapa("celulasZ", 3, "zenkai", 20, "ki", 800, "cola", true));
    }

    @Test
    void stand() throws Exception {
        verificarClase("Stand", mapa("rango", 2, "tipo", "Cercano",
                "frase", "Ora ora", "usuario", "Jotaro"));
    }

    // Punto 1: un JSON con el formato viejo (cola al principio)
    // se debe seguir leyendo bien
    @Test
    void jsonViejoDeLaBDSigueFuncionando() throws Exception {
        String jsonViejo = "{\"cola\":true,\"celulasZ\":3,\"zenkai\":10,\"ki\":500}";

        PersonajeBase saiyan = crear("Saiyan", leerJson(jsonViejo));

        assertEquals(List.of("celulasZ", "zenkai", "ki", "cola"),
                new ArrayList<>(saiyan.getAtributosClase().keySet()));
        assertEquals(true, saiyan.getAtributosClase().get("cola"));
        assertEquals(500, saiyan.getAtributosClase().get("ki"));
    }

    // Punto 4: los textos que se muestran en pantalla
    @Test
    void nombresYValoresLegibles() {
        assertEquals("Nivel Seduccion", EstiloPersonaje.nombreLegible("nivelSeduccion"));
        assertEquals("Cantidad Polimonedas", EstiloPersonaje.nombreLegible("cantidadPolimonedas"));
        assertEquals("Sí", EstiloPersonaje.valorLegible(true));
        assertEquals("No", EstiloPersonaje.valorLegible(false));
        assertEquals("15", EstiloPersonaje.valorLegible(15));
    }

    // Revisa un JSON real copiado de la BD en línea:
// el orden debe quedar como el método nuevo y los valores no deben cambiar
    private void verificarJsonReal(String clase, String json, Map<String, Object> esperados) throws Exception {
        PersonajeBase personaje = crear(clase, leerJson(json));
        Map<String, Object> atributos = personaje.getAtributosClase();

        assertEquals(new ArrayList<>(esperados.keySet()), new ArrayList<>(atributos.keySet()),
                "Orden de los atributos de " + clase);
        assertEquals(esperados, atributos,
                "Valores de los atributos de " + clase);
    }

// PER-008 en la BD
    @Test
    void jsonRealCaballero() throws Exception {
        verificarJsonReal("Caballero",
                """
            {"resistencia":150,"criaturaApoyo":"Caballo","escudo":false,"armadura":150}
            """,
                mapa("armadura", 150, "resistencia", 150, "criaturaApoyo", "Caballo", "escudo", false));
    }

// PER-013 en la BD
    @Test
    void jsonRealSaiyan() throws Exception {
        verificarJsonReal("Saiyan",
                """
            {"zenkai":100,"ki":100,"cola":true,"celulasZ":10}
            """,
                mapa("celulasZ", 10, "zenkai", 100, "ki", 100, "cola", true));
    }

// PER-006 en la BD
    @Test
    void jsonRealOrco() throws Exception {
        verificarJsonReal("Orco",
                """
            {"colmillos":20,"color":"azul","aditamento":"si","tamano":"500"}
            """,
                mapa("colmillos", 20, "tamano", "500", "color", "azul", "aditamento", "si"));
    }
}
