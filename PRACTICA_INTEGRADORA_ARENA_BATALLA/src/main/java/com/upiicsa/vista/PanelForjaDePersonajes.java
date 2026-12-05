package com.upiicsa.vista;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upiicsa.componentes.HighlighterColorClase;
import com.upiicsa.componentes.renders.RenderizadorComboClase;
import com.upiicsa.componentes.renders.RenderizadorTablaCombatientes;
import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import com.upiicsa.modelo.clases.PersonajeBase;
import com.upiicsa.modelo.enumeraciones.RangoEstadistica;
import java.awt.Image;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.swingx.JXButton;
import com.upiicsa.utilidades.ImagenUtilidades;
import java.awt.Color;
import java.awt.Font;
import java.awt.event.KeyListener;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import org.jdesktop.swingx.JXComboBox;
import org.jdesktop.swingx.JXTable;

public class PanelForjaDePersonajes extends org.jdesktop.swingx.JXPanel {

    private final DefaultTableModel modeloTabla;
    private final List<JLabel> labelsExtra = new ArrayList<>();
    private final List<JTextField> camposExtra = new ArrayList<>();
    private final ImagenUtilidades imagenUtilidades = new ImagenUtilidades();

    private final KeyAdapter listenerNumerico = new KeyAdapter() {
        @Override
        public void keyTyped(KeyEvent e) {
            if (!Character.isDigit(e.getKeyChar())) {
                e.consume();
            }
        }
    };

    public PanelForjaDePersonajes() {
        initComponents();
        llenarListasExtra();
        configurarTablaCombatientes();

        configurarComboClases(ComboClaseSeleccionada);
        llenarComboClases(ComboClaseSeleccionada);
        llenarComboClases(ComboFiltroClase);

        configurarComboClases(ComboClaseSeleccionada);
        configurarComboClases(ComboFiltroClase);
        actualizarElementosClase();

        ComboFiltroClase.insertItemAt("Todas las clases", 0);
        ComboFiltroClase.setSelectedIndex(0);

        modeloTabla = (DefaultTableModel) TableRegistroCombatientes.getModel();

        restringirSoloNumeros(TxtVida);
        restringirSoloNumeros(TxtFuerza);
        restringirSoloNumeros(TxtPoder);
        restringirSoloNumeros(TxtDefensa);
    }

    public void setControlador(ActionListener actionListener) {
        // TODO: Registrar 'actionListener' en todos los botones (Guardar, Actualizar, Eliminar, Subir Avatar, Atacar, Especial);
        BtnGuardar.addActionListener(actionListener);
        BtnActualizar.addActionListener(actionListener);
        BtnEliminar.addActionListener(actionListener);
        BtnSubirAvatar.addActionListener(actionListener);
        BtnLimpiar.addActionListener(actionListener);
        ComboClaseSeleccionada.addActionListener(actionListener);
        BtnBuscar.addActionListener(actionListener);
        ComboFiltroClase.addActionListener(actionListener);
    }

