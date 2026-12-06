package com.upiicsa.persistencia;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upiicsa.excepciones.PersistenciaException;
import com.upiicsa.modelo.repositorio.PersonajeRepositorio;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.upiicsa.utilidades.FabricaPersonajes;

public class PersonajeDAO implements PersonajeRepositorio {

    private final FabricaPersonajes fabricaPersonajes = new FabricaPersonajes();
    private static final ObjectMapper MAPPER = new ObjectMapper();

    @Override
    public void insertar(PersonajeBase p) throws PersistenciaException {
        String sql = "INSERT INTO personajes (id, nombre, tipo_clase, vida, vida_maxima, "
                + "fuerza, poder, defensa, arma, ruta_imagen, atributos_extra) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            // TODO: Asignar los 11 parámetros con ps.setString(...) y ps.setInt(...)
            // Tip: Usa p.getTipoClase() y serializa los atributos propios en 'atributos_extra'.
            ps.setString(1, p.getId());
            ps.setString(2, p.getNombre());
            ps.setString(3, p.getTipoClase());
            ps.setInt(4, p.getVida());
            ps.setInt(5, p.getVidaMaxima());
            ps.setInt(6, p.getFuerza());
            ps.setInt(7, p.getPoder());
            ps.setInt(8, p.getDefensa());
            ps.setString(9, p.getArma());
            ps.setString(10, p.getRutaImagen());
            ps.setString(11, convertirAJson(p.getAtributosClase()));

            ps.executeUpdate();
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo insertar personaje", ex);
        }
    }

    @Override
    public List<PersonajeBase> listarTodos() throws PersistenciaException {
        List<PersonajeBase> lista = new ArrayList<>();
        String sql = "SELECT * FROM personajes ORDER BY id ASC";

        try (Connection con = ConexionBD.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                // TODO: Invocar reconstruirSubclase(rs) y agregar el objeto a 'lista'
                PersonajeBase nuevo = reconstruirSubclase(rs);
                lista.add(nuevo);
            }
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudieron obtener los personajes", ex);
        }
        return lista;
    }

    @Override
    public PersonajeBase buscarPorId(String id) throws PersistenciaException {
        String sql = "SELECT * FROM personajes WHERE id = ?";

        try (Connection con = ConexionBD.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return reconstruirSubclase(rs);
                }
            }
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo buscar el personaje", ex);
        }

        return null;
    }

    @Override
    public boolean actualizar(PersonajeBase p) throws PersistenciaException {
        String sql = "UPDATE personajes SET nombre=?, tipo_clase=?, vida=?, vida_maxima=?,"
                + "fuerza=?, poder=?,defensa=?, arma=?, ruta_imagen=?,"
                + "atributos_extra=? WHERE id=?";
        // TODO: Implementar PreparedStatement y retornar ps.executeUpdate() > 0

        try (Connection con = ConexionBD.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setString(2, p.getTipoClase());
            ps.setInt(3, p.getVida());
            ps.setInt(4, p.getVidaMaxima());
            ps.setInt(5, p.getFuerza());
            ps.setInt(6, p.getPoder());
            ps.setInt(7, p.getDefensa());
            ps.setString(8, p.getArma());
            ps.setString(9, p.getRutaImagen());
            ps.setString(10, convertirAJson(p.getAtributosClase()));
            ps.setString(11, p.getId());

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo actualizar personaje", ex);
        }
    }

    @Override
    public boolean eliminar(String id) throws PersistenciaException {
        String sql = "DELETE FROM personajes WHERE id = ?";
        // TODO: Implementar PreparedStatement y retornar ps.executeUpdate() > 0
        try (Connection con = ConexionBD.obtenerConexion(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, id);

            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo eliminar personaje", ex);
        }
    }

    @Override
    public void intercambiarArmas(String id1, String armaNueva1,
            String id2, String armaNueva2) throws PersistenciaException {
        String sql = "UPDATE personajes SET arma = ? WHERE id = ?";
        try (Connection con = ConexionBD.obtenerConexion()) {
            con.setAutoCommit(false); // Inicia unidad atómica
            try (PreparedStatement ps = con.prepareStatement(sql)) {
                // TODO: Ejecutar el UPDATE para id1 y luego para id2; confirmar con con.commit()
                ps.setString(1, armaNueva1);
                ps.setString(2, id1);

                int resultado1 = ps.executeUpdate();

                if (resultado1 == 0) {
                    throw new SQLException("No se encontro al primer combatiente");
                }

                ps.setString(1, armaNueva2);
                ps.setString(2, id2);

                int resultado2 = ps.executeUpdate();

                if (resultado2 == 0) {
                    throw new SQLException("No se encontro al segundo combatiente");
                }

                con.commit();
            } catch (SQLException ex) {
                con.rollback(); // Revierte ambos cambios ante cualquier error
                throw ex;
            }
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo intercambiar las armas", ex);
        }
    }

    private PersonajeBase reconstruirSubclase(ResultSet rs) throws PersistenciaException {
        try {

            String tipo = rs.getString("tipo_clase");
            String json = rs.getString("atributos_extra");

            Map<String, Object> atributos;

            try {
                atributos = new ObjectMapper().readValue(
                        json,
                        new TypeReference<Map<String, Object>>() {
                }
                );

            } catch (com.fasterxml.jackson.core.JsonProcessingException ex) {
                throw new IllegalArgumentException(
                        "Error al interpretar los atributos JSON del personaje: " + tipo,
                        ex
                );
            }

            return fabricaPersonajes.crear(
                    tipo,
                    rs.getString("id"),
                    rs.getString("nombre"),
                    rs.getInt("vida"),
                    rs.getInt("fuerza"),
                    rs.getInt("poder"),
                    rs.getInt("defensa"),
                    rs.getString("arma"),
                    rs.getString("ruta_imagen"),
                    atributos
            );
        } catch (SQLException ex) {
            throw new PersistenciaException("No se pudo reconstruir la subclase", ex);
        }
    }

    private String convertirAJson(Map<String, Object> atributos) {
        try {
            return MAPPER.writeValueAsString(atributos);
        } catch (JsonProcessingException ex) {
            throw new PersistenciaException("No se pudieron convertir los atributos de la clase", ex);
        }
    }

}
