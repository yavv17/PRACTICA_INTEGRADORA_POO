package com.upiicsa.modelo;

import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.persistencia.BatallaHibernateDAO;
import com.upiicsa.persistencia.PersonajeDAO;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class GestorArenaModelo {

    private List<PersonajeBase> personajes = new ArrayList<>();
    private List<HistorialBatalla> batallas = new ArrayList<>();
    private PersonajeBase combatiente1;
    private PersonajeBase combatiente2;
    private final PersonajeDAO personajeDAO = new PersonajeDAO();
    private final BatallaHibernateDAO batallaHibernateDAO = new BatallaHibernateDAO();

    public void agregar(PersonajeBase nuevo) throws IllegalArgumentException, SQLException {
        // TODO: Validar que no exista otro personaje con el mismo ID antes de agregar. 
        // En Unidad V: Invocar aquí a personajeDAO.insertar(nuevo) y sincronizar 'personaje'.
        if (buscarPorId(nuevo.getId()) != null) {
            throw new IllegalArgumentException(
                    "Ya existe un combatiente con ID " + nuevo.getId()
            );
        }

        personajeDAO.insertar(nuevo);

        personajes.add(nuevo);

    }

    public List<PersonajeBase> obtenerTodos() {
        return new ArrayList<>(personajes);
    }

    public PersonajeBase buscarPorId(String id) {
        for (PersonajeBase personajes : personajes) {
            if (personajes.getId().equals(id)) {
                return personajes;
            }
        }

        return null;
    }

    public PersonajeBase buscarPersonajeBD(String id) throws SQLException {
        return personajeDAO.buscarPorId(id);
    }

    public boolean actualizar(PersonajeBase actualizado) throws SQLException {
        int indice = -1;

        for (int i = 0; i < personajes.size(); i++) {
            if (personajes.get(i).getId().equals(actualizado.getId())) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            return false;
        }

        boolean resultado = personajeDAO.actualizar(actualizado);

        if (resultado) {
            personajes.set(indice, actualizado);
        }

        return resultado;
    }

    public boolean eliminar(String id) throws SQLException {
        int indice = -1;

        for (int i = 0; i < personajes.size(); i++) {
            if (personajes.get(i).getId().equals(id)) {
                indice = i;
                break;
            }
        }

        if (indice == -1) {
            return false;
        }

        boolean resultado = personajeDAO.eliminar(id);

        if (resultado) {
            personajes.remove(indice);
        }

        return resultado;
    }

    public void cargarRoster() throws SQLException {
        List<PersonajeBase> personajess = personajeDAO.listarTodos();

        personajes.clear();
        personajes.addAll(personajess);
    }

    public void iniciarCombate(PersonajeBase original1,
            PersonajeBase original2) {
        combatiente1 = original1.crearCopia();
        combatiente2 = original1.crearCopia();
    }

    public PersonajeBase getCombatiente1() {
        return combatiente1;
    }

    public PersonajeBase getCombatiente2() {
        return combatiente2;
    }

    public void cargarCombates() {
        List<HistorialBatalla> historial
                = batallaHibernateDAO.obtenerHistorial();

        batallas.clear();
        batallas.addAll(historial);
    }

    public List<HistorialBatalla> obtenerCombates() {
        return new ArrayList<>(batallas);
    }

    public void agregarCombate(HistorialBatalla batalla) {
        batallaHibernateDAO.registrarBatalla(batalla);

        batallas.add(batalla);
    }

    public void cargarCombateFecha(LocalDate fecha) {
        batallas = batallaHibernateDAO.obtenerHistorialFecha(fecha);
    }

    public void intercambiarArmas() throws SQLException {

        if (combatiente1 == null || combatiente2 == null) {
            throw new IllegalStateException(
                    "No hay dos combatientes seleccionados."
            );
        }

        // Obtener las armas actuales
        String arma1 = combatiente1.getArma();
        String arma2 = combatiente2.getArma();

        // Persistir el intercambio en la base de datos
        personajeDAO.intercambiarArmas(
                combatiente1.getId(), arma2,
                combatiente2.getId(), arma1
        );

        // Actualizar las copias utilizadas durante el combate
        combatiente1.setArma(arma2);
        combatiente2.setArma(arma1);

        // Actualizar los personajes originales del roster
        PersonajeBase original1 = buscarPorId(combatiente1.getId());
        PersonajeBase original2 = buscarPorId(combatiente2.getId());

        if (original1 != null) {
            original1.setArma(arma2);
        }

        if (original2 != null) {
            original2.setArma(arma1);
        }
    }

}
