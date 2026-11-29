package com.upiicsa.controlador;

import com.upiicsa.excepciones.ArenaException;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import com.upiicsa.modelo.*;
import com.upiicsa.validacion.ValidadorPersonaje;
import com.upiicsa.vista.ArenaBatallaVista;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.util.List;
import java.io.File;
import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;
import servicios.ImageKitServicio;
import utilidades.FabricaPersonajes;

public class ArenaControlador implements ActionListener, ChangeListener{

    private final GestorArenaModelo modelo;
    private final ArenaBatallaVista vista;
    private final PanelHistorialBatallasControlador historialControlador;
    private final ImageKitServicio imageKit = new ImageKitServicio();
    private String rutaAvatarActual = "";
    private boolean actualizandoCombos = false;
    private boolean turnoCombatiente1 = true;
    private boolean combateEnCurso = false;
    private int nTurno = 0;
    private HistorialBatalla batallaActual;
    private String resumenCombate = "";
    private final FabricaPersonajes fabricaPersonajes = new FabricaPersonajes();

    public ArenaControlador(GestorArenaModelo modelo, ArenaBatallaVista vista) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this, this);
        cargarPersonajes();
        historialControlador = new PanelHistorialBatallasControlador(
                modelo,
                vista.getPanelHistorialBatallas()
        );
    }

    @Override
    public void stateChanged(ChangeEvent e) {
        Object fuente = e.getSource();
        if (fuente == vista.getTabbedPaneArena()) {
            try {
                if (vista.esPestanaCombateSeleccionada()) {
                    List<PersonajeBase> personajesActuales = modelo.obtenerTodos();
                    ArenaException.validarNumeroPersonajes(personajesActuales.size());
                    vista.initLlenarCombosCombatientes(personajesActuales);
                    prepararCombate();
                }
            } catch (ArenaException ex) {
                    vista.mostrarAdvertencia(ex.getMessage());
                    vista.mostrarPestanaRegistro();
            } catch (IOException ex) {
                vista.mostrarAdvertencia(ex.getMessage());
                vista.mostrarPestanaRegistro();
            }
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        String id;
        String mensajeExito = "";
        try {
            if (fuente == vista.getBtnSubirAvatar()) {
                String ruta = vista.abrirSelectorImagen();
                if (ruta != null && ValidadorPersonaje.esImagenValida(ruta)) {
                    this.rutaAvatarActual = ruta;
                } else if (ruta == null) {
                    this.rutaAvatarActual = "";
                }
            } else if (fuente == vista.getBtnGuardar() || fuente == vista.getBtnActualizar()) {
                String clase = vista.obtenerClaseSeleccionada();
                id = asignarID();
                String nombre = vista.obtenerNombreCapturado();
                int vida = vista.obtenerVidaCapturada();
                // TODO: Extraer fuerza, poder, defensa, arma y atributos específicos de la subclase 
                int fuerza = vista.obtenerFuerzaCapturada();
                int poder = vista.obtenerPoderCapturado();
                int defensa = vista.obtenerDefensaCapturada();
                String arma = vista.obtenerArmaCapturada();
                String ruta = this.rutaAvatarActual;
                
                String[] habilidades = vista.obtenerHabilidadesExtra();

                String habilidadExtra1 = habilidades[0];
                String habilidadExtra2 = habilidades[1];
                String habilidadExtra3 = habilidades[2];
                String habilidadExtra4 = habilidades[3];

                if (null == ruta || ruta.isBlank()) {
                    ClaseCombatiente claseCombatiente = ClaseCombatiente.valueOf(
                            clase.toUpperCase()
                    );
                    ruta = claseCombatiente.getRutaImagenAvatarDefault();
                }

                if (fuente == vista.getBtnGuardar()) {
                    if (!ValidadorPersonaje.esNombreValido(nombre)) {
                        throw new IllegalArgumentException("Nombre inválido.");
                    }
                    ValidadorPersonaje.validarEstadisticas(clase, vida,
                            fuerza, poder, defensa, arma,
                            habilidadExtra1, habilidadExtra2,
                            habilidadExtra3, habilidadExtra4);

                    String urlImagen = subirAvatar(id);

                    PersonajeBase nuevo = crearInstanciaSegunClase(clase, id, nombre, vida,
                            fuerza, poder, defensa, arma, ruta,
                            habilidadExtra1, habilidadExtra2,
                            habilidadExtra3, habilidadExtra4);

                    nuevo.setRutaImagen(urlImagen);

                    modelo.agregar(nuevo);
                    mensajeExito = "Combatiente registrado exitosamente.";
                } else {
                    PersonajeBase actual = modelo.buscarPorId(id);

                    mensajeExito = "Combatiente actualizado exitosamente.";
                }
                vista.mostrarMensaje(mensajeExito);
                vista.refrescarTabla(modelo.obtenerTodos());
                vista.limpiarRegistro();
                rutaAvatarActual = "";
            } else if (fuente == vista.getBtnEliminar()) {
                id = asignarID();
                mensajeExito = "Combatiente eliminado exitosamente.";

                boolean eliminado = modelo.eliminar(id);
                if (eliminado) {
                    vista.mostrarMensaje(mensajeExito);
                    vista.refrescarTabla(modelo.obtenerTodos());
                    vista.limpiarRegistro();

                } else {
                    vista.mostrarError(
                            "Error: El ID " + id + " no se encuentra dentro de la lista."
                    );
                }
            } else if (fuente == vista.getBtnAtacarCombatiente1()) {
                ejecutarAccionCombate(true, true);
            } else if (fuente == vista.getBtnAtacarCombatiente2()) {
                ejecutarAccionCombate(true, false);
            } else if (fuente == vista.getBtnHabilidadCombatiente1()) {
                ejecutarAccionCombate(false, true);
            } else if (fuente == vista.getBtnHabilidadCombatiente2()) {
                ejecutarAccionCombate(false, false);
            } else if (fuente == vista.getBtnReiniciarCombate()) {
                prepararCombate();
                vista.habilitarRegistroBatalla(false);
            } else if (fuente == vista.getBtnRegistrarBatallaBD()) {
                modelo.agregarCombate(batallaActual);
                mensajeExito = "La batalla se guardo correctamente";
                vista.habilitarRegistroBatalla(false);
                vista.mostrarMensaje(mensajeExito);
            } else if (fuente == vista.getComboCombatiente1()
                    || fuente == vista.getComboCombatiente2()) {
                    
                if (actualizandoCombos) {
                        return;
                    }

                    actualizandoCombos = true;

                    try {
                        PersonajeBase seleccionado =
                                vista.obtenerCombatienteSeleccionado(fuente);

                        vista.actualizarComboOpuesto(
                                fuente,
                                modelo.obtenerTodos(),
                                seleccionado
                        );

                        prepararCombate();

                    } finally {
                        actualizandoCombos = false;
                    }
            }
            // TODO: Implementar eventos para Actualizar, Eliminar, Atacar y Ejecutar Habilidad Especial 
        } catch (NumberFormatException ex) {
            vista.mostrarError(
                    "Error numérico: Verifica que los campos no estén vacíos."
            );
        } catch (IllegalArgumentException ex) {
                vista.mostrarAdvertencia(ex.getMessage());
        } catch (SQLException ex) {
                vista.mostrarAdvertencia(ex.getMessage());
        } catch (IOException ex) {
            vista.mostrarAdvertencia(ex.getMessage());
            vista.mostrarPestanaRegistro();
        }
    }

    private String asignarID() {
        String id = vista.obtenerIdCapturado();
        if (!ValidadorPersonaje.esIdValido(id)) {
            throw new IllegalArgumentException("Formato de ID (PER-000).");
        } else {
            return id;
        }
    }


    private PersonajeBase crearInstanciaSegunClase(String clase,String id,
        String nombre,int vida,int fuerza,int poder,int defensa,
        String arma,String rutaImagen,String habilidadExtra1,
        String habilidadExtra2,String habilidadExtra3,String habilidadExtra4) {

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
                atributos.put("escudo",
                        vista.obtenerHabilidadBooleana());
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
                atributos.put("cantidadPolimonedas",
                        Integer.parseInt(habilidadExtra1));
                atributos.put("inteligencia", Integer.parseInt(habilidadExtra2));
                atributos.put("tamear",
                        vista.obtenerHabilidadBooleana());
                break;

            case "Saiyan":
                atributos.put("cola",
                        vista.obtenerHabilidadBooleana());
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
                        "Tipo de personaje desconocido: " + clase);
        }

        return fabricaPersonajes.crear(clase,id,nombre,
                vida,fuerza,poder,defensa,
                arma,rutaImagen,atributos
        );
    }


    private void prepararCombate() throws IOException {
        PersonajeBase[] seleccionados =
                vista.obtenerCombatientesSeleccionados();

        PersonajeBase original1 = seleccionados[0];
        PersonajeBase original2 = seleccionados[1];

        if (original1 == null || original2 == null) {
            combateEnCurso = false;
            batallaActual = null;

            vista.habilitarRegistroBatalla(false);

            actualizarAccionesCombatienteTurno();

            return;
        }

        modelo.iniciarCombate(original1, original2);

        turnoCombatiente1 = true;
        combateEnCurso = true;
        nTurno = 0;
        resumenCombate = "";
        batallaActual = null;
        vista.habilitarRegistroBatalla(false);

        PersonajeBase combatiente1 = modelo.getCombatiente1();
        PersonajeBase combatiente2 = modelo.getCombatiente2();

        vista.actualizarDatosCombate(combatiente1, combatiente2);
        vista.actualizarEstadisticasCombate(combatiente1, combatiente2);

        actualizarAccionesCombatienteTurno();
    }

    private void actualizarAccionesCombatienteTurno() {

        vista.actualizarBotonesCombate(
                combateEnCurso,
                turnoCombatiente1
        );

        vista.actualizarIndicadoresTurno(
                combateEnCurso,
                turnoCombatiente1
        );
    }
    private void ejecutarAccionCombate(
            boolean ataqueNormal, boolean esCombatiente1) {

        if (!combateEnCurso) {
            return;
        }

        if (esCombatiente1 != turnoCombatiente1) {
            return;
        }

        PersonajeBase combatiente1 = modelo.getCombatiente1();
        PersonajeBase combatiente2 = modelo.getCombatiente2();

        if (combatiente1 == null || combatiente2 == null) {
            return;
        }

        String resultado;

        nTurno++;

        if (esCombatiente1) {
            if (ataqueNormal) {
                resultado = combatiente1.ejecutarAtaque(combatiente2);
            } else {
                resultado = combatiente1.ejecutarHabilidadEspecial(combatiente2);
            }
        } else {
            if (ataqueNormal) {
                resultado = combatiente2.ejecutarAtaque(combatiente1);
            } else {
                resultado = combatiente2.ejecutarHabilidadEspecial(combatiente1);
            }
        }

        String mensaje = "[Turno " + nTurno + "] : " + resultado + "\n";

        vista.actualizarBitacora(mensaje);

        vista.actualizarEstadisticasCombate(combatiente1, combatiente2);

        if (verificarEstadoCombate()) {
            return;
        }

        turnoCombatiente1 = !turnoCombatiente1;

        actualizarAccionesCombatienteTurno();
    }

    private boolean verificarEstadoCombate() {
        PersonajeBase combatiente1 = modelo.getCombatiente1();
        PersonajeBase combatiente2 = modelo.getCombatiente2();

        if (combatiente1 == null || combatiente2 == null) {
            combateEnCurso = false;
            return true;
        }

        boolean muerto1 = combatiente1.getVida() <= 0;
        boolean muerto2 = combatiente2.getVida() <= 0;

        if (muerto1 || muerto2) {

            combateEnCurso = false;

            actualizarAccionesCombatienteTurno();

            String mensaje;

            if (muerto1) {
                mensaje = "¡" + combatiente2.getNombre()
                        + " ha ganado el combate!";
                batallaActual = new HistorialBatalla(combatiente2.getId(), combatiente2.getNombre(), combatiente1.getNombre(), nTurno);
                resumenCombate = generarResumenCombate(
                        combatiente1, 
                        combatiente2, 
                        combatiente2, 
                        nTurno);
            } else {
                mensaje = "¡" + combatiente1.getNombre()
                        + " ha ganado el combate!";
                batallaActual = new HistorialBatalla(combatiente1.getId(), combatiente1.getNombre(), combatiente2.getNombre(), nTurno);
                resumenCombate = generarResumenCombate(
                        combatiente1, 
                        combatiente2, 
                        combatiente1, 
                        nTurno);
            }

            String mensajeFinal = "[Turno " + nTurno + "] : " + mensaje;

            batallaActual.setResumenCombate(resumenCombate);
            vista.actualizarBitacora(mensajeFinal);
            vista.habilitarRegistroBatalla(true);

            vista.mostrarResultadoCombate(mensaje);

            return true;
        }

        return false;
    }

    private void cargarPersonajes() {
        try {
            modelo.cargarRoster();
            List<PersonajeBase> personajes = modelo.obtenerTodos();

            vista.refrescarTabla(personajes);

        } catch (SQLException e) {
            vista.mostrarError(
                "Error al cargar los personajes: " + e.getMessage()
            );
        } catch (Exception e) {
            vista.mostrarError(
                "Error al cargar los personajes: " + e.getMessage()
            );
        }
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

    private String generarResumenCombate(
            PersonajeBase combatiente1,
            PersonajeBase combatiente2,
            PersonajeBase ganador,
            int turnosTotales) {

        if (ganador == null) {
            return "Combate entre " + combatiente1.getNombre()
                    + " y " + combatiente2.getNombre()
                    + ". Resultado: empate. Duracion: "
                    + turnosTotales + " turnos.";
        }

        PersonajeBase perdedor = (ganador == combatiente1)
                ? combatiente2
                : combatiente1;

        return "Combate entre " + combatiente1.getNombre()
                + " y " + combatiente2.getNombre()
                + ". Ganador: " + ganador.getNombre()
                + ". Perdedor: " + perdedor.getNombre()
                + ". Duracion: " + turnosTotales + " turnos.";
    }
    
}
