package com.upiicsa.controlador;

import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.excepciones.ArenaException;
import com.upiicsa.modelo.*;
import com.upiicsa.vista.PanelCargaDeCombatientes;
import com.upiicsa.componentes.DialogoCarga;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class PanelCargaDeCombatientesControlador implements ActionListener {

    private final GestorArenaModelo modelo;
    private final PanelCargaDeCombatientes vista;
    private final DialogoCarga dialogoCarga;

    private boolean actualizandoCombos = false;
    private boolean turnoCombatiente1 = true;
    private boolean combateEnCurso = false;

    private int nTurno = 1;

    private HistorialBatalla batallaActual;
    private String resumenCombate = "";

    private static final Color COLOR_FECHA = new Color(0x818E92);
    private static final Color COLOR_MENSAJE = new Color(0xB6C3C7);

    private static final Color COLOR_ATAQUE = new Color(0xA82329);
    private static final Color COLOR_HABILIDAD = new Color(0x16BDDB);
    private static final Color COLOR_INTERCAMBIO = new Color(0xFEB85E);

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");

    public PanelCargaDeCombatientesControlador(
            GestorArenaModelo modelo,
            PanelCargaDeCombatientes vista,
            DialogoCarga dialogoCarga) {
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this);
        this.dialogoCarga = dialogoCarga;
    }

    public void initCargaDeCombatientes() {
        try {
            dialogoCarga.cambiarMensaje(
                    "Cargando combatientes para el combate..."
            );

            List<PersonajeBase> personajesActuales = dialogoCarga.ejecutar(
                    () -> modelo.obtenerTodos()
            );

            ArenaException.validarNumeroPersonajes(
                    personajesActuales.size()
            );

            vista.initLlenarCombosCombatientes(personajesActuales);

            prepararCombate();

        } catch (Exception ex) {
            vista.mostrarError(
                    "Error al inicializar el combate: " + ex.getMessage()
            );
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object fuente = e.getSource();
        String mensajeExito = "";
        try {
            if (fuente == vista.getBtnAtacarCombatiente1()) {
                ejecutarAccionCombate(true, true);
            } else if (fuente == vista.getBtnAtacarCombatiente2()) {
                ejecutarAccionCombate(true, false);
            } else if (fuente == vista.getBtnHabilidadEspecialCombatiente1()) {
                ejecutarAccionCombate(false, true);
            } else if (fuente == vista.getBtnHabilidadEspecialCombatiente2()) {
                ejecutarAccionCombate(false, false);
            } else if (fuente == vista.getBtnReiniciarCombate()) {
                prepararCombate();
                vista.habilitarRegistroBatalla(false);
            } else if (fuente == vista.getBtnGuardarEnBD()) {
                dialogoCarga.cambiarMensaje(
                        "Guardando resultado de batalla..."
                );
                dialogoCarga.ejecutar(() -> {
                    modelo.agregarCombate(batallaActual);
                    return null;
                });
                mensajeExito = "La batalla se guardo correctamente";
                vista.habilitarRegistroBatalla(false);
                vista.mostrarMensaje(mensajeExito);
            } else if (fuente == vista.getBtnIntercambiarArmaCombatiente1()
                    || fuente == vista.getBtnIntercambiarArmaCombatiente2()) {

                intercambiarArmas();
            } else if (fuente == vista.getComboSeleccionarCombatiente1()
                    || fuente == vista.getComboSeleccionarCombatiente2()) {

                if (actualizandoCombos) {
                    return;
                }

                actualizandoCombos = true;

                try {
                    PersonajeBase seleccionado
                            = vista.obtenerCombatienteSeleccionado(fuente);

                    dialogoCarga.cambiarMensaje(
                            "Actualizando combatientes disponibles..."
                    );

                    List<PersonajeBase> personajes = dialogoCarga.ejecutar(
                            () -> modelo.obtenerTodos()
                    );

                    vista.actualizarComboOpuesto(
                            fuente,
                            personajes,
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
        } catch (IOException ex) {
            vista.mostrarError(ex.getMessage());
        } catch (SQLException ex) {
            vista.mostrarError(ex.getMessage());
        } catch (Exception ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    private void prepararCombate() throws IOException {
        PersonajeBase[] seleccionados
                = vista.obtenerCombatientesSeleccionados();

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
        nTurno = 1;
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
                nTurno,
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

        String accion = ataqueNormal
                ? "ATAQUE NORMAL"
                : "HABILIDAD ESPECIAL";

        Color colorAccion = ataqueNormal
                ? COLOR_ATAQUE
                : COLOR_HABILIDAD;

        registrarEntradaBitacora(
                nTurno,
                accion,
                resultado,
                colorAccion
        );

        nTurno++;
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
            int turnosTotales = nTurno - 1;

            if (muerto1) {
                mensaje = "¡" + combatiente2.getNombre()
                        + " ha ganado el combate!";
                batallaActual = new HistorialBatalla(combatiente2.getId(), 
                        combatiente2.getNombre(), combatiente1.getNombre(), turnosTotales);
                resumenCombate = generarResumenCombate(
                        combatiente1,
                        combatiente2,
                        combatiente2,
                        turnosTotales);
            } else {
                mensaje = "¡" + combatiente1.getNombre()
                        + " ha ganado el combate!";
                batallaActual = new HistorialBatalla(combatiente1.getId(), 
                        combatiente1.getNombre(), combatiente2.getNombre(), turnosTotales);
                resumenCombate = generarResumenCombate(
                        combatiente1,
                        combatiente2,
                        combatiente1,
                        turnosTotales);
            }

            batallaActual.setResumenCombate(resumenCombate);

            registrarEntradaBitacora(
                    "FIN DEL COMBATE",
                    mensaje,
                    Color.WHITE
            );
            vista.habilitarRegistroBatalla(true);

            vista.mostrarResultadoCombate(mensaje);

            return true;
        }

        return false;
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

    private void intercambiarArmas() throws SQLException, Exception {

        if (!combateEnCurso) {
            return;
        }

        PersonajeBase combatiente1 = modelo.getCombatiente1();
        PersonajeBase combatiente2 = modelo.getCombatiente2();

        if (combatiente1 == null || combatiente2 == null) {
            return;
        }

        dialogoCarga.cambiarMensaje(
                "Intercambiando armas..."
        );

        // Intercambiar armas en el modelo y en la BD
        dialogoCarga.ejecutar(() -> {
            modelo.intercambiarArmas();
            return null;
        });

        // Actualizar labels
        vista.actualizarArmasCombate(
                combatiente1,
                combatiente2
        );

        String mensaje = combatiente1.getNombre()
                + " y "
                + combatiente2.getNombre()
                + " intercambian sus armas.";

        registrarEntradaBitacora(
                nTurno,
                "INTERCAMBIO DE ARMAS",
                mensaje,
                COLOR_INTERCAMBIO
        );

        // Consumir turno
        nTurno++;

        // Ceder turno
        turnoCombatiente1 = !turnoCombatiente1;

        actualizarAccionesCombatienteTurno();

    }

    private void registrarEntradaBitacora(
            int turno,
            String accion,
            String mensaje,
            Color colorAccion) {

        String fecha = LocalDateTime.now().format(FORMATO_FECHA);

        // Fecha y separador
        vista.actualizarBitacora(
                "[Turno " + turno + " | " + fecha + "] >> ",
                COLOR_FECHA
        );

        // Nombre de la acción
        vista.actualizarBitacora(
                accion,
                colorAccion
        );

        // Descripción del acontecimiento
        vista.actualizarBitacora(
                " : " + mensaje + "\n",
                COLOR_MENSAJE
        );
    }

    private void registrarEntradaBitacora(
            String accion,
            String mensaje,
            Color colorAccion) {

        String fecha = LocalDateTime.now().format(FORMATO_FECHA);

        vista.actualizarBitacora(
                "[" + fecha + "] >> ",
                COLOR_FECHA
        );

        vista.actualizarBitacora(
                accion,
                colorAccion
        );

        vista.actualizarBitacora(
                " : " + mensaje + "\n",
                COLOR_MENSAJE
        );
    }

}
