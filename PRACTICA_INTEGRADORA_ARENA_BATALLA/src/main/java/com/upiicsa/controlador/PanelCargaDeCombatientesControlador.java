package com.upiicsa.controlador;

import com.upiicsa.modelo.clases.HistorialBatalla;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.excepciones.ArenaException;
import com.upiicsa.modelo.*;
import com.upiicsa.vista.PanelCargaDeCombatientes;
import com.upiicsa.componentes.DialogoCarga;
import com.upiicsa.excepciones.PersistenciaException;
import com.upiicsa.modelo.enumeraciones.TipoEntradaBitacora;
import com.upiicsa.utilidades.ImagenUtilidades;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
    private final ImagenUtilidades imagenUtilidades = new ImagenUtilidades();
    private final Map<String, BufferedImage> cacheAvatares = new HashMap<>();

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
            cacheAvatares.clear();

            List<PersonajeBase> personajesActuales = modelo.obtenerTodos();
           

            ArenaException.validarNumeroPersonajes(
                    personajesActuales.size()
            );

            actualizandoCombos = true;
            try {
                vista.initLlenarCombosCombatientes(personajesActuales);
            } finally {
                actualizandoCombos = false;
            }

            prepararCombate();

        } catch (ArenaException ex) {
            throw ex;
        } catch (PersistenciaException ex) {
            vista.mostrarError("Error con la base de datos : " + ex.getMessage());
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

                    List<PersonajeBase> personajes = modelo.obtenerTodos();
                   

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
        } catch (PersistenciaException ex) {
            vista.mostrarError("Error con la base de datos: " + ex.getMessage());
        } catch (Exception ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    private void prepararCombate() throws IOException, Exception {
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

        BufferedImage[] avatares = cargarAvatares(combatiente1, combatiente2);
        vista.actualizarDatosCombate(combatiente1, combatiente2, avatares[0], avatares[1]);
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

        TipoEntradaBitacora tipo = ataqueNormal
                ? TipoEntradaBitacora.ATAQUE
                : TipoEntradaBitacora.HABILIDAD;

        registrarEntradaBitacora(nTurno, tipo, resultado);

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

            registrarEntradaBitacora(TipoEntradaBitacora.FIN, mensaje);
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

        registrarEntradaBitacora(nTurno, TipoEntradaBitacora.INTERCAMBIO, mensaje);

        // Consumir turno
        nTurno++;

        // Ceder turno
        turnoCombatiente1 = !turnoCombatiente1;

        actualizarAccionesCombatienteTurno();

    }

    private void registrarEntradaBitacora(
            int turno,
            TipoEntradaBitacora tipo,
            String mensaje) {

        String fecha = LocalDateTime.now().format(FORMATO_FECHA);

        vista.agregarEntradaBitacora(
                "[Turno " + turno + " | " + fecha + "] >> ",
                tipo,
                mensaje
        );
    }

    private void registrarEntradaBitacora(
            TipoEntradaBitacora tipo,
            String mensaje) {

        String fecha = LocalDateTime.now().format(FORMATO_FECHA);

        vista.agregarEntradaBitacora(
                "[" + fecha + "] >> ",
                tipo,
                mensaje
        );
    }

    private BufferedImage obtenerAvatar(String ruta) {
        if (!cacheAvatares.containsKey(ruta)) {
            cacheAvatares.put(ruta, imagenUtilidades.descargarImagen(ruta));
        }
        return cacheAvatares.get(ruta);
    }

    private BufferedImage[] cargarAvatares(PersonajeBase c1, PersonajeBase c2) throws Exception {
        String ruta1 = c1.getRutaImagen();
        String ruta2 = c2.getRutaImagen();

        if (cacheAvatares.containsKey(ruta1) && cacheAvatares.containsKey(ruta2)) {
            return new BufferedImage[]{cacheAvatares.get(ruta1), cacheAvatares.get(ruta2)};
        }

        dialogoCarga.cambiarMensaje("Cargando avatares de los combatientes...");
        return dialogoCarga.ejecutar(() -> new BufferedImage[]{
            obtenerAvatar(ruta1),
            obtenerAvatar(ruta2)
        });
    }

}
