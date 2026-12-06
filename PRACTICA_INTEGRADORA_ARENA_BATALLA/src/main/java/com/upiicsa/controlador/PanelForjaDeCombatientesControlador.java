package com.upiicsa.controlador;

import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import com.upiicsa.excepciones.PersonajeException;
import com.upiicsa.modelo.*;
import com.upiicsa.validacion.ValidadorPersonaje;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import com.upiicsa.servicios.ImageKitServicio;
import com.upiicsa.utilidades.FabricaPersonajes;
import com.upiicsa.componentes.DialogoCarga;
import com.upiicsa.excepciones.PersistenciaException;
import com.upiicsa.utilidades.ImagenUtilidades;
import com.upiicsa.vista.PanelForjaDePersonajes;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferedImage;

public class PanelForjaDeCombatientesControlador implements ActionListener, MouseListener {

    private final GestorArenaModelo modelo;
    private final PanelForjaDePersonajes vista;
    private final DialogoCarga dialogoCarga;

    private final ImageKitServicio imageKit = new ImageKitServicio();
    private final FabricaPersonajes fabricaPersonajes = new FabricaPersonajes();
    private final ImagenUtilidades imagenUtilidades = new ImagenUtilidades();

    private String rutaAvatarActual = "";

    public PanelForjaDeCombatientesControlador(
            GestorArenaModelo modelo,
            PanelForjaDePersonajes vista,
            DialogoCarga dialogoCarga) {
        this.modelo = modelo;
        this.vista = vista;
        this.dialogoCarga = dialogoCarga;
        this.vista.setControlador(this, this);

    }

