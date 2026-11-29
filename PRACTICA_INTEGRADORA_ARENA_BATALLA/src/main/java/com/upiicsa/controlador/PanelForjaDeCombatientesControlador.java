package com.upiicsa.controlador;

import com.upiicsa.modelo.*;
import com.upiicsa.validacion.ValidadorPersonaje;
import com.upiicsa.vista.PanelForjaDePersonajes;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import servicios.ImageKitServicio;
import utilidades.FabricaPersonajes;

public class PanelForjaDeCombatientesControlador implements ActionListener {

    private final GestorArenaModelo modelo;
    private final PanelForjaDePersonajes vista;

    private final ImageKitServicio imageKit = new ImageKitServicio();
    private final FabricaPersonajes fabricaPersonajes = new FabricaPersonajes();

    private String rutaAvatarActual = "";

    public PanelForjaDeCombatientesControlador(
            GestorArenaModelo modelo,
            PanelForjaDePersonajes vista) {

        this.modelo = modelo;
        this.vista = vista;

        this.vista.setControlador(this);

        cargarPersonajes();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object fuente = e.getSource();

        try {

            if (fuente == vista.getBtnSubirAvatar()) {

                String ruta = vista.abrirSelectorImagen();

                if (ruta != null && ValidadorPersonaje.esImagenValida(ruta)) {
                    rutaAvatarActual = ruta;
                } else if (ruta == null) {
                    rutaAvatarActual = "";
                }

            } else if (fuente == vista.getBtnGuardar()) {

                registrarCombatiente();

            } else if (fuente == vista.getBtnActualizar()) {

                actualizarCombatiente();

            } else if (fuente == vista.getBtnEliminar()) {

                eliminarCombatiente();

            } else if (fuente == vista.getBtnLimpiar()) {

                limpiarFormulario();

            } else if (fuente == vista.getComboClaseSelecionada()) {
                vista.actualizarElementosClase();
            }

        } catch (NumberFormatException ex) {

            vista.mostrarError(
                    "Error numérico: Verifica que los campos no estén vacíos."
            );

        } catch (IllegalArgumentException ex) {

            vista.mostrarAdvertencia(ex.getMessage());

        } catch (SQLException ex) {

            vista.mostrarAdvertencia(ex.getMessage());
        }
    }

    private void registrarCombatiente() throws SQLException {

        String clase = vista.obtenerClaseSeleccionada();
        String id = asignarID();

        String nombre = vista.obtenerNombreCapturado();
        int vida = vista.obtenerVidaCapturada();
        int fuerza = vista.obtenerFuerzaCapturada();
        int poder = vista.obtenerPoderCapturado();
        int defensa = vista.obtenerDefensaCapturada();

        String arma = vista.obtenerArmaCapturada();

        String[] habilidades = vista.obtenerHabilidadesExtra();

        String habilidadExtra1 = habilidades[0];
        String habilidadExtra2 = habilidades[1];
        String habilidadExtra3 = habilidades[2];
        String habilidadExtra4 = habilidades[3];

        String ruta = obtenerRutaImagen(clase);

        if (!ValidadorPersonaje.esNombreValido(nombre)) {
            throw new IllegalArgumentException("Nombre inválido.");
        }

        ValidadorPersonaje.validarEstadisticas(
                clase,
                vida,
                fuerza,
                poder,
                defensa,
                arma,
                habilidadExtra1,
                habilidadExtra2,
                habilidadExtra3,
                habilidadExtra4
        );

        String urlImagen = subirAvatar(id);

        PersonajeBase nuevo = crearInstanciaSegunClase(
                clase,
                id,
                nombre,
                vida,
                fuerza,
                poder,
                defensa,
                arma,
                ruta,
                habilidadExtra1,
                habilidadExtra2,
                habilidadExtra3,
                habilidadExtra4
        );

        nuevo.setRutaImagen(urlImagen);

        modelo.agregar(nuevo);

        vista.mostrarMensaje(
                "Combatiente registrado exitosamente."
        );

        vista.refrescarTabla(modelo.obtenerTodos());

        limpiarFormulario();
    }

    private void actualizarCombatiente() throws SQLException {

        String id = asignarID();

        PersonajeBase actual = modelo.buscarPorId(id);

        if (actual == null) {
            vista.mostrarError(
                    "Error: El ID " + id
                    + " no se encuentra dentro de la lista."
            );
            return;
        }

        /*
         * PENDIENTE:
         * Aquí se implementará la actualización de los atributos
         * del personaje existente.
         *
         * Tu código original todavía no contiene esa implementación.
         */
    }

    private void eliminarCombatiente() throws SQLException {

        String id = asignarID();

        boolean eliminado = modelo.eliminar(id);

        if (eliminado) {

            vista.mostrarMensaje(
                    "Combatiente eliminado exitosamente."
            );

            vista.refrescarTabla(modelo.obtenerTodos());

            limpiarFormulario();

        } else {

            vista.mostrarError(
                    "Error: El ID " + id
                    + " no se encuentra dentro de la lista."
            );
        }
    }

