package com.upiicsa.persistencia;

import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.utilidades.FabricaPersonajes;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConsultasBDTest {

    private static final String ID_1 = "PER-998";
    private static final String ID_2 = "PER-999";

    private final PersonajeDAO personajeDAO = new PersonajeDAO();
    private final FabricaPersonajes fabrica = new FabricaPersonajes();

    @BeforeEach
    void limpiarAntes() {
        limpiarRegistrosDePrueba();
    }

    @AfterEach
    void limpiarDespues() {
        limpiarRegistrosDePrueba();
    }

    private void limpiarRegistrosDePrueba() {
        personajeDAO.eliminar(ID_1);
        personajeDAO.eliminar(ID_2);
    }

    private PersonajeBase crearOrco(String id, String nombre, String arma) {
        Map<String, Object> atributos = new LinkedHashMap<>();
        atributos.put("colmillos", 12);
        atributos.put("tamano", "Grande");
        atributos.put("color", "Verde");
        atributos.put("aditamento", "Casco");

        return fabrica.crear("Orco", id, nombre, 500, 120, 80, 40, arma,
                "src/main/resources/imagenes/Image_Avatar_Default_Orco.png", atributos);
    }

    @Test
    void insertarYBuscarReconstruyeLaSubclaseCompleta() {
        PersonajeBase orco = crearOrco(ID_1, "Prueba Insertar", "Hacha");

        personajeDAO.insertar(orco);
        PersonajeBase leido = personajeDAO.buscarPorId(ID_1);

        assertNotNull(leido);
        assertEquals("Orco", leido.getTipoClase());
        assertEquals("Prueba Insertar", leido.getNombre());
        assertEquals(120, leido.getFuerza());
        assertEquals(orco.getRutaImagen(), leido.getRutaImagen());
        assertEquals(orco.getAtributosClase(), leido.getAtributosClase());
    }

    @Test
    void listarTodosIncluyeAlPersonajeInsertado() {
        personajeDAO.insertar(crearOrco(ID_1, "Prueba Listar", "Hacha"));

        List<PersonajeBase> todos = personajeDAO.listarTodos();

        assertTrue(todos.stream().anyMatch(p -> p.getId().equals(ID_1)));
    }

    @Test
    void actualizarCambiaLosDatosGuardados() {
        personajeDAO.insertar(crearOrco(ID_1, "Prueba Original", "Hacha"));

        boolean actualizado = personajeDAO.actualizar(crearOrco(ID_1, "Prueba Editada", "Mazo"));
        PersonajeBase leido = personajeDAO.buscarPorId(ID_1);

        assertTrue(actualizado);
        assertEquals("Prueba Editada", leido.getNombre());
        assertEquals("Mazo", leido.getArma());
    }

    @Test
    void actualizarUnIdQueNoExisteRegresaFalse() {
        assertFalse(personajeDAO.actualizar(crearOrco(ID_1, "Prueba Fantasma", "Hacha")));
    }

    @Test
    void eliminarBorraElRegistro() {
        personajeDAO.insertar(crearOrco(ID_1, "Prueba Eliminar", "Hacha"));

        assertTrue(personajeDAO.eliminar(ID_1));
        assertNull(personajeDAO.buscarPorId(ID_1));
        assertFalse(personajeDAO.eliminar(ID_1));
    }

    @Test
    void intercambiarArmasActualizaAmbosPersonajes() {
        personajeDAO.insertar(crearOrco(ID_1, "Prueba Uno", "Hacha"));
        personajeDAO.insertar(crearOrco(ID_2, "Prueba Dos", "Espada"));

        personajeDAO.intercambiarArmas(ID_1, "Espada", ID_2, "Hacha");

        assertEquals("Espada", personajeDAO.buscarPorId(ID_1).getArma());
        assertEquals("Hacha", personajeDAO.buscarPorId(ID_2).getArma());
    }

    @Test
    void unIdConInyeccionSqlNoDevuelveResultados() {
        personajeDAO.insertar(crearOrco(ID_1, "Prueba Inyeccion", "Hacha"));

        assertNull(personajeDAO.buscarPorId("PER-998' OR '1'='1"));
    }

    @Test
    void consultarHistorialDeBatallasConHibernate() {
        List<HistorialBatalla> historial = new BatallaHibernateDAO().obtenerHistorial();

        assertNotNull(historial);
    }
}