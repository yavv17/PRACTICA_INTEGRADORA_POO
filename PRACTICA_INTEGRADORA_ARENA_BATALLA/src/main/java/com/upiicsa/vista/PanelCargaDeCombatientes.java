package com.upiicsa.vista;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.componentes.renders.CombatienteComboRenderer;
import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import java.awt.Color;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Map;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JProgressBar;
import javax.swing.JTextPane;
import javax.swing.event.ChangeListener;
import javax.swing.text.BadLocationException;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.StyledDocument;
import org.jdesktop.swingx.JXButton;
import org.jdesktop.swingx.JXComboBox;
import org.jdesktop.swingx.JXLabel;

public class PanelCargaDeCombatientes extends javax.swing.JPanel {

    public static final String RUTA_IMAGEN_PERSONAJE_MUERTO = "src/main/resources/imagenes/Image_Avatar_Muerto.png";
    private static final Color COLOR_SELECCIONAR_ATAQUE
            = new Color(66, 214, 156);

    private static final Color COLOR_ESPERANDO_ATAQUE
            = new Color(254, 184, 94);

    private static final ImageIcon ICONO_SELECCIONAR_ATAQUE
            = new ImageIcon("src/main/resources/iconos/labels_20X20/Image_icono_shield.png");

    private static final ImageIcon ICONO_ESPERANDO_ATAQUE
            = new ImageIcon("src/main/resources/iconos/labels_20X20/Image_icono_reloj_arena.png");

    public PanelCargaDeCombatientes() {
        initComponents();
        configurarRenderersCombos();
    }

    public void mostrarAvatarEnLabel(JLabel destino, String rutaImagen) {
        ImageIcon icono = new ImageIcon(rutaImagen);
        Image escalada = icono.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        destino.setText("");
        destino.setIcon(new ImageIcon(escalada));
    }

    public static void cargarImagen(String url, JLabel etiqueta)
            throws IOException {

        BufferedImage imagen = ImageIO.read(URI.create(url).toURL());

        int ancho = etiqueta.getWidth();
        int alto = etiqueta.getHeight();

        Image imagenEscalada = imagen.getScaledInstance(
                ancho,
                alto,
                Image.SCALE_SMOOTH
        );

        etiqueta.setIcon(new ImageIcon(imagenEscalada));
    }

    public void setControlador(ActionListener actionListener) {
        // TODO: Registrar 'actionListener' en todos los botones (Guardar, Actualizar, Eliminar, Subir Avatar, Atacar, Especial);
        BtnAtacarCombatiente1.addActionListener(actionListener);
        BtnAtacarCombatiente2.addActionListener(actionListener);
        BtnHabilidadEspecialCombatiente1.addActionListener(actionListener);
        BtnHabilidadEspecialCombatiente2.addActionListener(actionListener);
        BtnIntercambiarArmaCombatiente1.addActionListener(actionListener);
        BtnIntercambiarArmaCombatiente2.addActionListener(actionListener);
        BtnReiniciarCombate.addActionListener(actionListener);
        BtnGuardarEnBD.addActionListener(actionListener);
        ComboSeleccionarCombatiente1.addActionListener(actionListener);
        ComboSeleccionarCombatiente2.addActionListener(actionListener);
    }

    public void llenarComboCombatiente(
            JComboBox<PersonajeBase> comboCombatientes,
            List<PersonajeBase> combatientes,
            PersonajeBase personajeExcluir) {

        PersonajeBase personajeAnterior
                = (PersonajeBase) comboCombatientes.getSelectedItem();

        comboCombatientes.removeAllItems();

        for (int i = 0; i < combatientes.size(); i++) {

            PersonajeBase personaje = combatientes.get(i);

            if (personaje != personajeExcluir) {
                comboCombatientes.addItem(personaje);
            }
        }

        if (personajeAnterior != null
                && personajeAnterior != personajeExcluir) {
            for (int i = 0; i < comboCombatientes.getItemCount(); i++) {
                if (comboCombatientes.getItemAt(i) == personajeAnterior) {
                    comboCombatientes.setSelectedIndex(i);
                    break;
                }
            }
        }

        comboCombatientes.setEnabled(comboCombatientes.getItemCount() > 0);
    }

    public void initLlenarCombosCombatientes(List<PersonajeBase> combatientes) {
        PersonajeBase combatiente1;
        PersonajeBase combatiente2;

        if (!combatientes.isEmpty()) {
            combatiente1 = combatientes.get(0);
        } else {
            combatiente1 = null;
        }

        if (combatientes.size() > 1) {
            combatiente2 = combatientes.get(1);
        } else {
            combatiente2 = null;
        }

        llenarComboCombatiente(ComboSeleccionarCombatiente1, combatientes, combatiente2);
        llenarComboCombatiente(ComboSeleccionarCombatiente2, combatientes, combatiente1);
    }

    public void actualizarDatosCombate(
            PersonajeBase combatiente1,
            PersonajeBase combatiente2) throws IOException {

        BtnGuardarEnBD.setEnabled(false);

        // ==========================================
        // COMBATIENTE 1
        // ==========================================
        actualizarAvatar(
                lblImageAvatarCombatiente1,
                combatiente1.getRutaImagen()
        );

        lblNombreCombatiente1.setText(combatiente1.getNombre());
        lblIdCombatiente1.setText("ID: " + combatiente1.getId());

        lblSaludCombatiente1.setText(
                combatiente1.getVida()
                + "/" + combatiente1.getVidaMaxima()
        );

        configurarBarraVida(
                BarraVidaCombatiente1,
                combatiente1.getVidaMaxima()
        );

        BarraVidaCombatiente1.setValue(combatiente1.getVida());

        lblValorFuerzaCombatiente1.setText(
                String.valueOf(combatiente1.getFuerza())
        );

        lblValorPoderCombatiente1.setText(
                String.valueOf(combatiente1.getPoder())
        );

        lblValorDefensaCombatiente1.setText(
                String.valueOf(combatiente1.getDefensa())
        );

        lblValorArmaCombatiente1.setText(
                combatiente1.getArma()
        );

        actualizarAtributosClase(
                combatiente1,
                new javax.swing.JLabel[]{
                    lblHabilidad1Combatiente1,
                    lblHabilidad2Combatiente1,
                    lblHabilidad3Combatiente1,
                    lblHabilidad4Combatiente1
                },
                new javax.swing.JLabel[]{
                    lblValorHabilidad1Combatiente1,
                    lblValorHabilidad2Combatiente1,
                    lblValorHabilidad3Combatiente1,
                    lblValorHabilidad4Combatiente1
                }
        );

        actualizarBotonHabilidadEspecial(
                BtnHabilidadEspecialCombatiente1,
                combatiente1
        );

        // ==========================================
        // COMBATIENTE 2
        // ==========================================
        actualizarAvatar(
                lblImageAvatarCombatiente2,
                combatiente2.getRutaImagen()
        );

        lblNombreCombatiente2.setText(combatiente2.getNombre());
        lblIdCombatiente2.setText("ID: " + combatiente2.getId());

        lblSaludCombatiente2.setText(
                combatiente2.getVida()
                + "/" + combatiente2.getVidaMaxima()
        );

        configurarBarraVida(
                BarraVidaCombatiente2,
                combatiente2.getVidaMaxima()
        );

        BarraVidaCombatiente2.setValue(combatiente2.getVida());

        lblValorFuerzaCombatiente2.setText(
                String.valueOf(combatiente2.getFuerza())
        );

        lblValorPoderCombatiente2.setText(
                String.valueOf(combatiente2.getPoder())
        );

        lblValorDefensaCombatiente2.setText(
                String.valueOf(combatiente2.getDefensa())
        );

        lblValorArmaCombatiente2.setText(
                combatiente2.getArma()
        );

        actualizarAtributosClase(
                combatiente2,
                new javax.swing.JLabel[]{
                    lblHabilidad1Combatiente2,
                    lblHabilidad2Combatiente2,
                    lblHabilidad3Combatiente2,
                    lblHabilidad4Combatiente2
                },
                new javax.swing.JLabel[]{
                    lblValorHabilidad1Combatiente2,
                    lblValorHabilidad2Combatiente2,
                    lblValorHabilidad3Combatiente2,
                    lblValorHabilidad4Combatiente2
                }
        );

        actualizarBotonHabilidadEspecial(
                BtnHabilidadEspecialCombatiente2,
                combatiente2
        );

        limpiarBitacora();
    }

    private void actualizarAvatar(JLabel etiqueta, String ruta)
            throws IOException {

        if (ruta == null || ruta.isBlank()) {
            etiqueta.setIcon(null);
            etiqueta.setText("Sin imagen");
            return;
        }

        if (ruta.startsWith("http://") || ruta.startsWith("https://")) {
            cargarImagen(ruta, etiqueta);

        } else {
            mostrarAvatarEnLabel(etiqueta, ruta);
        }
    }

    public void configurarBarraVida(JProgressBar barraVida, int vidaMax) {
        barraVida.setForeground(Color.GREEN);
        barraVida.setMinimum(0);
        barraVida.setMaximum(vidaMax);
        barraVida.setValue(vidaMax);
    }

    public void actualizarEstadisticasCombate(
            PersonajeBase combatiente1,
            PersonajeBase combatiente2) {

        actualizarVidaCombatiente(
                lblSaludCombatiente1,
                lblImageAvatarCombatiente1,
                BarraVidaCombatiente1,
                combatiente1.getVida(),
                combatiente1.getVidaMaxima()
        );

        actualizarVidaCombatiente(
                lblSaludCombatiente2,
                lblImageAvatarCombatiente2,
                BarraVidaCombatiente2,
                combatiente2.getVida(),
                combatiente2.getVidaMaxima()
        );
    }

    private void actualizarAtributosClase(
            PersonajeBase personaje,
            javax.swing.JLabel[] etiquetas,
            javax.swing.JLabel[] valores) {

        try {

            ObjectMapper mapper = new ObjectMapper();

            Map<String, Object> atributos = mapper.readValue(
                    personaje.getAtributosClaseSerializados(),
                    new TypeReference<Map<String, Object>>() {
            }
            );

            int i = 0;

            for (Map.Entry<String, Object> atributo : atributos.entrySet()) {

                if (i >= etiquetas.length) {
                    break;
                }

                String nombre = atributo.getKey();
                String valor = String.valueOf(atributo.getValue());

                // Convertir la clave JSON a un nombre legible
                nombre = nombre.substring(0, 1).toUpperCase()
                        + nombre.substring(1);

                nombre = nombre.replaceAll("([a-z])([A-Z])", "$1 $2");

                etiquetas[i].setText(nombre);
                valores[i].setText(valor);

                etiquetas[i].setVisible(true);
                valores[i].setVisible(true);

                i++;
            }

            // Ocultar los espacios que no se utilizan
            for (; i < etiquetas.length; i++) {

                etiquetas[i].setText("");
                valores[i].setText("");

                etiquetas[i].setVisible(false);
                valores[i].setVisible(false);
            }

        } catch (Exception e) {

            throw new RuntimeException(
                    "Error al actualizar los atributos de clase", e
            );
        }
    }

