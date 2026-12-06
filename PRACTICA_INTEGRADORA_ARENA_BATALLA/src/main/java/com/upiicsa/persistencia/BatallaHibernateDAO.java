package com.upiicsa.persistencia;

import com.upiicsa.excepciones.PersistenciaException;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;
import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.repositorio.BatallaRepositorio;
import java.io.FileInputStream;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

public class BatallaHibernateDAO implements BatallaRepositorio {

    private static final EntityManagerFactory emf
            = Persistence.createEntityManagerFactory(
                    "ArenaPOOPersistenceUnit",
                    obtenerConfiguracion()
            );

    private static Map<String, String> obtenerConfiguracion() {

        Properties propiedades = new Properties();

        try {
            FileInputStream archivo
                    = new FileInputStream("db.properties");

            propiedades.load(archivo);
            archivo.close();

            Map<String, String> configuracion = new HashMap<>();

            configuracion.put(
                    "jakarta.persistence.jdbc.url",
                    propiedades.getProperty("db.url")
            );

            configuracion.put(
                    "jakarta.persistence.jdbc.user",
                    propiedades.getProperty("db.user")
            );

            configuracion.put(
                    "jakarta.persistence.jdbc.password",
                    propiedades.getProperty("db.password")
            );

            return configuracion;

        } catch (Exception ex) {
            throw new RuntimeException(ex);
        }
    }

    @Override
    public void registrarBatalla(HistorialBatalla batalla) throws PersistenciaException {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(batalla);
            em.getTransaction().commit();
        } catch (RuntimeException ex) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            throw new PersistenciaException(
                    "No se pudo registrar la batalla.",
                    ex
            );
        } finally {
            em.close();
        }
    }

    @Override
    public List<HistorialBatalla> obtenerHistorial()
            throws PersistenciaException {

        EntityManager em = emf.createEntityManager();

        try {
            return em.createQuery(
                    "SELECT h FROM HistorialBatalla h "
                    + "ORDER BY h.fechaRegistro DESC",
                    HistorialBatalla.class
            ).getResultList();

        } catch (RuntimeException ex) {

            throw new PersistenciaException(
                    "No se pudo consultar el historial de batallas",
                    ex
            );

        } finally {
            em.close();
        }
    }

    @Override
    public List<HistorialBatalla> obtenerHistorialFecha(LocalDate fecha)
            throws PersistenciaException {

        EntityManager em = emf.createEntityManager();

        try {
            LocalDateTime inicio = fecha.atStartOfDay();
            LocalDateTime fin = fecha.plusDays(1).atStartOfDay();

            return em.createQuery(
                    "SELECT b FROM HistorialBatalla b "
                    + "WHERE b.fechaRegistro >= :inicio "
                    + "AND b.fechaRegistro < :fin "
                    + "ORDER BY b.fechaRegistro DESC",
                    HistorialBatalla.class
            )
                    .setParameter("inicio", inicio)
                    .setParameter("fin", fin)
                    .getResultList();

        } catch (RuntimeException ex) {

            throw new PersistenciaException(
                    "No se pudo consultar el historial para la fecha seleccionada",
                    ex
            );

        } finally {
            em.close();
        }
    }
}