    private void limpiarFormulario() {
        vista.limpiarRegistro();
        rutaAvatarActual = "";
    }

    private void cargarPersonajes() {

        try {

            modelo.cargarRoster();

            List<PersonajeBase> personajes = modelo.obtenerTodos();

            vista.refrescarTabla(personajes);

        } catch (SQLException ex) {

            vista.mostrarError(
                    "Error al cargar los personajes: " + ex.getMessage()
            );

        } catch (Exception ex) {

            vista.mostrarError(
                    "Error al cargar los personajes: " + ex.getMessage()
            );
        }
    }

    private String asignarID() {

        String id = vista.obtenerIdCapturado();

        if (!ValidadorPersonaje.esIdValido(id)) {

            throw new IllegalArgumentException(
                    "Formato de ID inválido. Utiliza PER-000."
            );
        }

        return id;
    }

    private String obtenerRutaImagen(String clase) {

        if (rutaAvatarActual != null && !rutaAvatarActual.isBlank()) {
            return rutaAvatarActual;
        }

        ClaseCombatiente claseCombatiente = ClaseCombatiente.valueOf(
                clase.toUpperCase()
        );

        return claseCombatiente.getRutaImagenAvatarDefault();
    }

    private PersonajeBase crearInstanciaSegunClase(
            String clase,
            String id,
            String nombre,
            int vida,
            int fuerza,
            int poder,
            int defensa,
            String arma,
            String rutaImagen,
            String habilidadExtra1,
            String habilidadExtra2,
            String habilidadExtra3,
            String habilidadExtra4) {

        Map<String, Object> atributos = new HashMap<>();

        switch (clase) {

            case "Arquero":
                atributos.put("rango", Integer.parseInt(habilidadExtra1));
                atributos.put("municion", habilidadExtra2);
                break;

            case "Barbaro":
                atributos.put("estamina", Integer.parseInt(habilidadExtra1));
                atributos.put("resistencia", Integer.parseInt(habilidadExtra2));
                atributos.put("armaAdicional", habilidadExtra3);
                break;

            case "Bardo":
                atributos.put("inspiracion", Integer.parseInt(habilidadExtra1));
                break;

            case "Caballero":
                atributos.put("armadura", Integer.parseInt(habilidadExtra1));
                atributos.put("resistencia", Integer.parseInt(habilidadExtra2));
                atributos.put("escudo", vista.obtenerHabilidadBooleana());
                atributos.put("criaturaApoyo", habilidadExtra3);
                break;

            case "Golem":
                atributos.put("resistencia", Integer.parseInt(habilidadExtra1));
                atributos.put("elemento", habilidadExtra2);
                break;

            case "Ninfa":
                atributos.put("elemento", habilidadExtra1);
                atributos.put("nivelSeduccion", Integer.parseInt(habilidadExtra2));
                atributos.put("experiencia", Integer.parseInt(habilidadExtra3));
                break;

            case "Orco":
                atributos.put("colmillos", Integer.parseInt(habilidadExtra1));
                atributos.put("tamano", habilidadExtra2);
                atributos.put("color", habilidadExtra3);
                atributos.put("aditamento", habilidadExtra4);
                break;

            case "Polinene":
                atributos.put(
                        "cantidadPolimonedas",
                        Integer.parseInt(habilidadExtra1)
                );
                atributos.put("inteligencia", Integer.parseInt(habilidadExtra2));
                atributos.put("tamear", vista.obtenerHabilidadBooleana());
                break;

            case "Saiyan":
                atributos.put("cola", vista.obtenerHabilidadBooleana());
                atributos.put("celulasZ", Integer.parseInt(habilidadExtra1));
                atributos.put("zenkai", Integer.parseInt(habilidadExtra2));
                atributos.put("ki", Integer.parseInt(habilidadExtra3));
                break;

            case "Stand":
                atributos.put("rango", Integer.parseInt(habilidadExtra1));
                atributos.put("tipo", habilidadExtra2);
                atributos.put("frase", habilidadExtra3);
                atributos.put("usuario", habilidadExtra4);
                break;

            default:
                throw new IllegalArgumentException(
                        "Tipo de personaje desconocido: " + clase
                );
        }

        return fabricaPersonajes.crear(
                clase,
                id,
                nombre,
                vida,
                fuerza,
                poder,
                defensa,
                arma,
                rutaImagen,
                atributos
        );
    }

    private String subirAvatar(String idPersonaje) {

        if (rutaAvatarActual == null || rutaAvatarActual.isBlank()) {
            return "";
        }

        File archivo = new File(rutaAvatarActual);

        String extension = rutaAvatarActual.substring(
                rutaAvatarActual.lastIndexOf(".")
        );

        String nuevoNombre = idPersonaje + extension;

        return imageKit.subirImagen(
                archivo.toPath(),
                nuevoNombre
        );
    }
    
    
}