    public void actualizarVidaCombatiente(
            JLabel lblVida,
            JLabel lblImageAvatar,
            JProgressBar barraVida,
            int vida,
            int vidaMax) {

        lblVida.setText(vida + " / " + vidaMax);

        barraVida.setMinimum(0);
        barraVida.setMaximum(vidaMax);
        barraVida.setValue(vida);

        double porcentaje = (double) vida / vidaMax * 100;

        if (vida == 0) {
            barraVida.setValue(0);
            barraVida.setForeground(Color.GRAY);
            mostrarAvatarEnLabel(lblImageAvatar, RUTA_IMAGEN_PERSONAJE_MUERTO);
        } else if (porcentaje > 80) {
            barraVida.setForeground(Color.GREEN);
        } else if (porcentaje > 35) {
            barraVida.setForeground(Color.YELLOW);
        } else {
            barraVida.setForeground(Color.RED);
        }
    }

    public void bloquearBtnsCombatientes() {
        getBtnAtacarCombatiente1().setEnabled(false);
        getBtnHabilidadEspecialCombatiente1().setEnabled(false);

        getBtnAtacarCombatiente2().setEnabled(false);
        getBtnHabilidadEspecialCombatiente2().setEnabled(false);
    }

    public void actualizarBitacora(String mensaje, Color color) {

        StyledDocument documento = TextPaneBitacora.getStyledDocument();

        SimpleAttributeSet atributos = new SimpleAttributeSet();
        StyleConstants.setForeground(atributos, color);

        try {
            documento.insertString(
                    documento.getLength(),
                    mensaje,
                    atributos
            );

            // Mantener visible el último mensaje agregado
            TextPaneBitacora.setCaretPosition(documento.getLength());

        } catch (BadLocationException e) {
            e.printStackTrace();
        }
    }

    public void actualizarBitacora(String mensaje) {
        actualizarBitacora(mensaje, Color.WHITE);
    }

    public void limpiarBitacora() {
        TextPaneBitacora.setText("");
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }

    public void mostrarAdvertencia(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Validación",
                JOptionPane.WARNING_MESSAGE
        );
    }

    public void actualizarBotonesCombate(
            boolean combateEnCurso,
            boolean turnoCombatiente1) {

        // Combatiente 1
        BtnAtacarCombatiente1.setEnabled(combateEnCurso && turnoCombatiente1);
        BtnHabilidadEspecialCombatiente1.setEnabled(combateEnCurso && turnoCombatiente1);
        BtnIntercambiarArmaCombatiente1.setEnabled(combateEnCurso && turnoCombatiente1);

        // Combatiente 2
        BtnAtacarCombatiente2.setEnabled(combateEnCurso && !turnoCombatiente1);
        BtnHabilidadEspecialCombatiente2.setEnabled(combateEnCurso && !turnoCombatiente1);
        BtnIntercambiarArmaCombatiente2.setEnabled(combateEnCurso && !turnoCombatiente1);
    }

    public void actualizarIndicadoresTurno(
            boolean combateEnCurso,
            int nTurno,
            boolean turnoCombatiente1) {

        lblTurnoCombate.setText("TURNO " + nTurno);

        if (!combateEnCurso) {

            lblCombateEnCurso.setText("Combate finalizado");
            lblTurnoCombate.setText("TURNO " + (nTurno - 1));

            lblEstadoAtaqueCombatiente1.setText("Esperando combate");
            lblEstadoAtaqueCombatiente2.setText("Esperando combate");

            lblEstadoAtaqueCombatiente1.setForeground(COLOR_ESPERANDO_ATAQUE);
            lblEstadoAtaqueCombatiente2.setForeground(COLOR_ESPERANDO_ATAQUE);

            lblEstadoAtaqueCombatiente1.setIcon(ICONO_ESPERANDO_ATAQUE);
            lblEstadoAtaqueCombatiente2.setIcon(ICONO_ESPERANDO_ATAQUE);

            return;
        }

        lblCombateEnCurso.setText("Combate en curso");

        if (turnoCombatiente1) {

            lblEstadoAtaqueCombatiente1.setText("Selecciona ataque");
            lblEstadoAtaqueCombatiente1.setForeground(COLOR_SELECCIONAR_ATAQUE);
            lblEstadoAtaqueCombatiente1.setIcon(ICONO_SELECCIONAR_ATAQUE);

            lblEstadoAtaqueCombatiente2.setText("Esperando ataque");
            lblEstadoAtaqueCombatiente2.setForeground(COLOR_ESPERANDO_ATAQUE);
            lblEstadoAtaqueCombatiente2.setIcon(ICONO_ESPERANDO_ATAQUE);

        } else {

            lblEstadoAtaqueCombatiente1.setText("Esperando ataque");
            lblEstadoAtaqueCombatiente1.setForeground(COLOR_ESPERANDO_ATAQUE);
            lblEstadoAtaqueCombatiente1.setIcon(ICONO_ESPERANDO_ATAQUE);

            lblEstadoAtaqueCombatiente2.setText("Selecciona ataque");
            lblEstadoAtaqueCombatiente2.setForeground(COLOR_SELECCIONAR_ATAQUE);
            lblEstadoAtaqueCombatiente2.setIcon(ICONO_SELECCIONAR_ATAQUE);
        }
    }

    public void habilitarRegistroBatalla(boolean habilitar) {
        getBtnGuardarEnBD().setEnabled(habilitar);
    }

    public void mostrarResultadoCombate(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Combate finalizado",
                JOptionPane.INFORMATION_MESSAGE
        );
    }

    public PersonajeBase[] obtenerCombatientesSeleccionados() {

        PersonajeBase combatiente1
                = (PersonajeBase) getComboSeleccionarCombatiente1().getSelectedItem();

        PersonajeBase combatiente2
                = (PersonajeBase) getComboSeleccionarCombatiente2().getSelectedItem();

        return new PersonajeBase[]{
            combatiente1,
            combatiente2
        };
    }

    public boolean esComboCombatiente1(Object fuente) {
        return fuente == getComboSeleccionarCombatiente1();
    }

    public PersonajeBase obtenerCombatienteSeleccionado(Object fuente) {
        if (esComboCombatiente1(fuente)) {
            return (PersonajeBase) getComboSeleccionarCombatiente1().getSelectedItem();
        }

        return (PersonajeBase) getComboSeleccionarCombatiente2().getSelectedItem();
    }

    public void actualizarComboOpuesto(
            Object fuente,
            List<PersonajeBase> personajes,
            PersonajeBase seleccionado) {

        if (esComboCombatiente1(fuente)) {
            llenarComboCombatiente(
                    getComboSeleccionarCombatiente2(),
                    personajes,
                    seleccionado
            );
        } else {
            llenarComboCombatiente(
                    getComboSeleccionarCombatiente1(),
                    personajes,
                    seleccionado
            );
        }
    }

    private void configurarRenderersCombos() {

        ComboSeleccionarCombatiente1.setRenderer(
                new CombatienteComboRenderer(new Color(0x46C7E5))
        );

        ComboSeleccionarCombatiente2.setRenderer(
                new CombatienteComboRenderer(new Color(0xE6A858))
        );
    }

    public void actualizarArmasCombate(
            PersonajeBase combatiente1,
            PersonajeBase combatiente2) {

        lblValorArmaCombatiente1.setText(
                combatiente1.getArma()
        );

        lblValorArmaCombatiente2.setText(
                combatiente2.getArma()
        );
    }

    private void actualizarBotonHabilidadEspecial(
            JXButton boton,
            PersonajeBase personaje) {

        ClaseCombatiente clase = ClaseCombatiente.valueOf(
                personaje.getTipoClase().toUpperCase()
        );

        // Obtener nombre de la habilidad y separar las palabras
        String habilidad = personaje.getHabilidadEspecial();

        String textoHTML = "<html><center>";

        String[] palabras = habilidad.trim().split("\\s+");

        if (palabras.length > 4) {
            textoHTML += String.join("<br>", palabras);
        } else {
            textoHTML += habilidad;
        }

        textoHTML += "</center></html>";

        boton.setText(textoHTML);

        // Obtener y asignar el icono correspondiente a la clase
        boton.setIcon(new ImageIcon(clase.getRutaIconoHabilidad()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoCargaDeCombatientes = new javax.swing.JScrollPane();
        PanelFondoCargaDeCombatientes = new javax.swing.JPanel();
        FondoSeleccionCombatientes = new org.jdesktop.swingx.JXPanel();
        FondoCombateTurno = new org.jdesktop.swingx.JXPanel();
        ComboSeleccionarCombatiente2 = new org.jdesktop.swingx.JXComboBox();
        lblComboSeleccionarCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoSeleccionarCombatiente1 = new org.jdesktop.swingx.JXPanel();
        ComboSeleccionarCombatiente1 = new org.jdesktop.swingx.JXComboBox();
        lblComboSeleccionarCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoSeleccionarCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblCombateEnCurso = new org.jdesktop.swingx.JXLabel();
        lblTurnoCombate = new org.jdesktop.swingx.JXLabel();
        FondoBitacora = new org.jdesktop.swingx.JXPanel();
        lblBitacoraCombate = new org.jdesktop.swingx.JXLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TextPaneBitacora = new javax.swing.JTextPane();
        jXPanel2 = new org.jdesktop.swingx.JXPanel();
        BtnReiniciarCombate = new org.jdesktop.swingx.JXButton();
        BtnGuardarEnBD = new org.jdesktop.swingx.JXButton();
        jXLabel1 = new org.jdesktop.swingx.JXLabel();
        FondoCombatientes = new org.jdesktop.swingx.JXPanel();
        FondoCombatiente1 = new org.jdesktop.swingx.JXPanel();
        FondoHabilidades2Combatiente1 = new org.jdesktop.swingx.JXPanel();
        FondoHabilidad2Combatiente1 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad2Combatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad2Combatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad4Combatiente1 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad4Combatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad4Combatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad3Combatiente1 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad3Combatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad3Combatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoAccionesCombatiente1 = new org.jdesktop.swingx.JXPanel();
        BtnAtacarCombatiente1 = new org.jdesktop.swingx.JXButton();
        BtnIntercambiarArmaCombatiente1 = new org.jdesktop.swingx.JXButton();
        BtnHabilidadEspecialCombatiente1 = new org.jdesktop.swingx.JXButton();
        FondoCombatiente1Sup1 = new org.jdesktop.swingx.JXPanel();
        FondoEstadoCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblEstadoAtaqueCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblIconoEstadoAtaqueCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondolblIdCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblIdCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoEstadisticas1Combatiente1 = new org.jdesktop.swingx.JXPanel();
        lblSaludHPCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoAtributosBaseCombatiente1 = new org.jdesktop.swingx.JXPanel();
        FondoDefensaCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblDefensaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorDefensaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoFuerzaCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblFuerzaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorFuerzaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoPoderCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblPoderCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorPoderCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblIconSaludCombatiente1 = new org.jdesktop.swingx.JXLabel();
        BarraVidaCombatiente1 = new javax.swing.JProgressBar();
        lblSaludCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidades1Combatiente1 = new org.jdesktop.swingx.JXPanel();
        FondoArmaCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblArmaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorArmaCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad1Combatiente1 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad1Combatiente1 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad1Combatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoAvatarCombatiente1 = new org.jdesktop.swingx.JXPanel();
        lblNombreCombatiente1 = new org.jdesktop.swingx.JXLabel();
        lblImageAvatarCombatiente1 = new org.jdesktop.swingx.JXLabel();
        FondoCombatiente2 = new org.jdesktop.swingx.JXPanel();
        FondoHabilidades2Combatiente2 = new org.jdesktop.swingx.JXPanel();
        FondoHabilidad2Combatiente2 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad2Combatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad2Combatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad4Combatiente2 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad4Combatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad4Combatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad3Combatiente2 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad3Combatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad3Combatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoAccionesCombatiente2 = new org.jdesktop.swingx.JXPanel();
        BtnAtacarCombatiente2 = new org.jdesktop.swingx.JXButton();
        BtnIntercambiarArmaCombatiente2 = new org.jdesktop.swingx.JXButton();
        BtnHabilidadEspecialCombatiente2 = new org.jdesktop.swingx.JXButton();
        FondoCombatiente2Sup = new org.jdesktop.swingx.JXPanel();
        FondoEstadoCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblEstadoAtaqueCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblIconoEstadoAtaqueCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondolblIdCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblIdCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoEstadisticas1Combatiente2 = new org.jdesktop.swingx.JXPanel();
        lblSaludHPCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblIconSaludCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoAtributosBaseCombatiente2 = new org.jdesktop.swingx.JXPanel();
        FondoDefensaCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblDefensaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorDefensaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoFuerzaCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblFuerzaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorFuerzaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoPoderCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblPoderCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorPoderCombatiente2 = new org.jdesktop.swingx.JXLabel();
        BarraVidaCombatiente2 = new javax.swing.JProgressBar();
        lblSaludCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidades1Combatiente2 = new org.jdesktop.swingx.JXPanel();
        FondoArmaCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblArmaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorArmaCombatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoHabilidad1Combatiente2 = new org.jdesktop.swingx.JXPanel();
        lblHabilidad1Combatiente2 = new org.jdesktop.swingx.JXLabel();
        lblValorHabilidad1Combatiente2 = new org.jdesktop.swingx.JXLabel();
        FondoAvatarCombatiente2 = new org.jdesktop.swingx.JXPanel();
        lblNombreCombatiente2 = new org.jdesktop.swingx.JXLabel();
        lblImageAvatarCombatiente2 = new org.jdesktop.swingx.JXLabel();
        jXLabel2 = new org.jdesktop.swingx.JXLabel();

        setPreferredSize(new java.awt.Dimension(1481, 797));

        ScrollPaneFondoCargaDeCombatientes.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoCargaDeCombatientes.setBorder(null);
        ScrollPaneFondoCargaDeCombatientes.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoCargaDeCombatientes.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);

        PanelFondoCargaDeCombatientes.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoCargaDeCombatientes.setPreferredSize(new java.awt.Dimension(1450, 1000));

        FondoSeleccionCombatientes.setBackground(new java.awt.Color(17, 25, 44));

        FondoCombateTurno.setBackground(new java.awt.Color(17, 25, 44));

        ComboSeleccionarCombatiente2.setBackground(new java.awt.Color(8, 16, 35));
        ComboSeleccionarCombatiente2.setMaximumRowCount(5);
        ComboSeleccionarCombatiente2.setAutoscrolls(true);

        lblComboSeleccionarCombatiente2.setForeground(new java.awt.Color(254, 184, 94));
        lblComboSeleccionarCombatiente2.setText("COMBATIENTE 2  /// OPONENTE");
        lblComboSeleccionarCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoCombateTurnoLayout = new javax.swing.GroupLayout(FondoCombateTurno);
        FondoCombateTurno.setLayout(FondoCombateTurnoLayout);
        FondoCombateTurnoLayout.setHorizontalGroup(
            FondoCombateTurnoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombateTurnoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombateTurnoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ComboSeleccionarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 601, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblComboSeleccionarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        FondoCombateTurnoLayout.setVerticalGroup(
            FondoCombateTurnoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoCombateTurnoLayout.createSequentialGroup()
                .addContainerGap(12, Short.MAX_VALUE)
                .addComponent(lblComboSeleccionarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboSeleccionarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        FondoSeleccionarCombatiente1.setBackground(new java.awt.Color(17, 25, 44));

        ComboSeleccionarCombatiente1.setBackground(new java.awt.Color(8, 16, 35));
        ComboSeleccionarCombatiente1.setMaximumRowCount(5);
        ComboSeleccionarCombatiente1.setAutoscrolls(true);
        ComboSeleccionarCombatiente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboSeleccionarCombatiente1ActionPerformed(evt);
            }
        });

        lblComboSeleccionarCombatiente1.setForeground(new java.awt.Color(75, 212, 243));
        lblComboSeleccionarCombatiente1.setText("COMBATIENTE 1  /// RETADOR ACTIVO");
        lblComboSeleccionarCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoSeleccionarCombatiente1Layout = new javax.swing.GroupLayout(FondoSeleccionarCombatiente1);
        FondoSeleccionarCombatiente1.setLayout(FondoSeleccionarCombatiente1Layout);
        FondoSeleccionarCombatiente1Layout.setHorizontalGroup(
            FondoSeleccionarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoSeleccionarCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoSeleccionarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(ComboSeleccionarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblComboSeleccionarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        FondoSeleccionarCombatiente1Layout.setVerticalGroup(
            FondoSeleccionarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoSeleccionarCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblComboSeleccionarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(ComboSeleccionarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        FondoSeleccionarCombatiente2.setBackground(new java.awt.Color(8, 16, 35));
        FondoSeleccionarCombatiente2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(75, 212, 243)));

        lblCombateEnCurso.setForeground(new java.awt.Color(255, 255, 255));
        lblCombateEnCurso.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblCombateEnCurso.setText("COMBATE EN CURSO");
        lblCombateEnCurso.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblTurnoCombate.setForeground(new java.awt.Color(75, 212, 243));
        lblTurnoCombate.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTurnoCombate.setText("TURNO 06");
        lblTurnoCombate.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoSeleccionarCombatiente2Layout = new javax.swing.GroupLayout(FondoSeleccionarCombatiente2);
        FondoSeleccionarCombatiente2.setLayout(FondoSeleccionarCombatiente2Layout);
        FondoSeleccionarCombatiente2Layout.setHorizontalGroup(
            FondoSeleccionarCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblCombateEnCurso, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblTurnoCombate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoSeleccionarCombatiente2Layout.setVerticalGroup(
            FondoSeleccionarCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoSeleccionarCombatiente2Layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addComponent(lblCombateEnCurso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblTurnoCombate, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoSeleccionCombatientesLayout = new javax.swing.GroupLayout(FondoSeleccionCombatientes);
        FondoSeleccionCombatientes.setLayout(FondoSeleccionCombatientesLayout);
        FondoSeleccionCombatientesLayout.setHorizontalGroup(
            FondoSeleccionCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoSeleccionCombatientesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoSeleccionarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(FondoSeleccionarCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoCombateTurno, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoSeleccionCombatientesLayout.setVerticalGroup(
            FondoSeleccionCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoSeleccionCombatientesLayout.createSequentialGroup()
                .addContainerGap(10, Short.MAX_VALUE)
                .addGroup(FondoSeleccionCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoSeleccionarCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FondoCombateTurno, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(FondoSeleccionarCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        FondoBitacora.setBackground(new java.awt.Color(18, 25, 44));

        lblBitacoraCombate.setForeground(new java.awt.Color(255, 255, 255));
        lblBitacoraCombate.setText("Bitácora del Combate");
        lblBitacoraCombate.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        TextPaneBitacora.setEditable(false);
        TextPaneBitacora.setBackground(new java.awt.Color(6, 14, 32));
        jScrollPane1.setViewportView(TextPaneBitacora);

        jXPanel2.setBackground(new java.awt.Color(18, 25, 44));

        BtnReiniciarCombate.setBackground(new java.awt.Color(45, 52, 73));
        BtnReiniciarCombate.setForeground(new java.awt.Color(255, 255, 255));
        BtnReiniciarCombate.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_reiniciar.png"))); // NOI18N
        BtnReiniciarCombate.setText("Reiniciar Combate");
        BtnReiniciarCombate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnReiniciarCombateActionPerformed(evt);
            }
        });

        BtnGuardarEnBD.setBackground(new java.awt.Color(27, 189, 133));
        BtnGuardarEnBD.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardarEnBD.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_guardar.png"))); // NOI18N
        BtnGuardarEnBD.setText("Guardar en BD");

        javax.swing.GroupLayout jXPanel2Layout = new javax.swing.GroupLayout(jXPanel2);
        jXPanel2.setLayout(jXPanel2Layout);
        jXPanel2Layout.setHorizontalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnReiniciarCombate, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnGuardarEnBD, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jXPanel2Layout.setVerticalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BtnGuardarEnBD, javax.swing.GroupLayout.DEFAULT_SIZE, 39, Short.MAX_VALUE)
                    .addComponent(BtnReiniciarCombate, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jXLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_console.png"))); // NOI18N
        jXLabel1.setToolTipText("");

        javax.swing.GroupLayout FondoBitacoraLayout = new javax.swing.GroupLayout(FondoBitacora);
        FondoBitacora.setLayout(FondoBitacoraLayout);
        FondoBitacoraLayout.setHorizontalGroup(
            FondoBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoBitacoraLayout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addGroup(FondoBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(FondoBitacoraLayout.createSequentialGroup()
                        .addGroup(FondoBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(FondoBitacoraLayout.createSequentialGroup()
                                .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(lblBitacoraCombate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        FondoBitacoraLayout.setVerticalGroup(
            FondoBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoBitacoraLayout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(FondoBitacoraLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblBitacoraCombate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jXPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGap(24, 24, 24))
        );

        FondoCombatientes.setBackground(new java.awt.Color(7, 15, 34));

        FondoCombatiente1.setBackground(new java.awt.Color(17, 25, 44));

        FondoHabilidades2Combatiente1.setBackground(new java.awt.Color(8, 16, 35));

        FondoHabilidad2Combatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad2Combatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad2Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad2Combatiente1.setText("HABILIDAD 2");
        lblHabilidad2Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad2Combatiente1.setForeground(new java.awt.Color(252, 177, 169));
        lblValorHabilidad2Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad2Combatiente1.setText("Flecha de fuego");
        lblValorHabilidad2Combatiente1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad2Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad2Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidad2Combatiente1);
        FondoHabilidad2Combatiente1.setLayout(FondoHabilidad2Combatiente1Layout);
        FondoHabilidad2Combatiente1Layout.setHorizontalGroup(
            FondoHabilidad2Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad2Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad2Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad2Combatiente1Layout.setVerticalGroup(
            FondoHabilidad2Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad2Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad2Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad2Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        FondoHabilidad4Combatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad4Combatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad4Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad4Combatiente1.setText("HABILIDAD 4");
        lblHabilidad4Combatiente1.setFocusable(false);
        lblHabilidad4Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad4Combatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblValorHabilidad4Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad4Combatiente1.setText("Trampa rapida");
        lblValorHabilidad4Combatiente1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad4Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad4Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidad4Combatiente1);
        FondoHabilidad4Combatiente1.setLayout(FondoHabilidad4Combatiente1Layout);
        FondoHabilidad4Combatiente1Layout.setHorizontalGroup(
            FondoHabilidad4Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad4Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad4Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad4Combatiente1Layout.setVerticalGroup(
            FondoHabilidad4Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad4Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad4Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad4Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoHabilidad3Combatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad3Combatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad3Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad3Combatiente1.setText("HABILIDAD 3");
        lblHabilidad3Combatiente1.setFocusable(false);
        lblHabilidad3Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad3Combatiente1.setForeground(new java.awt.Color(66, 214, 156));
        lblValorHabilidad3Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad3Combatiente1.setText("Ojo de Halcón");
        lblValorHabilidad3Combatiente1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad3Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad3Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidad3Combatiente1);
        FondoHabilidad3Combatiente1.setLayout(FondoHabilidad3Combatiente1Layout);
        FondoHabilidad3Combatiente1Layout.setHorizontalGroup(
            FondoHabilidad3Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad3Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad3Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad3Combatiente1Layout.setVerticalGroup(
            FondoHabilidad3Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad3Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad3Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad3Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoHabilidades2Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidades2Combatiente1);
        FondoHabilidades2Combatiente1.setLayout(FondoHabilidades2Combatiente1Layout);
        FondoHabilidades2Combatiente1Layout.setHorizontalGroup(
            FondoHabilidades2Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoHabilidades2Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoHabilidad2Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondoHabilidad3Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(FondoHabilidad4Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoHabilidades2Combatiente1Layout.setVerticalGroup(
            FondoHabilidades2Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidades2Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoHabilidades2Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidad4Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidad2Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidad3Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        FondoAccionesCombatiente1.setBackground(new java.awt.Color(17, 25, 44));

        BtnAtacarCombatiente1.setBackground(new java.awt.Color(168, 35, 41));
        BtnAtacarCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        BtnAtacarCombatiente1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_grandes_40X40/Image_icono_Swords.png"))); // NOI18N
        BtnAtacarCombatiente1.setText("<html><center>Atacar<br>(Físico)</center></html>");
        BtnAtacarCombatiente1.setActionCommand("");
        BtnAtacarCombatiente1.setFont(new java.awt.Font("Sora", 0, 24)); // NOI18N
        BtnAtacarCombatiente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAtacarCombatiente1ActionPerformed(evt);
            }
        });

        BtnIntercambiarArmaCombatiente1.setBackground(new java.awt.Color(254, 184, 94));
        BtnIntercambiarArmaCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        BtnIntercambiarArmaCombatiente1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_grandes_40X40/Image_icono_exchange.png"))); // NOI18N
        BtnIntercambiarArmaCombatiente1.setText("<html><center>Intercambiar<br>Arma</center></html>");
        BtnIntercambiarArmaCombatiente1.setFont(new java.awt.Font("Sora", 0, 22)); // NOI18N
        BtnIntercambiarArmaCombatiente1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnIntercambiarArmaCombatiente1ActionPerformed(evt);
            }
        });

        BtnHabilidadEspecialCombatiente1.setBackground(new java.awt.Color(22, 189, 219));
        BtnHabilidadEspecialCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        BtnHabilidadEspecialCombatiente1.setText("Habilidad Especial");
        BtnHabilidadEspecialCombatiente1.setToolTipText("");
        BtnHabilidadEspecialCombatiente1.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoAccionesCombatiente1Layout = new javax.swing.GroupLayout(FondoAccionesCombatiente1);
        FondoAccionesCombatiente1.setLayout(FondoAccionesCombatiente1Layout);
        FondoAccionesCombatiente1Layout.setHorizontalGroup(
            FondoAccionesCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAccionesCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnAtacarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnHabilidadEspecialCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnIntercambiarArmaCombatiente1)
                .addContainerGap())
        );
        FondoAccionesCombatiente1Layout.setVerticalGroup(
            FondoAccionesCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAccionesCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAccionesCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnHabilidadEspecialCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnIntercambiarArmaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(BtnAtacarCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addContainerGap())
        );

        FondoCombatiente1Sup1.setBackground(new java.awt.Color(17, 25, 44));

        FondoEstadoCombatiente1.setBackground(new java.awt.Color(17, 25, 44));
        FondoEstadoCombatiente1.setForeground(new java.awt.Color(17, 25, 44));

        lblEstadoAtaqueCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblEstadoAtaqueCombatiente1.setText("SELECCIONANDO ATAQUE");
        lblEstadoAtaqueCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblIconoEstadoAtaqueCombatiente1.setForeground(new java.awt.Color(255, 255, 255));

        FondolblIdCombatiente1.setBackground(new java.awt.Color(41, 58, 78));

        lblIdCombatiente1.setBackground(new java.awt.Color(255, 255, 255));
        lblIdCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblIdCombatiente1.setText("ID : PER-000");
        lblIdCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondolblIdCombatiente1Layout = new javax.swing.GroupLayout(FondolblIdCombatiente1);
        FondolblIdCombatiente1.setLayout(FondolblIdCombatiente1Layout);
        FondolblIdCombatiente1Layout.setHorizontalGroup(
            FondolblIdCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondolblIdCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondolblIdCombatiente1Layout.setVerticalGroup(
            FondolblIdCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondolblIdCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoEstadoCombatiente1Layout = new javax.swing.GroupLayout(FondoEstadoCombatiente1);
        FondoEstadoCombatiente1.setLayout(FondoEstadoCombatiente1Layout);
        FondoEstadoCombatiente1Layout.setHorizontalGroup(
            FondoEstadoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadoCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIconoEstadoAtaqueCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 22, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblEstadoAtaqueCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondolblIdCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoEstadoCombatiente1Layout.setVerticalGroup(
            FondoEstadoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadoCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(FondolblIdCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FondoEstadoCombatiente1Layout.createSequentialGroup()
                        .addGroup(FondoEstadoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lblEstadoAtaqueCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblIconoEstadoAtaqueCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(4, 4, 4)))
                .addContainerGap())
        );

        FondoEstadisticas1Combatiente1.setBackground(new java.awt.Color(17, 25, 44));

        lblSaludHPCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblSaludHPCombatiente1.setText("SALUD (HP)");
        lblSaludHPCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        FondoAtributosBaseCombatiente1.setBackground(new java.awt.Color(8, 16, 35));

        FondoDefensaCombatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblDefensaCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblDefensaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDefensaCombatiente1.setText("DEFENSA");
        lblDefensaCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorDefensaCombatiente1.setForeground(new java.awt.Color(66, 214, 156));
        lblValorDefensaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorDefensaCombatiente1.setText("20");
        lblValorDefensaCombatiente1.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoDefensaCombatiente1Layout = new javax.swing.GroupLayout(FondoDefensaCombatiente1);
        FondoDefensaCombatiente1.setLayout(FondoDefensaCombatiente1Layout);
        FondoDefensaCombatiente1Layout.setHorizontalGroup(
            FondoDefensaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDefensaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorDefensaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoDefensaCombatiente1Layout.setVerticalGroup(
            FondoDefensaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoDefensaCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblDefensaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorDefensaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoFuerzaCombatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblFuerzaCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblFuerzaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFuerzaCombatiente1.setText("FUERZA");
        lblFuerzaCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorFuerzaCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblValorFuerzaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorFuerzaCombatiente1.setText("20");
        lblValorFuerzaCombatiente1.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoFuerzaCombatiente1Layout = new javax.swing.GroupLayout(FondoFuerzaCombatiente1);
        FondoFuerzaCombatiente1.setLayout(FondoFuerzaCombatiente1Layout);
        FondoFuerzaCombatiente1Layout.setHorizontalGroup(
            FondoFuerzaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblFuerzaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorFuerzaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoFuerzaCombatiente1Layout.setVerticalGroup(
            FondoFuerzaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoFuerzaCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblFuerzaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorFuerzaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoPoderCombatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblPoderCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblPoderCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPoderCombatiente1.setText("PODER");
        lblPoderCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorPoderCombatiente1.setForeground(new java.awt.Color(75, 212, 243));
        lblValorPoderCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorPoderCombatiente1.setText("20");
        lblValorPoderCombatiente1.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoPoderCombatiente1Layout = new javax.swing.GroupLayout(FondoPoderCombatiente1);
        FondoPoderCombatiente1.setLayout(FondoPoderCombatiente1Layout);
        FondoPoderCombatiente1Layout.setHorizontalGroup(
            FondoPoderCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblPoderCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorPoderCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoPoderCombatiente1Layout.setVerticalGroup(
            FondoPoderCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoPoderCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPoderCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorPoderCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoAtributosBaseCombatiente1Layout = new javax.swing.GroupLayout(FondoAtributosBaseCombatiente1);
        FondoAtributosBaseCombatiente1.setLayout(FondoAtributosBaseCombatiente1Layout);
        FondoAtributosBaseCombatiente1Layout.setHorizontalGroup(
            FondoAtributosBaseCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoAtributosBaseCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoFuerzaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 65, Short.MAX_VALUE)
                .addComponent(FondoPoderCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(FondoDefensaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoAtributosBaseCombatiente1Layout.setVerticalGroup(
            FondoAtributosBaseCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAtributosBaseCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAtributosBaseCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoPoderCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoDefensaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoFuerzaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        lblIconSaludCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblIconSaludCombatiente1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_vida_vacio.png"))); // NOI18N

        BarraVidaCombatiente1.setBackground(new java.awt.Color(17, 25, 44));
        BarraVidaCombatiente1.setForeground(new java.awt.Color(66, 214, 156));

        lblSaludCombatiente1.setForeground(new java.awt.Color(66, 214, 156));
        lblSaludCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSaludCombatiente1.setText("1000/1000");
        lblSaludCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        FondoHabilidades1Combatiente1.setBackground(new java.awt.Color(8, 16, 35));

        FondoArmaCombatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblArmaCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblArmaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblArmaCombatiente1.setText("Arma");
        lblArmaCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorArmaCombatiente1.setForeground(new java.awt.Color(254, 184, 94));
        lblValorArmaCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorArmaCombatiente1.setText("Arco Compuesto");
        lblValorArmaCombatiente1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorArmaCombatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoArmaCombatiente1Layout = new javax.swing.GroupLayout(FondoArmaCombatiente1);
        FondoArmaCombatiente1.setLayout(FondoArmaCombatiente1Layout);
        FondoArmaCombatiente1Layout.setHorizontalGroup(
            FondoArmaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblArmaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorArmaCombatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
        );
        FondoArmaCombatiente1Layout.setVerticalGroup(
            FondoArmaCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoArmaCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblArmaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorArmaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoHabilidad1Combatiente1.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad1Combatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad1Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad1Combatiente1.setText("HABILIDAD 1");
        lblHabilidad1Combatiente1.setFocusable(false);
        lblHabilidad1Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad1Combatiente1.setForeground(new java.awt.Color(75, 212, 243));
        lblValorHabilidad1Combatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad1Combatiente1.setText("Disparo Perforante");
        lblValorHabilidad1Combatiente1.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad1Combatiente1.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad1Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidad1Combatiente1);
        FondoHabilidad1Combatiente1.setLayout(FondoHabilidad1Combatiente1Layout);
        FondoHabilidad1Combatiente1Layout.setHorizontalGroup(
            FondoHabilidad1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad1Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad1Combatiente1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
        );
        FondoHabilidad1Combatiente1Layout.setVerticalGroup(
            FondoHabilidad1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad1Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad1Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoHabilidades1Combatiente1Layout = new javax.swing.GroupLayout(FondoHabilidades1Combatiente1);
        FondoHabilidades1Combatiente1.setLayout(FondoHabilidades1Combatiente1Layout);
        FondoHabilidades1Combatiente1Layout.setHorizontalGroup(
            FondoHabilidades1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoHabilidades1Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoArmaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondoHabilidad1Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoHabilidades1Combatiente1Layout.setVerticalGroup(
            FondoHabilidades1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidades1Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoHabilidades1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidad1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoArmaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoEstadisticas1Combatiente1Layout = new javax.swing.GroupLayout(FondoEstadisticas1Combatiente1);
        FondoEstadisticas1Combatiente1.setLayout(FondoEstadisticas1Combatiente1Layout);
        FondoEstadisticas1Combatiente1Layout.setHorizontalGroup(
            FondoEstadisticas1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadisticas1Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadisticas1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BarraVidaCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoAtributosBaseCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidades1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(FondoEstadisticas1Combatiente1Layout.createSequentialGroup()
                        .addComponent(lblIconSaludCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSaludHPCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(276, 276, 276)
                        .addComponent(lblSaludCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10))))
        );
        FondoEstadisticas1Combatiente1Layout.setVerticalGroup(
            FondoEstadisticas1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadisticas1Combatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadisticas1Combatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIconSaludCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaludHPCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaludCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BarraVidaCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoAtributosBaseCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(FondoHabilidades1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        FondoAvatarCombatiente1.setBackground(new java.awt.Color(17, 25, 44));

        lblNombreCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreCombatiente1.setText("Hakim");
        lblNombreCombatiente1.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        lblImageAvatarCombatiente1.setForeground(new java.awt.Color(255, 255, 255));
        lblImageAvatarCombatiente1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImageAvatarCombatiente1.setText("Imagen");

        javax.swing.GroupLayout FondoAvatarCombatiente1Layout = new javax.swing.GroupLayout(FondoAvatarCombatiente1);
        FondoAvatarCombatiente1.setLayout(FondoAvatarCombatiente1Layout);
        FondoAvatarCombatiente1Layout.setHorizontalGroup(
            FondoAvatarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAvatarCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAvatarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblNombreCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblImageAvatarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        FondoAvatarCombatiente1Layout.setVerticalGroup(
            FondoAvatarCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAvatarCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblImageAvatarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNombreCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoCombatiente1Sup1Layout = new javax.swing.GroupLayout(FondoCombatiente1Sup1);
        FondoCombatiente1Sup1.setLayout(FondoCombatiente1Sup1Layout);
        FondoCombatiente1Sup1Layout.setHorizontalGroup(
            FondoCombatiente1Sup1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente1Sup1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombatiente1Sup1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoEstadoCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(FondoCombatiente1Sup1Layout.createSequentialGroup()
                        .addComponent(FondoAvatarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(FondoEstadisticas1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );
        FondoCombatiente1Sup1Layout.setVerticalGroup(
            FondoCombatiente1Sup1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente1Sup1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoEstadoCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(FondoCombatiente1Sup1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FondoCombatiente1Sup1Layout.createSequentialGroup()
                        .addComponent(FondoAvatarCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18))
                    .addGroup(FondoCombatiente1Sup1Layout.createSequentialGroup()
                        .addComponent(FondoEstadisticas1Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );

        javax.swing.GroupLayout FondoCombatiente1Layout = new javax.swing.GroupLayout(FondoCombatiente1);
        FondoCombatiente1.setLayout(FondoCombatiente1Layout);
        FondoCombatiente1Layout.setHorizontalGroup(
            FondoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidades2Combatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoAccionesCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoCombatiente1Sup1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        FondoCombatiente1Layout.setVerticalGroup(
            FondoCombatiente1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoCombatiente1Sup1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoHabilidades2Combatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoAccionesCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoCombatiente2.setBackground(new java.awt.Color(17, 25, 44));

        FondoHabilidades2Combatiente2.setBackground(new java.awt.Color(8, 16, 35));

        FondoHabilidad2Combatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad2Combatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad2Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad2Combatiente2.setText("HABILIDAD 2");
        lblHabilidad2Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad2Combatiente2.setForeground(new java.awt.Color(252, 177, 169));
        lblValorHabilidad2Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad2Combatiente2.setText("Flecha de fuego");
        lblValorHabilidad2Combatiente2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad2Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad2Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidad2Combatiente2);
        FondoHabilidad2Combatiente2.setLayout(FondoHabilidad2Combatiente2Layout);
        FondoHabilidad2Combatiente2Layout.setHorizontalGroup(
            FondoHabilidad2Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad2Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad2Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad2Combatiente2Layout.setVerticalGroup(
            FondoHabilidad2Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad2Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad2Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad2Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoHabilidad4Combatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad4Combatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad4Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad4Combatiente2.setText("HABILIDAD 4");
        lblHabilidad4Combatiente2.setFocusable(false);
        lblHabilidad4Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad4Combatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblValorHabilidad4Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad4Combatiente2.setText("Trampa rapida");
        lblValorHabilidad4Combatiente2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad4Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad4Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidad4Combatiente2);
        FondoHabilidad4Combatiente2.setLayout(FondoHabilidad4Combatiente2Layout);
        FondoHabilidad4Combatiente2Layout.setHorizontalGroup(
            FondoHabilidad4Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad4Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad4Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad4Combatiente2Layout.setVerticalGroup(
            FondoHabilidad4Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad4Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad4Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad4Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE))
        );

        FondoHabilidad3Combatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad3Combatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad3Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad3Combatiente2.setText("HABILIDAD 3");
        lblHabilidad3Combatiente2.setFocusable(false);
        lblHabilidad3Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad3Combatiente2.setForeground(new java.awt.Color(66, 214, 156));
        lblValorHabilidad3Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad3Combatiente2.setText("Ojo de Halcón");
        lblValorHabilidad3Combatiente2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad3Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad3Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidad3Combatiente2);
        FondoHabilidad3Combatiente2.setLayout(FondoHabilidad3Combatiente2Layout);
        FondoHabilidad3Combatiente2Layout.setHorizontalGroup(
            FondoHabilidad3Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad3Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad3Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
        );
        FondoHabilidad3Combatiente2Layout.setVerticalGroup(
            FondoHabilidad3Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad3Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad3Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad3Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoHabilidades2Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidades2Combatiente2);
        FondoHabilidades2Combatiente2.setLayout(FondoHabilidades2Combatiente2Layout);
        FondoHabilidades2Combatiente2Layout.setHorizontalGroup(
            FondoHabilidades2Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoHabilidades2Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoHabilidad2Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondoHabilidad3Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(FondoHabilidad4Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoHabilidades2Combatiente2Layout.setVerticalGroup(
            FondoHabilidades2Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidades2Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoHabilidades2Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidad4Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidad2Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidad3Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        FondoAccionesCombatiente2.setBackground(new java.awt.Color(17, 25, 44));

        BtnAtacarCombatiente2.setBackground(new java.awt.Color(168, 35, 41));
        BtnAtacarCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        BtnAtacarCombatiente2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_grandes_40X40/Image_icono_Swords.png"))); // NOI18N
        BtnAtacarCombatiente2.setText("<html><center>Atacar<br>(Físico)</center></html>");
        BtnAtacarCombatiente2.setFont(new java.awt.Font("Sora", 0, 24)); // NOI18N
        BtnAtacarCombatiente2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnAtacarCombatiente2ActionPerformed(evt);
            }
        });

        BtnIntercambiarArmaCombatiente2.setBackground(new java.awt.Color(254, 184, 94));
        BtnIntercambiarArmaCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        BtnIntercambiarArmaCombatiente2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_grandes_40X40/Image_icono_exchange.png"))); // NOI18N
        BtnIntercambiarArmaCombatiente2.setText("<html><center>Intercambiar<br>Arma</center></html>");
        BtnIntercambiarArmaCombatiente2.setFont(new java.awt.Font("Sora", 0, 22)); // NOI18N
        BtnIntercambiarArmaCombatiente2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnIntercambiarArmaCombatiente2ActionPerformed(evt);
            }
        });

        BtnHabilidadEspecialCombatiente2.setBackground(new java.awt.Color(22, 189, 219));
        BtnHabilidadEspecialCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        BtnHabilidadEspecialCombatiente2.setText("Habilidad Especial");
        BtnHabilidadEspecialCombatiente2.setToolTipText("");
        BtnHabilidadEspecialCombatiente2.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoAccionesCombatiente2Layout = new javax.swing.GroupLayout(FondoAccionesCombatiente2);
        FondoAccionesCombatiente2.setLayout(FondoAccionesCombatiente2Layout);
        FondoAccionesCombatiente2Layout.setHorizontalGroup(
            FondoAccionesCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAccionesCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(BtnAtacarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 199, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(BtnHabilidadEspecialCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 198, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BtnIntercambiarArmaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 229, Short.MAX_VALUE)
                .addContainerGap())
        );
        FondoAccionesCombatiente2Layout.setVerticalGroup(
            FondoAccionesCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAccionesCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAccionesCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(BtnHabilidadEspecialCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnIntercambiarArmaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE)
                    .addComponent(BtnAtacarCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 100, Short.MAX_VALUE))
                .addContainerGap())
        );

        FondoCombatiente2Sup.setBackground(new java.awt.Color(17, 25, 44));

        FondoEstadoCombatiente2.setBackground(new java.awt.Color(17, 25, 44));
        FondoEstadoCombatiente2.setForeground(new java.awt.Color(17, 25, 44));

        lblEstadoAtaqueCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblEstadoAtaqueCombatiente2.setText("Esperando ATAQUE...");
        lblEstadoAtaqueCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblIconoEstadoAtaqueCombatiente2.setForeground(new java.awt.Color(255, 255, 255));

        FondolblIdCombatiente2.setBackground(new java.awt.Color(41, 58, 78));

        lblIdCombatiente2.setBackground(new java.awt.Color(255, 255, 255));
        lblIdCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblIdCombatiente2.setText("ID : PER-000");
        lblIdCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondolblIdCombatiente2Layout = new javax.swing.GroupLayout(FondolblIdCombatiente2);
        FondolblIdCombatiente2.setLayout(FondolblIdCombatiente2Layout);
        FondolblIdCombatiente2Layout.setHorizontalGroup(
            FondolblIdCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondolblIdCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondolblIdCombatiente2Layout.setVerticalGroup(
            FondolblIdCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondolblIdCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblIdCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoEstadoCombatiente2Layout = new javax.swing.GroupLayout(FondoEstadoCombatiente2);
        FondoEstadoCombatiente2.setLayout(FondoEstadoCombatiente2Layout);
        FondoEstadoCombatiente2Layout.setHorizontalGroup(
            FondoEstadoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadoCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondolblIdCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblIconoEstadoAtaqueCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblEstadoAtaqueCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoEstadoCombatiente2Layout.setVerticalGroup(
            FondoEstadoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoEstadoCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondolblIdCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FondoEstadoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                        .addComponent(lblEstadoAtaqueCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblIconoEstadoAtaqueCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );

        FondoEstadisticas1Combatiente2.setBackground(new java.awt.Color(17, 25, 44));

        lblSaludHPCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblSaludHPCombatiente2.setText("SALUD (HP)");
        lblSaludHPCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblIconSaludCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblIconSaludCombatiente2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_vida_vacio.png"))); // NOI18N

        FondoAtributosBaseCombatiente2.setBackground(new java.awt.Color(8, 16, 35));

        FondoDefensaCombatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblDefensaCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblDefensaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblDefensaCombatiente2.setText("DEFENSA");
        lblDefensaCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorDefensaCombatiente2.setForeground(new java.awt.Color(66, 214, 156));
        lblValorDefensaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorDefensaCombatiente2.setText("20");
        lblValorDefensaCombatiente2.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoDefensaCombatiente2Layout = new javax.swing.GroupLayout(FondoDefensaCombatiente2);
        FondoDefensaCombatiente2.setLayout(FondoDefensaCombatiente2Layout);
        FondoDefensaCombatiente2Layout.setHorizontalGroup(
            FondoDefensaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblDefensaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorDefensaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoDefensaCombatiente2Layout.setVerticalGroup(
            FondoDefensaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoDefensaCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblDefensaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorDefensaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoFuerzaCombatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblFuerzaCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblFuerzaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFuerzaCombatiente2.setText("FUERZA");
        lblFuerzaCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorFuerzaCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblValorFuerzaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorFuerzaCombatiente2.setText("20");
        lblValorFuerzaCombatiente2.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoFuerzaCombatiente2Layout = new javax.swing.GroupLayout(FondoFuerzaCombatiente2);
        FondoFuerzaCombatiente2.setLayout(FondoFuerzaCombatiente2Layout);
        FondoFuerzaCombatiente2Layout.setHorizontalGroup(
            FondoFuerzaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblFuerzaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorFuerzaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoFuerzaCombatiente2Layout.setVerticalGroup(
            FondoFuerzaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoFuerzaCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblFuerzaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorFuerzaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoPoderCombatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblPoderCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblPoderCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblPoderCombatiente2.setText("PODER");
        lblPoderCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorPoderCombatiente2.setForeground(new java.awt.Color(75, 212, 243));
        lblValorPoderCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorPoderCombatiente2.setText("20");
        lblValorPoderCombatiente2.setFont(new java.awt.Font("Sora", 0, 18)); // NOI18N

        javax.swing.GroupLayout FondoPoderCombatiente2Layout = new javax.swing.GroupLayout(FondoPoderCombatiente2);
        FondoPoderCombatiente2.setLayout(FondoPoderCombatiente2Layout);
        FondoPoderCombatiente2Layout.setHorizontalGroup(
            FondoPoderCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblPoderCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 125, Short.MAX_VALUE)
            .addComponent(lblValorPoderCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        FondoPoderCombatiente2Layout.setVerticalGroup(
            FondoPoderCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoPoderCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblPoderCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorPoderCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoAtributosBaseCombatiente2Layout = new javax.swing.GroupLayout(FondoAtributosBaseCombatiente2);
        FondoAtributosBaseCombatiente2.setLayout(FondoAtributosBaseCombatiente2Layout);
        FondoAtributosBaseCombatiente2Layout.setHorizontalGroup(
            FondoAtributosBaseCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoAtributosBaseCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoFuerzaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondoPoderCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38)
                .addComponent(FondoDefensaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoAtributosBaseCombatiente2Layout.setVerticalGroup(
            FondoAtributosBaseCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAtributosBaseCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAtributosBaseCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoPoderCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoDefensaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoFuerzaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        BarraVidaCombatiente2.setBackground(new java.awt.Color(17, 25, 44));
        BarraVidaCombatiente2.setForeground(new java.awt.Color(66, 214, 156));

        lblSaludCombatiente2.setForeground(new java.awt.Color(66, 214, 156));
        lblSaludCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblSaludCombatiente2.setText("1000/1000");
        lblSaludCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        FondoHabilidades1Combatiente2.setBackground(new java.awt.Color(8, 16, 35));

        FondoArmaCombatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblArmaCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblArmaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblArmaCombatiente2.setText("Arma");
        lblArmaCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorArmaCombatiente2.setForeground(new java.awt.Color(254, 184, 94));
        lblValorArmaCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorArmaCombatiente2.setText("Arco Compuesto");
        lblValorArmaCombatiente2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorArmaCombatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoArmaCombatiente2Layout = new javax.swing.GroupLayout(FondoArmaCombatiente2);
        FondoArmaCombatiente2.setLayout(FondoArmaCombatiente2Layout);
        FondoArmaCombatiente2Layout.setHorizontalGroup(
            FondoArmaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblArmaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorArmaCombatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 201, Short.MAX_VALUE)
        );
        FondoArmaCombatiente2Layout.setVerticalGroup(
            FondoArmaCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoArmaCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblArmaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorArmaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        FondoHabilidad1Combatiente2.setBackground(new java.awt.Color(17, 25, 45));

        lblHabilidad1Combatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblHabilidad1Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblHabilidad1Combatiente2.setText("HABILIDAD 1");
        lblHabilidad1Combatiente2.setFocusable(false);
        lblHabilidad1Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        lblValorHabilidad1Combatiente2.setForeground(new java.awt.Color(75, 212, 243));
        lblValorHabilidad1Combatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblValorHabilidad1Combatiente2.setText("Disparo Perforante");
        lblValorHabilidad1Combatiente2.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        lblValorHabilidad1Combatiente2.setFont(new java.awt.Font("Sora", 0, 12)); // NOI18N

        javax.swing.GroupLayout FondoHabilidad1Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidad1Combatiente2);
        FondoHabilidad1Combatiente2.setLayout(FondoHabilidad1Combatiente2Layout);
        FondoHabilidad1Combatiente2Layout.setHorizontalGroup(
            FondoHabilidad1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(lblHabilidad1Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(lblValorHabilidad1Combatiente2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 199, Short.MAX_VALUE)
        );
        FondoHabilidad1Combatiente2Layout.setVerticalGroup(
            FondoHabilidad1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidad1Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblHabilidad1Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblValorHabilidad1Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, 22, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout FondoHabilidades1Combatiente2Layout = new javax.swing.GroupLayout(FondoHabilidades1Combatiente2);
        FondoHabilidades1Combatiente2.setLayout(FondoHabilidades1Combatiente2Layout);
        FondoHabilidades1Combatiente2Layout.setHorizontalGroup(
            FondoHabilidades1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, FondoHabilidades1Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoArmaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(FondoHabilidad1Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        FondoHabilidades1Combatiente2Layout.setVerticalGroup(
            FondoHabilidades1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoHabilidades1Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoHabilidades1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidad1Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoArmaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoEstadisticas1Combatiente2Layout = new javax.swing.GroupLayout(FondoEstadisticas1Combatiente2);
        FondoEstadisticas1Combatiente2.setLayout(FondoEstadisticas1Combatiente2Layout);
        FondoEstadisticas1Combatiente2Layout.setHorizontalGroup(
            FondoEstadisticas1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadisticas1Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadisticas1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(BarraVidaCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoAtributosBaseCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoHabilidades1Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(FondoEstadisticas1Combatiente2Layout.createSequentialGroup()
                        .addComponent(lblIconSaludCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblSaludHPCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(264, 264, 264)
                        .addComponent(lblSaludCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 101, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10))))
        );
        FondoEstadisticas1Combatiente2Layout.setVerticalGroup(
            FondoEstadisticas1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoEstadisticas1Combatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoEstadisticas1Combatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblIconSaludCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaludHPCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblSaludCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(BarraVidaCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 26, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoAtributosBaseCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(FondoHabilidades1Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        FondoAvatarCombatiente2.setBackground(new java.awt.Color(17, 25, 44));

        lblNombreCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblNombreCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblNombreCombatiente2.setText("Hakim");
        lblNombreCombatiente2.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        lblImageAvatarCombatiente2.setForeground(new java.awt.Color(255, 255, 255));
        lblImageAvatarCombatiente2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImageAvatarCombatiente2.setText("Imagen");

        javax.swing.GroupLayout FondoAvatarCombatiente2Layout = new javax.swing.GroupLayout(FondoAvatarCombatiente2);
        FondoAvatarCombatiente2.setLayout(FondoAvatarCombatiente2Layout);
        FondoAvatarCombatiente2Layout.setHorizontalGroup(
            FondoAvatarCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAvatarCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoAvatarCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblNombreCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lblImageAvatarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        FondoAvatarCombatiente2Layout.setVerticalGroup(
            FondoAvatarCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoAvatarCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblImageAvatarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblNombreCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout FondoCombatiente2SupLayout = new javax.swing.GroupLayout(FondoCombatiente2Sup);
        FondoCombatiente2Sup.setLayout(FondoCombatiente2SupLayout);
        FondoCombatiente2SupLayout.setHorizontalGroup(
            FondoCombatiente2SupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente2SupLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombatiente2SupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoEstadoCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(FondoCombatiente2SupLayout.createSequentialGroup()
                        .addComponent(FondoEstadisticas1Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(FondoAvatarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        FondoCombatiente2SupLayout.setVerticalGroup(
            FondoCombatiente2SupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente2SupLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoEstadoCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(FondoCombatiente2SupLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(FondoCombatiente2SupLayout.createSequentialGroup()
                        .addComponent(FondoEstadisticas1Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(12, 12, 12))
                    .addGroup(FondoCombatiente2SupLayout.createSequentialGroup()
                        .addComponent(FondoAvatarCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        javax.swing.GroupLayout FondoCombatiente2Layout = new javax.swing.GroupLayout(FondoCombatiente2);
        FondoCombatiente2.setLayout(FondoCombatiente2Layout);
        FondoCombatiente2Layout.setHorizontalGroup(
            FondoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoHabilidades2Combatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoAccionesCombatiente2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoCombatiente2Sup, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        FondoCombatiente2Layout.setVerticalGroup(
            FondoCombatiente2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatiente2Layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(FondoCombatiente2Sup, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoHabilidades2Combatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoAccionesCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jXLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jXLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/Image_Versus.png"))); // NOI18N

        javax.swing.GroupLayout FondoCombatientesLayout = new javax.swing.GroupLayout(FondoCombatientes);
        FondoCombatientes.setLayout(FondoCombatientesLayout);
        FondoCombatientesLayout.setHorizontalGroup(
            FondoCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatientesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(FondoCombatiente1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jXLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(FondoCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        FondoCombatientesLayout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {FondoCombatiente1, FondoCombatiente2});

        FondoCombatientesLayout.setVerticalGroup(
            FondoCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(FondoCombatientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(FondoCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoCombatiente2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(FondoCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(FondoCombatiente1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jXLabel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout PanelFondoCargaDeCombatientesLayout = new javax.swing.GroupLayout(PanelFondoCargaDeCombatientes);
        PanelFondoCargaDeCombatientes.setLayout(PanelFondoCargaDeCombatientesLayout);
        PanelFondoCargaDeCombatientesLayout.setHorizontalGroup(
            PanelFondoCargaDeCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoCargaDeCombatientesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelFondoCargaDeCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(FondoSeleccionCombatientes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(FondoBitacora, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
            .addComponent(FondoCombatientes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        PanelFondoCargaDeCombatientesLayout.setVerticalGroup(
            PanelFondoCargaDeCombatientesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoCargaDeCombatientesLayout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(FondoSeleccionCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(FondoCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addComponent(FondoBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(49, Short.MAX_VALUE))
        );

        ScrollPaneFondoCargaDeCombatientes.setViewportView(PanelFondoCargaDeCombatientes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoCargaDeCombatientes, javax.swing.GroupLayout.DEFAULT_SIZE, 1481, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoCargaDeCombatientes, javax.swing.GroupLayout.DEFAULT_SIZE, 953, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnIntercambiarArmaCombatiente2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIntercambiarArmaCombatiente2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnIntercambiarArmaCombatiente2ActionPerformed

    private void BtnAtacarCombatiente2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAtacarCombatiente2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAtacarCombatiente2ActionPerformed

    private void BtnAtacarCombatiente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnAtacarCombatiente1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnAtacarCombatiente1ActionPerformed

    private void BtnIntercambiarArmaCombatiente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnIntercambiarArmaCombatiente1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnIntercambiarArmaCombatiente1ActionPerformed

    private void BtnReiniciarCombateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnReiniciarCombateActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnReiniciarCombateActionPerformed

    private void ComboSeleccionarCombatiente1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboSeleccionarCombatiente1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboSeleccionarCombatiente1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JProgressBar BarraVidaCombatiente1;
    private javax.swing.JProgressBar BarraVidaCombatiente2;
    private org.jdesktop.swingx.JXButton BtnAtacarCombatiente1;
    private org.jdesktop.swingx.JXButton BtnAtacarCombatiente2;
    private org.jdesktop.swingx.JXButton BtnGuardarEnBD;
    private org.jdesktop.swingx.JXButton BtnHabilidadEspecialCombatiente1;
    private org.jdesktop.swingx.JXButton BtnHabilidadEspecialCombatiente2;
    private org.jdesktop.swingx.JXButton BtnIntercambiarArmaCombatiente1;
    private org.jdesktop.swingx.JXButton BtnIntercambiarArmaCombatiente2;
    private org.jdesktop.swingx.JXButton BtnReiniciarCombate;
    private org.jdesktop.swingx.JXComboBox ComboSeleccionarCombatiente1;
    private org.jdesktop.swingx.JXComboBox ComboSeleccionarCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoAccionesCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoAccionesCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoArmaCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoArmaCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoAtributosBaseCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoAtributosBaseCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoAvatarCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoAvatarCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoBitacora;
    private org.jdesktop.swingx.JXPanel FondoCombateTurno;
    private org.jdesktop.swingx.JXPanel FondoCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoCombatiente1Sup1;
    private org.jdesktop.swingx.JXPanel FondoCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoCombatiente2Sup;
    private org.jdesktop.swingx.JXPanel FondoCombatientes;
    private org.jdesktop.swingx.JXPanel FondoDefensaCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoDefensaCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoEstadisticas1Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoEstadisticas1Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoEstadoCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoEstadoCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoFuerzaCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoFuerzaCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidad1Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidad1Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidad2Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidad2Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidad3Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidad3Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidad4Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidad4Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidades1Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidades1Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoHabilidades2Combatiente1;
    private org.jdesktop.swingx.JXPanel FondoHabilidades2Combatiente2;
    private org.jdesktop.swingx.JXPanel FondoPoderCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoPoderCombatiente2;
    private org.jdesktop.swingx.JXPanel FondoSeleccionCombatientes;
    private org.jdesktop.swingx.JXPanel FondoSeleccionarCombatiente1;
    private org.jdesktop.swingx.JXPanel FondoSeleccionarCombatiente2;
    private org.jdesktop.swingx.JXPanel FondolblIdCombatiente1;
    private org.jdesktop.swingx.JXPanel FondolblIdCombatiente2;
    private javax.swing.JPanel PanelFondoCargaDeCombatientes;
    private javax.swing.JScrollPane ScrollPaneFondoCargaDeCombatientes;
    private javax.swing.JTextPane TextPaneBitacora;
    private javax.swing.JScrollPane jScrollPane1;
    private org.jdesktop.swingx.JXLabel jXLabel1;
    private org.jdesktop.swingx.JXLabel jXLabel2;
    private org.jdesktop.swingx.JXPanel jXPanel2;
    private org.jdesktop.swingx.JXLabel lblArmaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblArmaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblBitacoraCombate;
    private org.jdesktop.swingx.JXLabel lblCombateEnCurso;
    private org.jdesktop.swingx.JXLabel lblComboSeleccionarCombatiente1;
    private org.jdesktop.swingx.JXLabel lblComboSeleccionarCombatiente2;
    private org.jdesktop.swingx.JXLabel lblDefensaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblDefensaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblEstadoAtaqueCombatiente1;
    private org.jdesktop.swingx.JXLabel lblEstadoAtaqueCombatiente2;
    private org.jdesktop.swingx.JXLabel lblFuerzaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblFuerzaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblHabilidad1Combatiente1;
    private org.jdesktop.swingx.JXLabel lblHabilidad1Combatiente2;
    private org.jdesktop.swingx.JXLabel lblHabilidad2Combatiente1;
    private org.jdesktop.swingx.JXLabel lblHabilidad2Combatiente2;
    private org.jdesktop.swingx.JXLabel lblHabilidad3Combatiente1;
    private org.jdesktop.swingx.JXLabel lblHabilidad3Combatiente2;
    private org.jdesktop.swingx.JXLabel lblHabilidad4Combatiente1;
    private org.jdesktop.swingx.JXLabel lblHabilidad4Combatiente2;
    private org.jdesktop.swingx.JXLabel lblIconSaludCombatiente1;
    private org.jdesktop.swingx.JXLabel lblIconSaludCombatiente2;
    private org.jdesktop.swingx.JXLabel lblIconoEstadoAtaqueCombatiente1;
    private org.jdesktop.swingx.JXLabel lblIconoEstadoAtaqueCombatiente2;
    private org.jdesktop.swingx.JXLabel lblIdCombatiente1;
    private org.jdesktop.swingx.JXLabel lblIdCombatiente2;
    private org.jdesktop.swingx.JXLabel lblImageAvatarCombatiente1;
    private org.jdesktop.swingx.JXLabel lblImageAvatarCombatiente2;
    private org.jdesktop.swingx.JXLabel lblNombreCombatiente1;
    private org.jdesktop.swingx.JXLabel lblNombreCombatiente2;
    private org.jdesktop.swingx.JXLabel lblPoderCombatiente1;
    private org.jdesktop.swingx.JXLabel lblPoderCombatiente2;
    private org.jdesktop.swingx.JXLabel lblSaludCombatiente1;
    private org.jdesktop.swingx.JXLabel lblSaludCombatiente2;
    private org.jdesktop.swingx.JXLabel lblSaludHPCombatiente1;
    private org.jdesktop.swingx.JXLabel lblSaludHPCombatiente2;
    private org.jdesktop.swingx.JXLabel lblTurnoCombate;
    private org.jdesktop.swingx.JXLabel lblValorArmaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblValorArmaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblValorDefensaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblValorDefensaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblValorFuerzaCombatiente1;
    private org.jdesktop.swingx.JXLabel lblValorFuerzaCombatiente2;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad1Combatiente1;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad1Combatiente2;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad2Combatiente1;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad2Combatiente2;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad3Combatiente1;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad3Combatiente2;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad4Combatiente1;
    private org.jdesktop.swingx.JXLabel lblValorHabilidad4Combatiente2;
    private org.jdesktop.swingx.JXLabel lblValorPoderCombatiente1;
    private org.jdesktop.swingx.JXLabel lblValorPoderCombatiente2;
    // End of variables declaration//GEN-END:variables

    public JProgressBar getBarraVidaCombatiente1() {
        return BarraVidaCombatiente1;
    }

    public void setBarraVidaCombatiente1(JProgressBar BarraVidaCombatiente1) {
        this.BarraVidaCombatiente1 = BarraVidaCombatiente1;
    }

    public JProgressBar getBarraVidaCombatiente2() {
        return BarraVidaCombatiente2;
    }

    public void setBarraVidaCombatiente2(JProgressBar BarraVidaCombatiente2) {
        this.BarraVidaCombatiente2 = BarraVidaCombatiente2;
    }

    public JXButton getBtnAtacarCombatiente1() {
        return BtnAtacarCombatiente1;
    }

    public void setBtnAtacarCombatiente1(JXButton BtnAtacarCombatiente1) {
        this.BtnAtacarCombatiente1 = BtnAtacarCombatiente1;
    }

    public JXButton getBtnAtacarCombatiente2() {
        return BtnAtacarCombatiente2;
    }

    public void setBtnAtacarCombatiente2(JXButton BtnAtacarCombatiente2) {
        this.BtnAtacarCombatiente2 = BtnAtacarCombatiente2;
    }

    public JXButton getBtnGuardarEnBD() {
        return BtnGuardarEnBD;
    }

    public void setBtnGuardarEnBD(JXButton BtnGuardarEnBD) {
        this.BtnGuardarEnBD = BtnGuardarEnBD;
    }

    public JXButton getBtnHabilidadEspecialCombatiente1() {
        return BtnHabilidadEspecialCombatiente1;
    }

    public void setBtnHabilidadEspecialCombatiente1(JXButton BtnHabilidadEspecialCombatiente1) {
        this.BtnHabilidadEspecialCombatiente1 = BtnHabilidadEspecialCombatiente1;
    }

    public JXButton getBtnHabilidadEspecialCombatiente2() {
        return BtnHabilidadEspecialCombatiente2;
    }

    public void setBtnHabilidadEspecialCombatiente2(JXButton BtnHabilidadEspecialCombatiente2) {
        this.BtnHabilidadEspecialCombatiente2 = BtnHabilidadEspecialCombatiente2;
    }

    public JXButton getBtnIntercambiarArmaCombatiente1() {
        return BtnIntercambiarArmaCombatiente1;
    }

    public void setBtnIntercambiarArmaCombatiente1(JXButton BtnIntercambiarArmaCombatiente1) {
        this.BtnIntercambiarArmaCombatiente1 = BtnIntercambiarArmaCombatiente1;
    }

    public JXButton getBtnIntercambiarArmaCombatiente2() {
        return BtnIntercambiarArmaCombatiente2;
    }

    public void setBtnIntercambiarArmaCombatiente2(JXButton BtnIntercambiarArmaCombatiente2) {
        this.BtnIntercambiarArmaCombatiente2 = BtnIntercambiarArmaCombatiente2;
    }

    public JXButton getBtnReiniciarCombate() {
        return BtnReiniciarCombate;
    }

    public void setBtnReiniciarCombate(JXButton BtnReiniciarCombate) {
        this.BtnReiniciarCombate = BtnReiniciarCombate;
    }

    public JXComboBox getComboSeleccionarCombatiente1() {
        return ComboSeleccionarCombatiente1;
    }

    public void setComboSeleccionarCombatiente1(JXComboBox ComboSeleccionarCombatiente1) {
        this.ComboSeleccionarCombatiente1 = ComboSeleccionarCombatiente1;
    }

    public JXComboBox getComboSeleccionarCombatiente2() {
        return ComboSeleccionarCombatiente2;
    }

    public void setComboSeleccionarCombatiente2(JXComboBox ComboSeleccionarCombatiente2) {
        this.ComboSeleccionarCombatiente2 = ComboSeleccionarCombatiente2;
    }

    public JTextPane getTextPaneBitacora() {
        return TextPaneBitacora;
    }

    public void setTextPaneBitacora(JTextPane TextPaneBitacora) {
        this.TextPaneBitacora = TextPaneBitacora;
    }

    public JXLabel getLblHabilidad1Combatiente1() {
        return lblHabilidad1Combatiente1;
    }

    public void setLblHabilidad1Combatiente1(JXLabel lblHabilidad1Combatiente1) {
        this.lblHabilidad1Combatiente1 = lblHabilidad1Combatiente1;
    }

    public JXLabel getLblHabilidad1Combatiente2() {
        return lblHabilidad1Combatiente2;
    }

    public void setLblHabilidad1Combatiente2(JXLabel lblHabilidad1Combatiente2) {
        this.lblHabilidad1Combatiente2 = lblHabilidad1Combatiente2;
    }

    public JXLabel getLblHabilidad2Combatiente1() {
        return lblHabilidad2Combatiente1;
    }

    public void setLblHabilidad2Combatiente1(JXLabel lblHabilidad2Combatiente1) {
        this.lblHabilidad2Combatiente1 = lblHabilidad2Combatiente1;
    }

    public JXLabel getLblHabilidad2Combatiente2() {
        return lblHabilidad2Combatiente2;
    }

    public void setLblHabilidad2Combatiente2(JXLabel lblHabilidad2Combatiente2) {
        this.lblHabilidad2Combatiente2 = lblHabilidad2Combatiente2;
    }

    public JXLabel getLblHabilidad3Combatiente1() {
        return lblHabilidad3Combatiente1;
    }

    public void setLblHabilidad3Combatiente1(JXLabel lblHabilidad3Combatiente1) {
        this.lblHabilidad3Combatiente1 = lblHabilidad3Combatiente1;
    }

    public JXLabel getLblHabilidad3Combatiente2() {
        return lblHabilidad3Combatiente2;
    }

    public void setLblHabilidad3Combatiente2(JXLabel lblHabilidad3Combatiente2) {
        this.lblHabilidad3Combatiente2 = lblHabilidad3Combatiente2;
    }

    public JXLabel getLblHabilidad4Combatiente1() {
        return lblHabilidad4Combatiente1;
    }

    public void setLblHabilidad4Combatiente1(JXLabel lblHabilidad4Combatiente1) {
        this.lblHabilidad4Combatiente1 = lblHabilidad4Combatiente1;
    }

    public JXLabel getLblHabilidad4Combatiente2() {
        return lblHabilidad4Combatiente2;
    }

    public void setLblHabilidad4Combatiente2(JXLabel lblHabilidad4Combatiente2) {
        this.lblHabilidad4Combatiente2 = lblHabilidad4Combatiente2;
    }

    public JXLabel getLblIconSaludCombatiente1() {
        return lblIconSaludCombatiente1;
    }

    public void setLblIconSaludCombatiente1(JXLabel lblIconSaludCombatiente1) {
        this.lblIconSaludCombatiente1 = lblIconSaludCombatiente1;
    }

    public JXLabel getLblIconSaludCombatiente2() {
        return lblIconSaludCombatiente2;
    }

    public void setLblIconSaludCombatiente2(JXLabel lblIconSaludCombatiente2) {
        this.lblIconSaludCombatiente2 = lblIconSaludCombatiente2;
    }

    public JXLabel getLblIconoEstadoAtaqueCombatiente1() {
        return lblIconoEstadoAtaqueCombatiente1;
    }

    public void setLblIconoEstadoAtaqueCombatiente1(JXLabel lblIconoEstadoAtaqueCombatiente1) {
        this.lblIconoEstadoAtaqueCombatiente1 = lblIconoEstadoAtaqueCombatiente1;
    }

    public JXLabel getLblIconoEstadoAtaqueCombatiente2() {
        return lblIconoEstadoAtaqueCombatiente2;
    }

    public void setLblIconoEstadoAtaqueCombatiente2(JXLabel lblIconoEstadoAtaqueCombatiente2) {
        this.lblIconoEstadoAtaqueCombatiente2 = lblIconoEstadoAtaqueCombatiente2;
    }

    public JXLabel getLblIdCombatiente1() {
        return lblIdCombatiente1;
    }

    public void setLblIdCombatiente1(JXLabel lblIdCombatiente1) {
        this.lblIdCombatiente1 = lblIdCombatiente1;
    }

    public JXLabel getLblIdCombatiente2() {
        return lblIdCombatiente2;
    }

    public void setLblIdCombatiente2(JXLabel lblIdCombatiente2) {
        this.lblIdCombatiente2 = lblIdCombatiente2;
    }

    public JXLabel getLblImageAvatarCombatiente1() {
        return lblImageAvatarCombatiente1;
    }

    public void setLblImageAvatarCombatiente1(JXLabel lblImageAvatarCombatiente1) {
        this.lblImageAvatarCombatiente1 = lblImageAvatarCombatiente1;
    }

    public JXLabel getLblImageAvatarCombatiente2() {
        return lblImageAvatarCombatiente2;
    }

    public void setLblImageAvatarCombatiente2(JXLabel lblImageAvatarCombatiente2) {
        this.lblImageAvatarCombatiente2 = lblImageAvatarCombatiente2;
    }

    public JXLabel getLblNombreCombatiente1() {
        return lblNombreCombatiente1;
    }

    public void setLblNombreCombatiente1(JXLabel lblNombreCombatiente1) {
        this.lblNombreCombatiente1 = lblNombreCombatiente1;
    }

    public JXLabel getLblNombreCombatiente2() {
        return lblNombreCombatiente2;
    }

    public void setLblNombreCombatiente2(JXLabel lblNombreCombatiente2) {
        this.lblNombreCombatiente2 = lblNombreCombatiente2;
    }

    public JXLabel getLblPoderCombatiente1() {
        return lblPoderCombatiente1;
    }

    public void setLblPoderCombatiente1(JXLabel lblPoderCombatiente1) {
        this.lblPoderCombatiente1 = lblPoderCombatiente1;
    }

    public JXLabel getLblPoderCombatiente2() {
        return lblPoderCombatiente2;
    }

    public void setLblPoderCombatiente2(JXLabel lblPoderCombatiente2) {
        this.lblPoderCombatiente2 = lblPoderCombatiente2;
    }

    public JXLabel getLblSaludCombatiente1() {
        return lblSaludCombatiente1;
    }

    public void setLblSaludCombatiente1(JXLabel lblSaludCombatiente1) {
        this.lblSaludCombatiente1 = lblSaludCombatiente1;
    }

    public JXLabel getLblSaludCombatiente2() {
        return lblSaludCombatiente2;
    }

    public void setLblSaludCombatiente2(JXLabel lblSaludCombatiente2) {
        this.lblSaludCombatiente2 = lblSaludCombatiente2;
    }

    public JXLabel getLblSaludHPCombatiente1() {
        return lblSaludHPCombatiente1;
    }

    public void setLblSaludHPCombatiente1(JXLabel lblSaludHPCombatiente1) {
        this.lblSaludHPCombatiente1 = lblSaludHPCombatiente1;
    }

    public JXLabel getLblSaludHPCombatiente2() {
        return lblSaludHPCombatiente2;
    }

    public void setLblSaludHPCombatiente2(JXLabel lblSaludHPCombatiente2) {
        this.lblSaludHPCombatiente2 = lblSaludHPCombatiente2;
    }

    public JXLabel getLblTurnoCombate() {
        return lblTurnoCombate;
    }

    public void setLblTurnoCombate(JXLabel lblTurnoCombate) {
        this.lblTurnoCombate = lblTurnoCombate;
    }

    public JXLabel getLblValoeHabilidad3Combatiente2() {
        return lblValorHabilidad3Combatiente2;
    }

    public void setLblValoeHabilidad3Combatiente2(JXLabel lblValoeHabilidad3Combatiente2) {
        this.lblValorHabilidad3Combatiente2 = lblValoeHabilidad3Combatiente2;
    }

    public JXLabel getLblValorArmaCombatiente1() {
        return lblValorArmaCombatiente1;
    }

    public void setLblValorArmaCombatiente1(JXLabel lblValorArmaCombatiente1) {
        this.lblValorArmaCombatiente1 = lblValorArmaCombatiente1;
    }

    public JXLabel getLblValorArmaCombatiente2() {
        return lblValorArmaCombatiente2;
    }

    public void setLblValorArmaCombatiente2(JXLabel lblValorArmaCombatiente2) {
        this.lblValorArmaCombatiente2 = lblValorArmaCombatiente2;
    }

    public JXLabel getLblValorDefensaCombatiente1() {
        return lblValorDefensaCombatiente1;
    }

    public void setLblValorDefensaCombatiente1(JXLabel lblValorDefensaCombatiente1) {
        this.lblValorDefensaCombatiente1 = lblValorDefensaCombatiente1;
    }

    public JXLabel getLblValorDefensaCombatiente2() {
        return lblValorDefensaCombatiente2;
    }

    public void setLblValorDefensaCombatiente2(JXLabel lblValorDefensaCombatiente2) {
        this.lblValorDefensaCombatiente2 = lblValorDefensaCombatiente2;
    }

    public JXLabel getLblValorFuerzaCombatiente1() {
        return lblValorFuerzaCombatiente1;
    }

    public void setLblValorFuerzaCombatiente1(JXLabel lblValorFuerzaCombatiente1) {
        this.lblValorFuerzaCombatiente1 = lblValorFuerzaCombatiente1;
    }

    public JXLabel getLblValorFuerzaCombatiente2() {
        return lblValorFuerzaCombatiente2;
    }

    public void setLblValorFuerzaCombatiente2(JXLabel lblValorFuerzaCombatiente2) {
        this.lblValorFuerzaCombatiente2 = lblValorFuerzaCombatiente2;
    }

    public JXLabel getLblValorHabilidad1Combatiente1() {
        return lblValorHabilidad1Combatiente1;
    }

    public void setLblValorHabilidad1Combatiente1(JXLabel lblValorHabilidad1Combatiente1) {
        this.lblValorHabilidad1Combatiente1 = lblValorHabilidad1Combatiente1;
    }

    public JXLabel getLblValorHabilidad1Combatiente2() {
        return lblValorHabilidad1Combatiente2;
    }

    public void setLblValorHabilidad1Combatiente2(JXLabel lblValorHabilidad1Combatiente2) {
        this.lblValorHabilidad1Combatiente2 = lblValorHabilidad1Combatiente2;
    }

    public JXLabel getLblValorHabilidad2Combatiente1() {
        return lblValorHabilidad2Combatiente1;
    }

    public void setLblValorHabilidad2Combatiente1(JXLabel lblValorHabilidad2Combatiente1) {
        this.lblValorHabilidad2Combatiente1 = lblValorHabilidad2Combatiente1;
    }

    public JXLabel getLblValorHabilidad2Combatiente2() {
        return lblValorHabilidad2Combatiente2;
    }

    public void setLblValorHabilidad2Combatiente2(JXLabel lblValorHabilidad2Combatiente2) {
        this.lblValorHabilidad2Combatiente2 = lblValorHabilidad2Combatiente2;
    }

    public JXLabel getLblValorHabilidad3Combatiente1() {
        return lblValorHabilidad3Combatiente1;
    }

    public void setLblValorHabilidad3Combatiente1(JXLabel lblValorHabilidad3Combatiente1) {
        this.lblValorHabilidad3Combatiente1 = lblValorHabilidad3Combatiente1;
    }

    public JXLabel getLblValorHabilidad4Combatiente1() {
        return lblValorHabilidad4Combatiente1;
    }

    public void setLblValorHabilidad4Combatiente1(JXLabel lblValorHabilidad4Combatiente1) {
        this.lblValorHabilidad4Combatiente1 = lblValorHabilidad4Combatiente1;
    }

    public JXLabel getLblValorHabilidad4Combatiente2() {
        return lblValorHabilidad4Combatiente2;
    }

    public void setLblValorHabilidad4Combatiente2(JXLabel lblValorHabilidad4Combatiente2) {
        this.lblValorHabilidad4Combatiente2 = lblValorHabilidad4Combatiente2;
    }

    public JXLabel getLblValorPoderCombatiente1() {
        return lblValorPoderCombatiente1;
    }

    public void setLblValorPoderCombatiente1(JXLabel lblValorPoderCombatiente1) {
        this.lblValorPoderCombatiente1 = lblValorPoderCombatiente1;
    }

    public JXLabel getLblValorPoderCombatiente2() {
        return lblValorPoderCombatiente2;
    }

    public void setLblValorPoderCombatiente2(JXLabel lblValorPoderCombatiente2) {
        this.lblValorPoderCombatiente2 = lblValorPoderCombatiente2;
    }

}