    public String abrirSelectorImagen() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileFilter(new FileNameExtensionFilter("Imágenes (PNG, JPG)", "png", "jpg",
                "jpeg"));
        if (chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
            File archivo = chooser.getSelectedFile();
            mostrarAvatarEnLabel(lblImageAvatarCombatiente, archivo.getAbsolutePath());
            return archivo.getAbsolutePath();
        }
        return null;
    }

    public void mostrarAvatarEnLabel(JLabel destino, String rutaImagen) {
        ImageIcon icono = new ImageIcon(rutaImagen);
        Image escalada = icono.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
        destino.setText("");
        destino.setIcon(new ImageIcon(escalada));
    }

    public void restringirSoloNumeros(JTextField campo) {
        for (KeyListener listener : campo.getKeyListeners()) {
            if (listener == listenerNumerico) {
                return;
            }
        }

        campo.addKeyListener(listenerNumerico);
    }

    public void permitirTexto(JTextField campo) {
        campo.removeKeyListener(listenerNumerico);
    }

    public void refrescarTabla(List<PersonajeBase> lista) {
        modeloTabla.setRowCount(0);
        for (PersonajeBase p : lista) {
            // TODO: Construir el arreglo Object[] fila usando los getters polimórficos de 'p' 
            // y agregarlo con modeloTabla.addRow(fila); 

            Object[] fila = {
                p.getId(),
                p.getNombre(),
                p.getTipoClase(),
                p.getVida(),
                p.getFuerza(),
                p.getPoder(),
                p.getDefensa(),
                p.getArma(),
                p.getHabilidadEspecial()
            };

            modeloTabla.addRow(fila);

        }

        System.out.println("Personajes recibidos: " + lista.size());
        System.out.println("Filas de la tabla: " + modeloTabla.getRowCount());

    }

    public void limpiarRegistro() {
        TxtId.setText("");
        TxtNombre.setText("");
        TxtVida.setText("");
        TxtFuerza.setText("");
        TxtPoder.setText("");
        TxtDefensa.setText("");
        TxtArma.setText("");
        ComboClaseSeleccionada.setSelectedIndex(0);
        CheckBoxHabilidadBooleana.setSelected(false);
        actualizarElementosClase();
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

    public void llenarListasExtra() {
        labelsExtra.add(lblRegistroHabilidadExtra1);
        labelsExtra.add(lblRegistroHabilidadExtra2);
        labelsExtra.add(lblRegistroHabilidadExtra3);
        labelsExtra.add(lblRegistroHabilidadExtra4);

        camposExtra.add(TxtHabilidadExtra1);
        camposExtra.add(TxtHabilidadExtra2);
        camposExtra.add(TxtHabilidadExtra3);
        camposExtra.add(TxtHabilidadExtra4);
    }

    private void llenarComboClases(JXComboBox combo) {

        combo.removeAllItems();

        for (ClaseCombatiente clase : ClaseCombatiente.values()) {
            combo.addItem(clase.getNombre());
        }
    }

    public void actualizarElementosClase() {
        if (ComboClaseSeleccionada.getSelectedItem() == null) {
            return;
        }

        String claseSeleccionada = ComboClaseSeleccionada.getSelectedItem().toString();
        int nHabExtra;
        int nMaxExtra = 4;

        for (int i = 0; i < nMaxExtra; i++) {
            camposExtra.get(i).setText("");
        }
        CheckBoxHabilidadBooleana.setSelected(false);

        ClaseCombatiente clase = ClaseCombatiente.valueOf(
                claseSeleccionada.toUpperCase()
        );

        String[] atributos = clase.getAtributos();

        nHabExtra = atributos.length;

        for (int i = 0; i < nHabExtra; i++) {

            String atributo = atributos[i];

            labelsExtra.get(i).setText(atributo);

            labelsExtra.get(i).setVisible(true);
            camposExtra.get(i).setVisible(true);

            if (esAtributoNumerico(atributo)) {
                restringirSoloNumeros(camposExtra.get(i));
            } else {
                permitirTexto(camposExtra.get(i));
            }
        }

        for (int i = nHabExtra; i < nMaxExtra; i++) {
            labelsExtra.get(i).setVisible(false);
            camposExtra.get(i).setVisible(false);
        }

        if (clase.tieneAtributoBooleano()) {
            CheckBoxHabilidadBooleana.setVisible(true);
            String[] atributosBooleanos = clase.getAtributosBooleanos();
            CheckBoxHabilidadBooleana.setText(atributosBooleanos[0]);
        } else {
            CheckBoxHabilidadBooleana.setVisible(false);
        }

        mostrarAvatarEnLabel(lblImageAvatarCombatiente, clase.getRutaImagenAvatarDefault());

        revalidate();
        repaint();
    }

    public void actualizarPersonajeBuscado(PersonajeBase personaje) {

        ComboClaseSeleccionada.setSelectedItem(personaje.getTipoClase());

        actualizarElementosClase();

        TxtId.setText(personaje.getId());
        TxtNombre.setText(personaje.getNombre());
        TxtVida.setText(String.valueOf(personaje.getVida()));
        TxtFuerza.setText(String.valueOf(personaje.getFuerza()));
        TxtPoder.setText(String.valueOf(personaje.getPoder()));
        TxtDefensa.setText(String.valueOf(personaje.getDefensa()));
        TxtArma.setText(personaje.getArma());

        try {

            ObjectMapper mapper = new ObjectMapper();

            Map<String, Object> atributos = mapper.readValue(
                    personaje.getAtributosClaseSerializados(),
                    new TypeReference<Map<String, Object>>() {
            }
            );

            String clase = personaje.getTipoClase();

            // Cargar atributos adicionales.
            for (int i = 0; i < ClaseCombatiente.valueOf(
                    clase.toUpperCase()
            ).getAtributos().length; i++) {

                String clave = obtenerClaveAtributo(clase, i);

                camposExtra.get(i).setText(
                        String.valueOf(atributos.get(clave))
                );
            }

            // Cargar atributo booleano.
            String claveBooleana = null;

            switch (clase) {
                case "Caballero":
                    claveBooleana = "escudo";
                    break;

                case "Polinene":
                    claveBooleana = "tamear";
                    break;

                case "Saiyan":
                    claveBooleana = "cola";
                    break;
            }

            if (claveBooleana != null) {
                CheckBoxHabilidadBooleana.setSelected(
                        Boolean.parseBoolean(
                                String.valueOf(atributos.get(claveBooleana))
                        )
                );
            }

        } catch (Exception ex) {
            mostrarError(
                    "Error al recuperar los atributos: " + ex.getMessage()
            );
            return;
        }

        ImageIcon avatar = imagenUtilidades.escalarImagen(
                personaje.getRutaImagen(),
                120,
                120
        );

        if (avatar != null) {
            lblImageAvatarCombatiente.setIcon(avatar);
        } else {
            lblImageAvatarCombatiente.setIcon(null);
        }

        revalidate();
        repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        ScrollPaneFondoForjaDePersonajes = new javax.swing.JScrollPane();
        PanelFondoForjaDePersonajes = new javax.swing.JPanel();
        PanelFondoTituloForjaDePersonajes = new org.jdesktop.swingx.JXPanel();
        jXPanel11 = new org.jdesktop.swingx.JXPanel();
        jXPanel9 = new org.jdesktop.swingx.JXPanel();
        jXLabel2 = new org.jdesktop.swingx.JXLabel();
        lblRegistroCombatientes = new org.jdesktop.swingx.JXLabel();
        jXPanel8 = new org.jdesktop.swingx.JXPanel();
        BtnLimpiar = new org.jdesktop.swingx.JXButton();
        BtnEliminar = new org.jdesktop.swingx.JXButton();
        BtnActualizar = new org.jdesktop.swingx.JXButton();
        BtnBuscar = new org.jdesktop.swingx.JXButton();
        BtnGuardar = new org.jdesktop.swingx.JXButton();
        jXPanel10 = new org.jdesktop.swingx.JXPanel();
        CheckBoxHabilidadBooleana = new javax.swing.JCheckBox();
        jXPanel3 = new org.jdesktop.swingx.JXPanel();
        lblImageAvatarCombatiente = new javax.swing.JLabel();
        BtnSubirAvatar = new javax.swing.JButton();
        jXPanel4 = new org.jdesktop.swingx.JXPanel();
        jXPanel5 = new org.jdesktop.swingx.JXPanel();
        lblRegistroClaseCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroNombreCombatiente = new org.jdesktop.swingx.JXLabel();
        jXLabel3 = new org.jdesktop.swingx.JXLabel();
        TxtNombre = new org.jdesktop.swingx.JXTextField();
        lblRegistroIdCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroArmaCombatiente = new org.jdesktop.swingx.JXLabel();
        TxtArma = new org.jdesktop.swingx.JXTextField();
        TxtId = new org.jdesktop.swingx.JXTextField();
        ComboClaseSeleccionada = new org.jdesktop.swingx.JXComboBox();
        jXLabel6 = new org.jdesktop.swingx.JXLabel();
        jXLabel7 = new org.jdesktop.swingx.JXLabel();
        jXPanel6 = new org.jdesktop.swingx.JXPanel();
        lblRegistroPoderCombatiente = new org.jdesktop.swingx.JXLabel();
        TxtPoder = new org.jdesktop.swingx.JXTextField();
        TxtDefensa = new org.jdesktop.swingx.JXTextField();
        jXLabel4 = new org.jdesktop.swingx.JXLabel();
        jXLabel5 = new org.jdesktop.swingx.JXLabel();
        lblRegistroDefensaCombatiente = new org.jdesktop.swingx.JXLabel();
        TxtVida = new org.jdesktop.swingx.JXTextField();
        TxtFuerza = new org.jdesktop.swingx.JXTextField();
        jXLabel8 = new org.jdesktop.swingx.JXLabel();
        jXPanel7 = new org.jdesktop.swingx.JXPanel();
        lblRegistroHabilidadExtra1 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra4 = new org.jdesktop.swingx.JXTextField();
        lblRegistroHabilidadExtra4 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra3 = new org.jdesktop.swingx.JXTextField();
        lblRegistroHabilidadExtra3 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra1 = new org.jdesktop.swingx.JXTextField();
        lblRegistroHabilidadExtra2 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra2 = new org.jdesktop.swingx.JXTextField();
        jXPanel2 = new org.jdesktop.swingx.JXPanel();
        lblForjaDePersonajes = new org.jdesktop.swingx.JXLabel();
        jXLabel1 = new org.jdesktop.swingx.JXLabel();
        jXPanel1 = new org.jdesktop.swingx.JXPanel();
        jScrollPane2 = new javax.swing.JScrollPane();
        TableRegistroCombatientes = new org.jdesktop.swingx.JXTable();
        jXLabel9 = new org.jdesktop.swingx.JXLabel();
        ComboFiltroClase = new org.jdesktop.swingx.JXComboBox();
        lblTotalCombatientes = new org.jdesktop.swingx.JXLabel();

        setBackground(new java.awt.Color(242, 242, 0));
        setPreferredSize(new java.awt.Dimension(1481, 797));

        ScrollPaneFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoForjaDePersonajes.setBorder(null);
        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        PanelFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoForjaDePersonajes.setPreferredSize(new java.awt.Dimension(1480, 1000));

        PanelFondoTituloForjaDePersonajes.setBackground(new java.awt.Color(17, 25, 44));

        jXPanel11.setOpaque(false);

        jXPanel9.setOpaque(false);

        jXLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_primero.png"))); // NOI18N

        lblRegistroCombatientes.setForeground(new java.awt.Color(214, 222, 245));
        lblRegistroCombatientes.setText("Registro de Combatientes");
        lblRegistroCombatientes.setFont(new java.awt.Font("Sora", 1, 18)); // NOI18N

        javax.swing.GroupLayout jXPanel9Layout = new javax.swing.GroupLayout(jXPanel9);
        jXPanel9.setLayout(jXPanel9Layout);
        jXPanel9Layout.setHorizontalGroup(
            jXPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        jXPanel9Layout.setVerticalGroup(
            jXPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel9Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel9Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jXPanel8.setOpaque(false);

        BtnLimpiar.setBackground(new java.awt.Color(45, 51, 73));
        BtnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        BtnLimpiar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_limpiar.png"))); // NOI18N
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnEliminar.setBackground(new java.awt.Color(178, 13, 32));
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_borrar.png"))); // NOI18N
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnActualizar.setBackground(new java.awt.Color(242, 160, 0));
        BtnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        BtnActualizar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_actualizar.png"))); // NOI18N
        BtnActualizar.setText("Actualizar");
        BtnActualizar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnActualizarActionPerformed(evt);
            }
        });

        BtnBuscar.setBackground(new java.awt.Color(59, 45, 92));
        BtnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        BtnBuscar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_buscar.png"))); // NOI18N
        BtnBuscar.setText("Buscar");
        BtnBuscar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBuscarActionPerformed(evt);
            }
        });

        BtnGuardar.setBackground(new java.awt.Color(24, 190, 138));
        BtnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_guardar.png"))); // NOI18N
        BtnGuardar.setText("Guardar");
        BtnGuardar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGuardarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jXPanel8Layout = new javax.swing.GroupLayout(jXPanel8);
        jXPanel8.setLayout(jXPanel8Layout);
        jXPanel8Layout.setHorizontalGroup(
            jXPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel8Layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(57, 57, 57)
                .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(35, 35, 35)
                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(45, 45, 45)
                .addComponent(BtnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jXPanel8Layout.linkSize(javax.swing.SwingConstants.HORIZONTAL, new java.awt.Component[] {BtnActualizar, BtnBuscar, BtnEliminar, BtnGuardar, BtnLimpiar});

        jXPanel8Layout.setVerticalGroup(
            jXPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel8Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jXPanel8Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        jXPanel8Layout.linkSize(javax.swing.SwingConstants.VERTICAL, new java.awt.Component[] {BtnActualizar, BtnBuscar, BtnEliminar, BtnGuardar, BtnLimpiar});

        jXPanel10.setOpaque(false);

        CheckBoxHabilidadBooleana.setBackground(new java.awt.Color(7, 14, 32));
        CheckBoxHabilidadBooleana.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        CheckBoxHabilidadBooleana.setForeground(new java.awt.Color(145, 154, 169));
        CheckBoxHabilidadBooleana.setText("Habilidad boleana");

        jXPanel3.setOpaque(false);

        lblImageAvatarCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        lblImageAvatarCombatiente.setForeground(new java.awt.Color(214, 222, 245));
        lblImageAvatarCombatiente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImageAvatarCombatiente.setText("Sin imagen");

        BtnSubirAvatar.setBackground(new java.awt.Color(23, 31, 50));
        BtnSubirAvatar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnSubirAvatar.setForeground(new java.awt.Color(89, 161, 185));
        BtnSubirAvatar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/botones_pequenos_20X20/Image_icono_subir_imagen.png"))); // NOI18N
        BtnSubirAvatar.setText("Subir Avatar");

        javax.swing.GroupLayout jXPanel3Layout = new javax.swing.GroupLayout(jXPanel3);
        jXPanel3.setLayout(jXPanel3Layout);
        jXPanel3Layout.setHorizontalGroup(
            jXPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jXPanel3Layout.createSequentialGroup()
                        .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(BtnSubirAvatar, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jXPanel3Layout.setVerticalGroup(
            jXPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(BtnSubirAvatar, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(28, Short.MAX_VALUE))
        );

        jXPanel4.setOpaque(false);

        jXPanel5.setOpaque(false);

        lblRegistroClaseCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroClaseCombatiente.setText("Clase del Combatiente");
        lblRegistroClaseCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroNombreCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroNombreCombatiente.setText("Nombre");
        lblRegistroNombreCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel3.setForeground(new java.awt.Color(76, 151, 174));
        jXLabel3.setText("PER-000");
        jXLabel3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtNombre.setBackground(new java.awt.Color(7, 14, 32));
        TxtNombre.setForeground(new java.awt.Color(145, 154, 169));
        TxtNombre.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNombreActionPerformed(evt);
            }
        });

        lblRegistroIdCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroIdCombatiente.setText("ID de Personaje");
        lblRegistroIdCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroArmaCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroArmaCombatiente.setText("Arma");
        lblRegistroArmaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtArma.setBackground(new java.awt.Color(7, 14, 32));
        TxtArma.setForeground(new java.awt.Color(145, 154, 169));
        TxtArma.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtArma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtArmaActionPerformed(evt);
            }
        });

        TxtId.setBackground(new java.awt.Color(7, 14, 32));
        TxtId.setForeground(new java.awt.Color(145, 154, 169));
        TxtId.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtIdActionPerformed(evt);
            }
        });

        ComboClaseSeleccionada.setBackground(new java.awt.Color(7, 14, 32));

        jXLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_clase.png"))); // NOI18N

        jXLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_arrmas.png"))); // NOI18N

        javax.swing.GroupLayout jXPanel5Layout = new javax.swing.GroupLayout(jXPanel5);
        jXPanel5.setLayout(jXPanel5Layout);
        jXPanel5Layout.setHorizontalGroup(
            jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jXPanel5Layout.createSequentialGroup()
                        .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(TxtId, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(38, 38, 38)
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(34, 34, 34)
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ComboClaseSeleccionada, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel5Layout.createSequentialGroup()
                        .addComponent(jXLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(76, 76, 76)))
                .addGap(44, 44, 44)
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtArma, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel5Layout.createSequentialGroup()
                        .addComponent(jXLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jXPanel5Layout.setVerticalGroup(
            jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel5Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jXLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jXLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jXPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtId, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                    .addComponent(TxtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtArma, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(ComboClaseSeleccionada, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        jXPanel6.setOpaque(false);

        lblRegistroPoderCombatiente.setForeground(new java.awt.Color(76, 151, 174));
        lblRegistroPoderCombatiente.setText("Poder");
        lblRegistroPoderCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtPoder.setBackground(new java.awt.Color(7, 14, 32));
        TxtPoder.setForeground(new java.awt.Color(65, 156, 187));
        TxtPoder.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        TxtPoder.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtDefensa.setBackground(new java.awt.Color(7, 14, 32));
        TxtDefensa.setForeground(new java.awt.Color(145, 154, 169));
        TxtDefensa.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        TxtDefensa.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel4.setForeground(new java.awt.Color(62, 119, 110));
        jXLabel4.setText("Vida (HP)");
        jXLabel4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel5.setForeground(new java.awt.Color(199, 162, 107));
        jXLabel5.setText("Fuerza");
        jXLabel5.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroDefensaCombatiente.setForeground(new java.awt.Color(59, 45, 92));
        lblRegistroDefensaCombatiente.setText("Defensa");
        lblRegistroDefensaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtVida.setBackground(new java.awt.Color(7, 14, 32));
        TxtVida.setForeground(new java.awt.Color(62, 119, 110));
        TxtVida.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtFuerza.setBackground(new java.awt.Color(7, 14, 32));
        TxtFuerza.setForeground(new java.awt.Color(199, 162, 107));
        TxtFuerza.setHorizontalAlignment(javax.swing.JTextField.LEFT);
        TxtFuerza.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_20X20/Image_icono_vida_vacio.png"))); // NOI18N

        javax.swing.GroupLayout jXPanel6Layout = new javax.swing.GroupLayout(jXPanel6);
        jXPanel6.setLayout(jXPanel6Layout);
        jXPanel6Layout.setHorizontalGroup(
            jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtVida, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel6Layout.createSequentialGroup()
                        .addComponent(jXLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(3, 3, 3)
                        .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(37, 37, 37)
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, 251, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtPoder, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtDefensa, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7))
        );
        jXPanel6Layout.setVerticalGroup(
            jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel6Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(jXPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jXPanel6Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(TxtVida, javax.swing.GroupLayout.DEFAULT_SIZE, 37, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel6Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtFuerza, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jXPanel6Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtPoder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel6Layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(TxtDefensa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap())
        );

        jXPanel7.setOpaque(false);

        lblRegistroHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra1.setText("Habilidad especial  1");
        lblRegistroHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra4.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra4.setText("Habilidad especial  4");
        lblRegistroHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra3.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra3.setText("Habilidad especial  3");
        lblRegistroHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra1.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra2.setText("Habilidad especial  2");
        lblRegistroHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra2.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        javax.swing.GroupLayout jXPanel7Layout = new javax.swing.GroupLayout(jXPanel7);
        jXPanel7.setLayout(jXPanel7Layout);
        jXPanel7Layout.setHorizontalGroup(
            jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(36, 36, 36)
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, 252, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(35, 35, 35)
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, 249, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
        jXPanel7Layout.setVerticalGroup(
            jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel7Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jXPanel7Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.DEFAULT_SIZE, 36, Short.MAX_VALUE)
                    .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );

        javax.swing.GroupLayout jXPanel4Layout = new javax.swing.GroupLayout(jXPanel4);
        jXPanel4.setLayout(jXPanel4Layout);
        jXPanel4Layout.setHorizontalGroup(
            jXPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel4Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jXPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jXPanel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jXPanel7, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        jXPanel4Layout.setVerticalGroup(
            jXPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel4Layout.createSequentialGroup()
                .addContainerGap(25, Short.MAX_VALUE)
                .addComponent(jXPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jXPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jXPanel7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        javax.swing.GroupLayout jXPanel10Layout = new javax.swing.GroupLayout(jXPanel10);
        jXPanel10.setLayout(jXPanel10Layout);
        jXPanel10Layout.setHorizontalGroup(
            jXPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jXPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jXPanel10Layout.createSequentialGroup()
                        .addGap(18, 18, 18)
                        .addComponent(jXPanel4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jXPanel10Layout.createSequentialGroup()
                        .addGap(30, 30, 30)
                        .addComponent(CheckBoxHabilidadBooleana, javax.swing.GroupLayout.PREFERRED_SIZE, 1090, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jXPanel10Layout.setVerticalGroup(
            jXPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel10Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel10Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jXPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel10Layout.createSequentialGroup()
                        .addComponent(jXPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(CheckBoxHabilidadBooleana)))
                .addContainerGap())
        );

        javax.swing.GroupLayout jXPanel11Layout = new javax.swing.GroupLayout(jXPanel11);
        jXPanel11.setLayout(jXPanel11Layout);
        jXPanel11Layout.setHorizontalGroup(
            jXPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jXPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, 1440, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jXPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jXPanel8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(jXPanel11Layout.createSequentialGroup()
                            .addGap(14, 14, 14)
                            .addComponent(jXPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addContainerGap())
        );
        jXPanel11Layout.setVerticalGroup(
            jXPanel11Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel11Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXPanel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jXPanel10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jXPanel8, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout PanelFondoTituloForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoTituloForjaDePersonajes);
        PanelFondoTituloForjaDePersonajes.setLayout(PanelFondoTituloForjaDePersonajesLayout);
        PanelFondoTituloForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        PanelFondoTituloForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXPanel11, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        jXPanel2.setBackground(new java.awt.Color(17, 25, 44));

        lblForjaDePersonajes.setForeground(new java.awt.Color(76, 215, 213));
        lblForjaDePersonajes.setText("Forja de Personajes");
        lblForjaDePersonajes.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        jXLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/labels_40X40/Image_icono_espadass.png"))); // NOI18N

        javax.swing.GroupLayout jXPanel2Layout = new javax.swing.GroupLayout(jXPanel2);
        jXPanel2.setLayout(jXPanel2Layout);
        jXPanel2Layout.setHorizontalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addGap(56, 56, 56)
                .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jXPanel2Layout.setVerticalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jXLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(29, 29, 29))
        );

        jXPanel1.setBackground(new java.awt.Color(17, 25, 44));

        TableRegistroCombatientes.setBackground(new java.awt.Color(28, 36, 55));
        TableRegistroCombatientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Clase", "Vida", "Fuerza", "Poder", "Defensa", "Arma", "Habilidad"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TableRegistroCombatientes.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N
        jScrollPane2.setViewportView(TableRegistroCombatientes);
        if (TableRegistroCombatientes.getColumnModel().getColumnCount() > 0) {
            TableRegistroCombatientes.getColumnModel().getColumn(0).setMinWidth(85);
            TableRegistroCombatientes.getColumnModel().getColumn(0).setPreferredWidth(70);
            TableRegistroCombatientes.getColumnModel().getColumn(0).setMaxWidth(95);
            TableRegistroCombatientes.getColumnModel().getColumn(1).setMinWidth(230);
            TableRegistroCombatientes.getColumnModel().getColumn(1).setPreferredWidth(180);
            TableRegistroCombatientes.getColumnModel().getColumn(1).setMaxWidth(260);
            TableRegistroCombatientes.getColumnModel().getColumn(2).setMinWidth(160);
            TableRegistroCombatientes.getColumnModel().getColumn(2).setPreferredWidth(130);
            TableRegistroCombatientes.getColumnModel().getColumn(2).setMaxWidth(180);
            TableRegistroCombatientes.getColumnModel().getColumn(3).setMinWidth(65);
            TableRegistroCombatientes.getColumnModel().getColumn(3).setPreferredWidth(55);
            TableRegistroCombatientes.getColumnModel().getColumn(3).setMaxWidth(75);
            TableRegistroCombatientes.getColumnModel().getColumn(4).setMinWidth(75);
            TableRegistroCombatientes.getColumnModel().getColumn(4).setPreferredWidth(65);
            TableRegistroCombatientes.getColumnModel().getColumn(4).setMaxWidth(85);
            TableRegistroCombatientes.getColumnModel().getColumn(5).setMinWidth(75);
            TableRegistroCombatientes.getColumnModel().getColumn(5).setPreferredWidth(60);
            TableRegistroCombatientes.getColumnModel().getColumn(5).setMaxWidth(85);
            TableRegistroCombatientes.getColumnModel().getColumn(6).setMinWidth(85);
            TableRegistroCombatientes.getColumnModel().getColumn(6).setPreferredWidth(70);
            TableRegistroCombatientes.getColumnModel().getColumn(6).setMaxWidth(95);
            TableRegistroCombatientes.getColumnModel().getColumn(7).setMinWidth(330);
            TableRegistroCombatientes.getColumnModel().getColumn(7).setPreferredWidth(330);
            TableRegistroCombatientes.getColumnModel().getColumn(7).setMaxWidth(330);
            TableRegistroCombatientes.getColumnModel().getColumn(8).setMinWidth(330);
            TableRegistroCombatientes.getColumnModel().getColumn(8).setPreferredWidth(330);
            TableRegistroCombatientes.getColumnModel().getColumn(8).setMaxWidth(330);
        }

        jXLabel9.setForeground(new java.awt.Color(255, 255, 255));
        jXLabel9.setText("Filtrar por clase :");
        jXLabel9.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        ComboFiltroClase.setBackground(new java.awt.Color(7, 14, 32));
        ComboFiltroClase.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ComboFiltroClaseActionPerformed(evt);
            }
        });

        lblTotalCombatientes.setForeground(new java.awt.Color(76, 151, 174));
        lblTotalCombatientes.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalCombatientes.setText("Total : 45 combatientes");
        lblTotalCombatientes.setFont(new java.awt.Font("Sora", 0, 14)); // NOI18N

        javax.swing.GroupLayout jXPanel1Layout = new javax.swing.GroupLayout(jXPanel1);
        jXPanel1.setLayout(jXPanel1Layout);
        jXPanel1Layout.setHorizontalGroup(
            jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane2)
                    .addGroup(jXPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addComponent(jXLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(ComboFiltroClase, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lblTotalCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, 308, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jXPanel1Layout.setVerticalGroup(
            jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel1Layout.createSequentialGroup()
                .addGap(18, 18, 18)
                .addGroup(jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jXPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(ComboFiltroClase, javax.swing.GroupLayout.DEFAULT_SIZE, 35, Short.MAX_VALUE)
                        .addComponent(lblTotalCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jXLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 304, Short.MAX_VALUE)
                .addContainerGap())
        );

        javax.swing.GroupLayout PanelFondoForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoForjaDePersonajes);
        PanelFondoForjaDePersonajes.setLayout(PanelFondoForjaDePersonajesLayout);
        PanelFondoForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jXPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addGroup(PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jXPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        PanelFondoForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jXPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, 1500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 982, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    public void diagnosticarAnchos() {
    System.out.println("=== DIAGNOSTICO HORIZONTAL FORJA ===");

    System.out.println("Panel principal: " + getSize().width);
    System.out.println("ScrollPane: " + ScrollPaneFondoForjaDePersonajes.getWidth());
    System.out.println("Viewport: " + ScrollPaneFondoForjaDePersonajes.getViewport().getWidth());

    System.out.println("Panel fondo: " + PanelFondoForjaDePersonajes.getWidth());
    System.out.println("Panel título: " + PanelFondoTituloForjaDePersonajes.getWidth());

    System.out.println("jXPanel3: " + jXPanel3.getWidth());
    System.out.println("jXPanel4: " + jXPanel4.getWidth());
    System.out.println("jXPanel8: " + jXPanel8.getWidth());

    System.out.println("====================================");
}
    
    private void TxtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtIdActionPerformed

    private void TxtArmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtArmaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtArmaActionPerformed

    private void TxtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNombreActionPerformed

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void BtnActualizarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnActualizarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnActualizarActionPerformed

    private void ComboFiltroClaseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ComboFiltroClaseActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_ComboFiltroClaseActionPerformed

    private void BtnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBuscarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnBuscarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.jdesktop.swingx.JXButton BtnActualizar;
    private org.jdesktop.swingx.JXButton BtnBuscar;
    private org.jdesktop.swingx.JXButton BtnEliminar;
    private org.jdesktop.swingx.JXButton BtnGuardar;
    private org.jdesktop.swingx.JXButton BtnLimpiar;
    private javax.swing.JButton BtnSubirAvatar;
    private javax.swing.JCheckBox CheckBoxHabilidadBooleana;
    private org.jdesktop.swingx.JXComboBox ComboClaseSeleccionada;
    private org.jdesktop.swingx.JXComboBox ComboFiltroClase;
    private javax.swing.JPanel PanelFondoForjaDePersonajes;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloForjaDePersonajes;
    private javax.swing.JScrollPane ScrollPaneFondoForjaDePersonajes;
    private org.jdesktop.swingx.JXTable TableRegistroCombatientes;
    private org.jdesktop.swingx.JXTextField TxtArma;
    private org.jdesktop.swingx.JXTextField TxtDefensa;
    private org.jdesktop.swingx.JXTextField TxtFuerza;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra1;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra2;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra3;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra4;
    private org.jdesktop.swingx.JXTextField TxtId;
    private org.jdesktop.swingx.JXTextField TxtNombre;
    private org.jdesktop.swingx.JXTextField TxtPoder;
    private org.jdesktop.swingx.JXTextField TxtVida;
    private javax.swing.JScrollPane jScrollPane2;
    private org.jdesktop.swingx.JXLabel jXLabel1;
    private org.jdesktop.swingx.JXLabel jXLabel2;
    private org.jdesktop.swingx.JXLabel jXLabel3;
    private org.jdesktop.swingx.JXLabel jXLabel4;
    private org.jdesktop.swingx.JXLabel jXLabel5;
    private org.jdesktop.swingx.JXLabel jXLabel6;
    private org.jdesktop.swingx.JXLabel jXLabel7;
    private org.jdesktop.swingx.JXLabel jXLabel8;
    private org.jdesktop.swingx.JXLabel jXLabel9;
    private org.jdesktop.swingx.JXPanel jXPanel1;
    private org.jdesktop.swingx.JXPanel jXPanel10;
    private org.jdesktop.swingx.JXPanel jXPanel11;
    private org.jdesktop.swingx.JXPanel jXPanel2;
    private org.jdesktop.swingx.JXPanel jXPanel3;
    private org.jdesktop.swingx.JXPanel jXPanel4;
    private org.jdesktop.swingx.JXPanel jXPanel5;
    private org.jdesktop.swingx.JXPanel jXPanel6;
    private org.jdesktop.swingx.JXPanel jXPanel7;
    private org.jdesktop.swingx.JXPanel jXPanel8;
    private org.jdesktop.swingx.JXPanel jXPanel9;
    private org.jdesktop.swingx.JXLabel lblForjaDePersonajes;
    private javax.swing.JLabel lblImageAvatarCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroArmaCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroClaseCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroCombatientes;
    private org.jdesktop.swingx.JXLabel lblRegistroDefensaCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroHabilidadExtra1;
    private org.jdesktop.swingx.JXLabel lblRegistroHabilidadExtra2;
    private org.jdesktop.swingx.JXLabel lblRegistroHabilidadExtra3;
    private org.jdesktop.swingx.JXLabel lblRegistroHabilidadExtra4;
    private org.jdesktop.swingx.JXLabel lblRegistroIdCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroNombreCombatiente;
    private org.jdesktop.swingx.JXLabel lblRegistroPoderCombatiente;
    private org.jdesktop.swingx.JXLabel lblTotalCombatientes;
    // End of variables declaration//GEN-END:variables

    public JXButton getBtnActualizar() {
        return BtnActualizar;
    }

    public JXButton getBtnEliminar() {
        return BtnEliminar;
    }

    public JXButton getBtnGuardar() {
        return BtnGuardar;
    }

    public JXButton getBtnLimpiar() {
        return BtnLimpiar;
    }

    public JButton getBtnSubirAvatar() {
        return BtnSubirAvatar;
    }

    public JCheckBox getCheckBoxHabilidadBooleana() {
        return CheckBoxHabilidadBooleana;
    }

    public JXComboBox getComboClaseSeleccionada() {
        return ComboClaseSeleccionada;
    }

    public JXButton getBtnBuscar() {
        return BtnBuscar;
    }
    
    public void actualizarTotalCombatientes(int nCombatientes){
        lblTotalCombatientes.setText("Total : " + nCombatientes + " combatientes");
    }
    

    public String obtenerIdCapturado() {
        return TxtId.getText();
    }

    public String obtenerClaseSeleccionada() {
        return (String) getComboClaseSeleccionada().getSelectedItem();
    }

    public String obtenerNombreCapturado() {
        return TxtNombre.getText();
    }

    public int obtenerVidaCapturada() {
        return Integer.parseInt(TxtVida.getText());
    }

    public int obtenerFuerzaCapturada() {
        return Integer.parseInt(TxtFuerza.getText());
    }

    public int obtenerPoderCapturado() {
        return Integer.parseInt(TxtPoder.getText());
    }

    public int obtenerDefensaCapturada() {
        return Integer.parseInt(TxtDefensa.getText());
    }

    public String obtenerArmaCapturada() {
        return TxtArma.getText();
    }

    public List<String> obtenerHabilidadesExtra() {

        List<String> habilidades = new ArrayList<>(
                List.of("Vacio", "Vacio", "Vacio", "Vacio")
        );

        if (TxtHabilidadExtra1.isVisible()) {
            habilidades.set(0, TxtHabilidadExtra1.getText());
        }

        if (TxtHabilidadExtra2.isVisible()) {
            habilidades.set(1, TxtHabilidadExtra2.getText());
        }

        if (TxtHabilidadExtra3.isVisible()) {
            habilidades.set(2, TxtHabilidadExtra3.getText());
        }

        if (TxtHabilidadExtra4.isVisible()) {
            habilidades.set(3, TxtHabilidadExtra4.getText());
        }

        return habilidades;
    }

    public boolean obtenerHabilidadBooleana() {
        return getCheckBoxHabilidadBooleana().isSelected();
    }

    private String obtenerClaveAtributo(String clase, int indice) {

        switch (clase) {

            case "Arquero":
                return new String[]{"rango", "municion"}[indice];

            case "Barbaro":
                return new String[]{"estamina", "resistencia", "armaAdicional"}[indice];

            case "Bardo":
                return new String[]{"inspiracion"}[indice];

            case "Caballero":
                return new String[]{"armadura", "resistencia", "criaturaApoyo"}[indice];

            case "Golem":
                return new String[]{"resistencia", "elemento"}[indice];

            case "Ninfa":
                return new String[]{"elemento", "nivelSeduccion", "experiencia"}[indice];

            case "Orco":
                return new String[]{"colmillos", "tamano", "color", "aditamento"}[indice];

            case "Polinene":
                return new String[]{"cantidadPolimonedas", "inteligencia"}[indice];

            case "Saiyan":
                return new String[]{"celulasZ", "zenkai", "ki"}[indice];

            case "Stand":
                return new String[]{"rango", "tipo", "frase", "usuario"}[indice];

            default:
                throw new IllegalArgumentException("Clase desconocida: " + clase);
        }
    }

    private boolean esAtributoNumerico(String atributo) {
        return RangoEstadistica.buscarPorNombre(atributo) != null;
    }

    private void configurarTablaCombatientes() {
        TableRegistroCombatientes.putClientProperty(
                JXTable.USE_DTCR_COLORMEMORY_HACK,
                Boolean.FALSE
        );

        // Colores generales
        Color colorFondo = new Color(7, 14, 32);
        Color colorSeleccion = new Color(28, 45, 65);
        Color colorTexto = Color.WHITE;

        // Fuente general
        TableRegistroCombatientes.setFont(
                new Font("Sora", Font.PLAIN, 12)
        );

        // Apariencia de las filas
        TableRegistroCombatientes.setBackground(colorFondo);
        TableRegistroCombatientes.setForeground(colorTexto);

        TableRegistroCombatientes.setSelectionBackground(colorSeleccion);
        TableRegistroCombatientes.setSelectionForeground(colorTexto);

        TableRegistroCombatientes.setRowHeight(32);

        // Selección de filas completas
        TableRegistroCombatientes.setRowSelectionAllowed(true);
        TableRegistroCombatientes.setColumnSelectionAllowed(false);
        TableRegistroCombatientes.setCellSelectionEnabled(false);

        // Evitar redistribución automática de anchos
        TableRegistroCombatientes.setAutoResizeMode(
                JTable.AUTO_RESIZE_OFF
        );

        // Sin cuadrícula
        TableRegistroCombatientes.setShowGrid(false);
        TableRegistroCombatientes.setIntercellSpacing(
                new java.awt.Dimension(0, 0)
        );

        // Encabezado
        TableRegistroCombatientes.getTableHeader().setFont(
                new Font("Sora", Font.BOLD, 12)
        );

        TableRegistroCombatientes.getTableHeader().setBackground(
                new Color(28, 36, 55)
        );

        TableRegistroCombatientes.getTableHeader().setForeground(
                new Color(214, 222, 245)
        );

        TableRegistroCombatientes.getTableHeader().setReorderingAllowed(false);

        int[] alineaciones = {
            SwingConstants.CENTER, // ID
            SwingConstants.LEFT, // Nombre
            SwingConstants.LEFT, // Clase
            SwingConstants.CENTER, // Vida
            SwingConstants.CENTER, // Fuerza
            SwingConstants.CENTER, // Poder
            SwingConstants.CENTER, // Defensa
            SwingConstants.LEFT, // Arma
            SwingConstants.LEFT // Habilidad
        };

        for (int i = 0; i < alineaciones.length; i++) {

            TableRegistroCombatientes
                    .getColumnModel()
                    .getColumn(i)
                    .setCellRenderer(
                            new RenderizadorTablaCombatientes(
                                    i,
                                    alineaciones[i]
                            )
                    );
        }

    }

    private void configurarComboClases(JXComboBox combo) {

        combo.setRenderer(new RenderizadorComboClase());

        combo.addHighlighter(new HighlighterColorClase());

        combo.setUseHighlightersForCurrentValue(true);
    }

    public JXComboBox getComboFiltroClase() {
        return ComboFiltroClase;
    }

    public String obtenerClaseFiltroSeleccionada() {
        return (String) getComboFiltroClase().getSelectedItem();
    }

    public JScrollPane getScrollPaneFondoForjaDePersonajes() {
        return ScrollPaneFondoForjaDePersonajes;
    }
    
    
}