    public void initForjaCombatientes() {
        cargarPersonajes();
        filtrarPorClase();
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        Object fuente = e.getSource();

        try {

            if (fuente == vista.getBtnSubirAvatar()) {

                String ruta = vista.abrirSelectorImagen();

                if (ruta != null) {

                    if (ValidadorPersonaje.esImagenValida(ruta)) {
                        rutaAvatarActual = ruta;
                    } else {
                        vista.mostrarAdvertencia("La imagen seleccionada no es valida.");
                    }
                }

            } else if (fuente == vista.getBtnGuardar()) {

                gestionarCombatiente(false);

            } else if (fuente == vista.getBtnActualizar()) {

                gestionarCombatiente(true);

            } else if (fuente == vista.getBtnEliminar()) {

                eliminarCombatiente();

            } else if (fuente == vista.getBtnLimpiar()) {

                limpiarFormulario();

            } else if (fuente == vista.getBtnBuscar()) {
                buscarPersonaje();
            } else if (fuente == vista.getComboClaseSeleccionada()) {
                rutaAvatarActual = "";
                vista.actualizarElementosClase();
            } else if (fuente == vista.getComboFiltroClase()) {

                filtrarPorClase();

            }

        } catch (NumberFormatException ex) {

            vista.mostrarError(
                    "Error numérico: Verifica que los campos no estén vacíos."
            );

        } catch (PersonajeException ex) {
            vista.mostrarAdvertencia(ex.getMessage());
        } catch (IllegalArgumentException ex) {

            vista.mostrarAdvertencia(ex.getMessage());

        } catch (PersistenciaException ex) {
            vista.mostrarError("Error con la base de datos: " + ex.getMessage());
        } catch (Exception ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    @Override
    public void mouseClicked(MouseEvent e) {
        String id = vista.obtenerIdEnPunto(e.getPoint());
        if (id == null || e.getClickCount() < 2) {
            return;
        }

        PersonajeBase personaje = modelo.buscarPorId(id);
        if (personaje != null) {
            vista.mostrarAtributosClase(personaje);
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {

    }

    @Override
    public void mouseReleased(MouseEvent e) {

    }

    @Override
    public void mouseEntered(MouseEvent e) {

    }

    @Override
    public void mouseExited(MouseEvent e) {

    }

    private void gestionarCombatiente(boolean actualizar) throws Exception {

        String clase = vista.obtenerClaseSeleccionada();
        String id = asignarID();

        if (!actualizar && modelo.buscarPorId(id) != null) {
            throw new PersonajeException("Ya existe un combatiente con ID " + id);
        }

        String nombre = vista.obtenerNombreCapturado();
        int vida = vista.obtenerVidaCapturada();
        int fuerza = vista.obtenerFuerzaCapturada();
        int poder = vista.obtenerPoderCapturado();
        int defensa = vista.obtenerDefensaCapturada();
        String arma = vista.obtenerArmaCapturada();

        boolean habilidadBooleana = vista.obtenerHabilidadBooleana();

        validarDatosGenerales(
                nombre, vida, fuerza, poder, defensa, arma
        );

        List<String> habilidades = validarHabilidadesEspeciales(clase);

        boolean subeAvatar = rutaAvatarActual != null
                && !rutaAvatarActual.isBlank()
                && !rutaAvatarActual.startsWith("http");

        String accion = actualizar ? "Actualizando combatiente..." : "Guardando combatiente...";

        dialogoCarga.cambiarMensaje(subeAvatar ? "Subiendo avatar. " + accion : accion);
        Boolean resultado = dialogoCarga.ejecutar(() -> {

            if (actualizar && modelo.buscarPorId(id) == null) {
                return null;
            }

            String ruta = obtenerRutaImagen(clase, id, actualizar);

            // Subir avatar si se seleccionó una imagen local.
            String urlImagen = subirAvatar(id);

            if (urlImagen != null && !urlImagen.isBlank()) {

                ruta = urlImagen;

            } else if (rutaAvatarActual != null
                    && !rutaAvatarActual.isBlank()
                    && !rutaAvatarActual.startsWith("http://")
                    && !rutaAvatarActual.startsWith("https://")) {

                throw new IllegalArgumentException(
                        "No fue posible subir la imagen a ImageKit."
                );
            }

            // Construir el personaje.
            PersonajeBase personaje = crearInstanciaSegunClase(
                    clase,
                    id,
                    nombre,
                    vida,
                    fuerza,
                    poder,
                    defensa,
                    arma,
                    ruta,
                    habilidades,
                    habilidadBooleana
            );

            // Guardar o actualizar.
            if (actualizar) {
                return modelo.actualizar(personaje);
            } else {
                modelo.agregar(personaje);
                return true;
            }
        });

        if (resultado == null) {

            vista.mostrarError(
                    "Error: El ID " + id
                    + " no se encuentra dentro de la lista."
            );

            return;
        }

        if (resultado) {

            vista.mostrarMensaje(
                    actualizar
                            ? "Combatiente actualizado exitosamente."
                            : "Combatiente guardado exitosamente."
            );

            filtrarPorClase();
            limpiarFormulario();

        } else {

            vista.mostrarError(
                    actualizar
                            ? "No fue posible actualizar el combatiente."
                            : "No fue posible guardar el combatiente."
            );
        }
    }

    private void eliminarCombatiente() throws Exception {
        String id = asignarID();
        PersonajeBase personaje = modelo.buscarPorId(id);

        if (personaje == null) {
            vista.mostrarError("Error: El ID " + id + " no se encuentra dentro de la lista.");
            return;
        }
        if (!vista.confirmar("¿Seguro que quieres eliminar a " + personaje.getNombre() + " (" + id + ")?\nEsta acción no se puede deshacer.")) {
            return;
        }

        dialogoCarga.cambiarMensaje("Eliminando combatiente...");

        boolean eliminado = dialogoCarga.ejecutar(
                () -> modelo.eliminar(id)
        );

        if (eliminado) {

            vista.mostrarMensaje(
                    "Combatiente eliminado exitosamente."
            );

            filtrarPorClase();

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
        vista.bloquearId(false);
    }

    private void cargarPersonajes() {
        try {
            dialogoCarga.cambiarMensaje("Cargando combatientes...");
            dialogoCarga.ejecutar(() -> {
                modelo.cargarRoster();
                return null;
            });
        } catch (PersistenciaException ex) {
            vista.mostrarError("Error con la base de datos: " + ex.getMessage());
        } catch (Exception ex) {

            vista.mostrarError(
                    "Error al cargar los personajes: " + ex.getMessage()
            );
        }
    }

    private void buscarPersonaje() throws Exception {
        String id = asignarID();

        dialogoCarga.cambiarMensaje("Buscando combatiente...");

        PersonajeBase personaje = dialogoCarga.ejecutar(
                () -> modelo.buscarPersonajeBD(id)
        );

        if (personaje == null) {
            vista.mostrarError(
                    "No se encontró ningún combatiente con el ID " + id
            );

            return;
        }

        dialogoCarga.cambiarMensaje("Cargando avatar del combatiente...");
        BufferedImage avatar = dialogoCarga.ejecutar(
                () -> imagenUtilidades.descargarImagen(personaje.getRutaImagen())
        );

        vista.actualizarPersonajeBuscado(personaje, avatar);
        rutaAvatarActual = personaje.getRutaImagen();
        vista.mostrarMensaje("Combatiente encontrado correctamente.");
        vista.bloquearId(true);
    }

    private String asignarID() {

        String id = vista.obtenerIdCapturado();

        if (!ValidadorPersonaje.esIdValido(id)) {

            throw new PersonajeException(
                    "Formato de ID invalido. Utiliza PER-000."
            );
        }

        return id;
    }

    private String obtenerRutaImagen(String clase, String id, boolean actualizar) {
        boolean eligioImagenLocal = rutaAvatarActual != null
                && !rutaAvatarActual.isBlank()
                && !rutaAvatarActual.startsWith("http");

        if (eligioImagenLocal) {
            return rutaAvatarActual;
        }

        if (actualizar) {
            PersonajeBase existente = modelo.buscarPorId(id);
            if (existente != null
                    && existente.getRutaImagen() != null
                    && existente.getRutaImagen().startsWith("http")) {
                return existente.getRutaImagen();
            }
        }

        ClaseCombatiente claseCombatiente = ClaseCombatiente.valueOf(clase.toUpperCase());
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
            List<String> habilidades,
            boolean habilidadBooleana) {

        String habilidadExtra1 = habilidades.get(0);
        String habilidadExtra2 = habilidades.get(1);
        String habilidadExtra3 = habilidades.get(2);
        String habilidadExtra4 = habilidades.get(3);

        Map<String, Object> atributos = new HashMap<>();

        switch (clase) {

            case "Arquero":
                atributos.put("rango", Integer.parseInt(habilidadExtra1));
                atributos.put("municion", habilidadExtra2);
                atributos.put("cantidadMunicion", Integer.parseInt(habilidadExtra3));
                break;

            case "Barbaro":
                atributos.put("estamina", Integer.parseInt(habilidadExtra1));
                atributos.put("resistencia", Integer.parseInt(habilidadExtra2));
                atributos.put("armaAdicional", habilidadExtra3);
                break;

            case "Bardo":
                atributos.put("inspiracion", Integer.parseInt(habilidadExtra1));
                atributos.put("velocidadAtaque", Integer.parseInt(habilidadExtra2));
                break;

            case "Caballero":
                atributos.put("armadura", Integer.parseInt(habilidadExtra1));
                atributos.put("resistencia", Integer.parseInt(habilidadExtra2));
                atributos.put("escudo", habilidadBooleana);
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
                atributos.put("cantidadPolimonedas", Integer.parseInt(habilidadExtra1));
                atributos.put("inteligencia", Integer.parseInt(habilidadExtra2));
                atributos.put("nivelAura", Integer.parseInt(habilidadExtra3));
                atributos.put("tamear", habilidadBooleana);
                break;

            case "Saiyan":
                atributos.put("cola", habilidadBooleana);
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

        if (rutaAvatarActual == null
                || rutaAvatarActual.isBlank()
                || rutaAvatarActual.startsWith("http://")
                || rutaAvatarActual.startsWith("https://")) {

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

    private void validarDatosGenerales(
            String nombre,
            int vida,
            int fuerza,
            int poder,
            int defensa,
            String arma) {

        if (!ValidadorPersonaje.esNombreValido(nombre)) {
            throw new PersonajeException("Nombre invalido.");
        }

        ValidadorPersonaje.validarEstadisticas(
                vida,
                fuerza,
                poder,
                defensa,
                arma
        );
    }

    private List<String> validarHabilidadesEspeciales(String clase) {
        List<String> habilidadesCapturadas = vista.obtenerHabilidadesExtra();

        ValidadorPersonaje.validarHabilidadesEspeciales(
                clase,
                habilidadesCapturadas
        );

        return habilidadesCapturadas;
    }

    private void filtrarPorClase() {
        String claseSeleccionada = vista.obtenerClaseFiltroSeleccionada();

        List<PersonajeBase> personajesFiltrados = new java.util.ArrayList<>();

        for (PersonajeBase personaje : modelo.obtenerTodos()) {

            if (claseSeleccionada == null
                    || claseSeleccionada.equalsIgnoreCase("Todas las clases")
                    || personaje.getTipoClase()
                            .equalsIgnoreCase(claseSeleccionada)) {

                personajesFiltrados.add(personaje);
            }
        }
        vista.actualizarTotalCombatientes(personajesFiltrados.size());
        vista.refrescarTabla(personajesFiltrados);
    }

}
