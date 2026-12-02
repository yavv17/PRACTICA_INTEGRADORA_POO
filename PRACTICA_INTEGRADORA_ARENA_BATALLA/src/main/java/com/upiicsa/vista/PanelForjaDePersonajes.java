package com.upiicsa.vista;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.upiicsa.modelo.ClaseCombatiente;
import com.upiicsa.modelo.PersonajeBase;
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
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import org.jdesktop.swingx.JXButton;
import utilidades.ImagenUtilidades;

public final class PanelForjaDePersonajes extends javax.swing.JPanel {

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
        llenarComboClases();

        actualizarElementosClase();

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
        ComboClaseSelecionada.addActionListener(actionListener);
        BtnBuscar.addActionListener(actionListener);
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
        ComboClaseSelecionada.setSelectedIndex(0);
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

    public void llenarComboClases() {
        ComboClaseSelecionada.removeAllItems();
        for (ClaseCombatiente clase : ClaseCombatiente.values()) {
            ComboClaseSelecionada.addItem(clase.getNombre());
        }
    }

    public void actualizarElementosClase() {
        if (ComboClaseSelecionada.getSelectedItem() == null) {
            return;
        }

        String claseSeleccionada = ComboClaseSelecionada.getSelectedItem().toString();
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

        ComboClaseSelecionada.setSelectedItem(personaje.getTipoClase());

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
        lblForjaDePersonajes = new org.jdesktop.swingx.JXLabel();
        jPanel1 = new javax.swing.JPanel();
        lblRegistroCombatientes = new org.jdesktop.swingx.JXLabel();
        jLabel2 = new javax.swing.JLabel();
        BtnSubirAvatar = new javax.swing.JButton();
        lblRegistroClaseCombatiente = new org.jdesktop.swingx.JXLabel();
        jXLabel3 = new org.jdesktop.swingx.JXLabel();
        TxtId = new org.jdesktop.swingx.JXTextField();
        jLabel3 = new javax.swing.JLabel();
        jXLabel4 = new org.jdesktop.swingx.JXLabel();
        TxtVida = new org.jdesktop.swingx.JXTextField();
        lblRegistroIdCombatiente = new org.jdesktop.swingx.JXLabel();
        TxtArma = new org.jdesktop.swingx.JXTextField();
        jXLabel6 = new org.jdesktop.swingx.JXLabel();
        TxtDefensa = new org.jdesktop.swingx.JXTextField();
        lblRegistroPoderCombatiente = new org.jdesktop.swingx.JXLabel();
        TxtFuerza = new org.jdesktop.swingx.JXTextField();
        lblRegistroNombreCombatiente = new org.jdesktop.swingx.JXLabel();
        lblIconoClase = new javax.swing.JLabel();
        lblImageAvatarCombatiente = new javax.swing.JLabel();
        ComboClaseSelecionada = new javax.swing.JComboBox<>();
        lblRegistroArmaCombatiente = new org.jdesktop.swingx.JXLabel();
        lblIconoArma = new javax.swing.JLabel();
        TxtNombre = new org.jdesktop.swingx.JXTextField();
        TxtPoder = new org.jdesktop.swingx.JXTextField();
        lblRegistroDefensaCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroHabilidadExtra1 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra4 = new javax.swing.JTextField();
        lblRegistroHabilidadExtra3 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra1 = new javax.swing.JTextField();
        lblRegistroHabilidadExtra2 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra2 = new javax.swing.JTextField();
        lblRegistroHabilidadExtra4 = new org.jdesktop.swingx.JXLabel();
        TxtHabilidadExtra3 = new javax.swing.JTextField();
        CheckBoxHabilidadBooleana = new javax.swing.JCheckBox();
        BtnGuardar = new org.jdesktop.swingx.JXButton();
        BtnActualizar = new org.jdesktop.swingx.JXButton();
        BtnEliminar = new org.jdesktop.swingx.JXButton();
        BtnLimpiar = new org.jdesktop.swingx.JXButton();
        BtnBuscar = new org.jdesktop.swingx.JXButton();
        jLabel6 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableRegistroCombatientes = new javax.swing.JTable();

        setPreferredSize(new java.awt.Dimension(1481, 797));

        ScrollPaneFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoForjaDePersonajes.setBorder(null);
        ScrollPaneFondoForjaDePersonajes.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoForjaDePersonajes.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        PanelFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoForjaDePersonajes.setPreferredSize(new java.awt.Dimension(1450, 1000));

        PanelFondoTituloForjaDePersonajes.setBackground(new java.awt.Color(19, 27, 46));

        lblForjaDePersonajes.setForeground(new java.awt.Color(76, 215, 213));
        lblForjaDePersonajes.setText("Forja de personajes");
        lblForjaDePersonajes.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        jPanel1.setBackground(new java.awt.Color(18, 26, 45));

        lblRegistroCombatientes.setForeground(new java.awt.Color(214, 222, 245));
        lblRegistroCombatientes.setText("Registro de Combatiente");
        lblRegistroCombatientes.setFont(new java.awt.Font("Sora", 1, 18)); // NOI18N

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Image_icono_primero.png"))); // NOI18N
        jLabel2.setText("jLabel2");

        BtnSubirAvatar.setBackground(new java.awt.Color(23, 31, 50));
        BtnSubirAvatar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnSubirAvatar.setForeground(new java.awt.Color(89, 161, 185));
        BtnSubirAvatar.setText("Subir avatar");
        BtnSubirAvatar.setFocusPainted(false);
        BtnSubirAvatar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnSubirAvatarActionPerformed(evt);
            }
        });

        lblRegistroClaseCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroClaseCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroClaseCombatiente.setText("Clase del Combatiente");
        lblRegistroClaseCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel3.setBackground(new java.awt.Color(145, 154, 169));
        jXLabel3.setForeground(new java.awt.Color(76, 151, 174));
        jXLabel3.setText("PER -000");
        jXLabel3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtId.setBackground(new java.awt.Color(7, 14, 32));
        TxtId.setForeground(new java.awt.Color(145, 154, 169));
        TxtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtIdActionPerformed(evt);
            }
        });

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Image_icono_vidav.png"))); // NOI18N
        jLabel3.setText("jLabel3");

        jXLabel4.setBackground(new java.awt.Color(145, 154, 169));
        jXLabel4.setForeground(new java.awt.Color(62, 119, 110));
        jXLabel4.setText("Vida (HP)");
        jXLabel4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtVida.setBackground(new java.awt.Color(7, 14, 32));
        TxtVida.setForeground(new java.awt.Color(62, 119, 110));
        TxtVida.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtVidaActionPerformed(evt);
            }
        });

        lblRegistroIdCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroIdCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroIdCombatiente.setText("ID de Personaje");
        lblRegistroIdCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtArma.setBackground(new java.awt.Color(7, 14, 32));
        TxtArma.setForeground(new java.awt.Color(145, 154, 169));
        TxtArma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtArmaActionPerformed(evt);
            }
        });

        jXLabel6.setBackground(new java.awt.Color(145, 154, 169));
        jXLabel6.setForeground(new java.awt.Color(199, 162, 107));
        jXLabel6.setText("Fuerza");
        jXLabel6.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtDefensa.setBackground(new java.awt.Color(7, 14, 32));
        TxtDefensa.setForeground(new java.awt.Color(145, 154, 169));
        TxtDefensa.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtDefensaActionPerformed(evt);
            }
        });

        lblRegistroPoderCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroPoderCombatiente.setForeground(new java.awt.Color(65, 156, 187));
        lblRegistroPoderCombatiente.setText("Poder");
        lblRegistroPoderCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtFuerza.setBackground(new java.awt.Color(7, 14, 32));
        TxtFuerza.setForeground(new java.awt.Color(199, 162, 107));
        TxtFuerza.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtFuerzaActionPerformed(evt);
            }
        });

        lblRegistroNombreCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroNombreCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroNombreCombatiente.setText("Nombre");
        lblRegistroNombreCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblIconoClase.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Image_icono_clase.png"))); // NOI18N

        lblImageAvatarCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        lblImageAvatarCombatiente.setForeground(new java.awt.Color(214, 222, 245));
        lblImageAvatarCombatiente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImageAvatarCombatiente.setText("Sin imagen");

        ComboClaseSelecionada.setBackground(new java.awt.Color(7, 14, 32));
        ComboClaseSelecionada.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        ComboClaseSelecionada.setForeground(new java.awt.Color(145, 154, 169));
        ComboClaseSelecionada.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        lblRegistroArmaCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroArmaCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroArmaCombatiente.setText("Arma");
        lblRegistroArmaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblIconoArma.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Image_icono_arrmas.png"))); // NOI18N
        lblIconoArma.setText("jLabel5");

        TxtNombre.setBackground(new java.awt.Color(7, 14, 32));
        TxtNombre.setForeground(new java.awt.Color(145, 154, 169));
        TxtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNombreActionPerformed(evt);
            }
        });

        TxtPoder.setBackground(new java.awt.Color(7, 14, 32));
        TxtPoder.setForeground(new java.awt.Color(65, 156, 187));
        TxtPoder.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtPoderActionPerformed(evt);
            }
        });

        lblRegistroDefensaCombatiente.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroDefensaCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroDefensaCombatiente.setText("Defensa");
        lblRegistroDefensaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra1.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra1.setText("Habilidad especial  1");
        lblRegistroHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra4.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtHabilidadExtra4ActionPerformed(evt);
            }
        });

        lblRegistroHabilidadExtra3.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra3.setText("Habilidad especial  3");
        lblRegistroHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra1.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtHabilidadExtra1ActionPerformed(evt);
            }
        });

        lblRegistroHabilidadExtra2.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra2.setText("Habilidad especial  2");
        lblRegistroHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra2.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtHabilidadExtra2ActionPerformed(evt);
            }
        });

        lblRegistroHabilidadExtra4.setBackground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra4.setText("Habilidad especial  4");
        lblRegistroHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra3.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtHabilidadExtra3ActionPerformed(evt);
            }
        });

        CheckBoxHabilidadBooleana.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        CheckBoxHabilidadBooleana.setForeground(new java.awt.Color(145, 154, 169));
        CheckBoxHabilidadBooleana.setText("habilidad boleana");
        CheckBoxHabilidadBooleana.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                CheckBoxHabilidadBooleanaActionPerformed(evt);
            }
        });

        BtnGuardar.setBackground(new java.awt.Color(24, 190, 138));
        BtnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setText("Guardar");
        BtnGuardar.setBorderPainted(false);
        BtnGuardar.setFocusPainted(false);
        BtnGuardar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGuardarActionPerformed(evt);
            }
        });

        BtnActualizar.setBackground(new java.awt.Color(242, 160, 0));
        BtnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        BtnActualizar.setText("Actualizar");
        BtnActualizar.setBorderPainted(false);
        BtnActualizar.setFocusPainted(false);
        BtnActualizar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnEliminar.setBackground(new java.awt.Color(178, 13, 32));
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setBorderPainted(false);
        BtnEliminar.setFocusPainted(false);
        BtnEliminar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnLimpiar.setBackground(new java.awt.Color(45, 51, 73));
        BtnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setBorderPainted(false);
        BtnLimpiar.setFocusPainted(false);
        BtnLimpiar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnLimpiarActionPerformed(evt);
            }
        });

        BtnBuscar.setBackground(new java.awt.Color(59, 45, 92));
        BtnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        BtnBuscar.setText("Buscar");
        BtnBuscar.setBorderPainted(false);
        BtnBuscar.setFocusPainted(false);
        BtnBuscar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(63, 63, 63)
                        .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(90, 90, 90)
                                .addComponent(BtnSubirAvatar))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 39, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(23, 23, 23)
                                .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 37, Short.MAX_VALUE)
                                .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(73, 73, 73)
                                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(51, 51, 51)
                                .addComponent(BtnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(23, 23, 23))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(jPanel1Layout.createSequentialGroup()
                                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                                .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addComponent(TxtId, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(82, 82, 82)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jXLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(TxtVida, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(82, 82, 82)
                                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(TxtFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                .addGap(61, 61, 61)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(lblIconoClase)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 162, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(ComboClaseSelecionada, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtPoder, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(66, 66, 66)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtDefensa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtArma, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(lblIconoArma, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, 143, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(0, 0, Short.MAX_VALUE))
                            .addComponent(CheckBoxHabilidadBooleana, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addContainerGap())
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(12, 12, 12)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2))
                        .addGap(32, 32, 32)
                        .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 241, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(84, 84, 84)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIconoClase)
                            .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblIconoArma)))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboClaseSelecionada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(26, 26, 26)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel3)
                            .addComponent(jXLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtVida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtDefensa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtPoder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(34, 34, 34)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnSubirAvatar)
                    .addComponent(CheckBoxHabilidadBooleana))
                .addGap(18, 33, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnLimpiar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jLabel6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/iconos/Image_icono_espadass.png"))); // NOI18N
        jLabel6.setText("jLabel6");

        javax.swing.GroupLayout PanelFondoTituloForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoTituloForjaDePersonajes);
        PanelFondoTituloForjaDePersonajes.setLayout(PanelFondoTituloForjaDePersonajesLayout);
        PanelFondoTituloForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 55, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, 268, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(58, Short.MAX_VALUE))
        );
        PanelFondoTituloForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel6))
                .addGap(18, 18, 18)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(17, Short.MAX_VALUE))
        );

        jPanel2.setBackground(new java.awt.Color(19, 27, 46));

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 496, Short.MAX_VALUE)
        );

        jScrollPane1.setBackground(new java.awt.Color(19, 27, 46));
        jScrollPane1.setForeground(new java.awt.Color(19, 27, 46));

        TableRegistroCombatientes.setBackground(new java.awt.Color(19, 27, 46));
        TableRegistroCombatientes.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TableRegistroCombatientes.setForeground(new java.awt.Color(255, 255, 255));
        TableRegistroCombatientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nombre", "Clase", "Vida", "Fuerza", "Poder", "Defensa", "Habilidad"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, true, false, false
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        TableRegistroCombatientes.setGridColor(new java.awt.Color(19, 27, 46));
        jScrollPane1.setViewportView(TableRegistroCombatientes);

        javax.swing.GroupLayout PanelFondoForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoForjaDePersonajes);
        PanelFondoForjaDePersonajes.setLayout(PanelFondoForjaDePersonajesLayout);
        PanelFondoForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 1470, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
        PanelFondoForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 262, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(136, 136, 136)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 1481, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, 806, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void BtnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnGuardarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnGuardarActionPerformed

    private void BtnSubirAvatarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnSubirAvatarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnSubirAvatarActionPerformed

    private void TxtIdActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtIdActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtIdActionPerformed

    private void TxtVidaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtVidaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtVidaActionPerformed

    private void TxtArmaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtArmaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtArmaActionPerformed

    private void TxtDefensaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtDefensaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtDefensaActionPerformed

    private void TxtFuerzaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtFuerzaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtFuerzaActionPerformed

    private void TxtNombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtNombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtNombreActionPerformed

    private void TxtPoderActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtPoderActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtPoderActionPerformed

    private void TxtHabilidadExtra4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtHabilidadExtra4ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtHabilidadExtra4ActionPerformed

    private void TxtHabilidadExtra1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtHabilidadExtra1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtHabilidadExtra1ActionPerformed

    private void TxtHabilidadExtra2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtHabilidadExtra2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtHabilidadExtra2ActionPerformed

    private void TxtHabilidadExtra3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_TxtHabilidadExtra3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_TxtHabilidadExtra3ActionPerformed

    private void BtnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnLimpiarActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_BtnLimpiarActionPerformed

    private void CheckBoxHabilidadBooleanaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_CheckBoxHabilidadBooleanaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_CheckBoxHabilidadBooleanaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private org.jdesktop.swingx.JXButton BtnActualizar;
    private org.jdesktop.swingx.JXButton BtnBuscar;
    private org.jdesktop.swingx.JXButton BtnEliminar;
    private org.jdesktop.swingx.JXButton BtnGuardar;
    private org.jdesktop.swingx.JXButton BtnLimpiar;
    private javax.swing.JButton BtnSubirAvatar;
    private javax.swing.JCheckBox CheckBoxHabilidadBooleana;
    private javax.swing.JComboBox<String> ComboClaseSelecionada;
    private javax.swing.JPanel PanelFondoForjaDePersonajes;
    private org.jdesktop.swingx.JXPanel PanelFondoTituloForjaDePersonajes;
    private javax.swing.JScrollPane ScrollPaneFondoForjaDePersonajes;
    private javax.swing.JTable TableRegistroCombatientes;
    private org.jdesktop.swingx.JXTextField TxtArma;
    private org.jdesktop.swingx.JXTextField TxtDefensa;
    private org.jdesktop.swingx.JXTextField TxtFuerza;
    private javax.swing.JTextField TxtHabilidadExtra1;
    private javax.swing.JTextField TxtHabilidadExtra2;
    private javax.swing.JTextField TxtHabilidadExtra3;
    private javax.swing.JTextField TxtHabilidadExtra4;
    private org.jdesktop.swingx.JXTextField TxtId;
    private org.jdesktop.swingx.JXTextField TxtNombre;
    private org.jdesktop.swingx.JXTextField TxtPoder;
    private org.jdesktop.swingx.JXTextField TxtVida;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private org.jdesktop.swingx.JXLabel jXLabel3;
    private org.jdesktop.swingx.JXLabel jXLabel4;
    private org.jdesktop.swingx.JXLabel jXLabel6;
    private org.jdesktop.swingx.JXLabel lblForjaDePersonajes;
    private javax.swing.JLabel lblIconoArma;
    private javax.swing.JLabel lblIconoClase;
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

    public JComboBox<String> getComboClaseSelecionada() {
        return ComboClaseSelecionada;
    }

    public JXButton getBtnBuscar() {
        return BtnBuscar;
    }

    public String obtenerIdCapturado() {
        return TxtId.getText();
    }

    public String obtenerClaseSeleccionada() {
        return (String) getComboClaseSelecionada().getSelectedItem();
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
        try {
            RangoEstadistica.valueOf(
                    atributo.toUpperCase()
                            .replace(" ", "_")
                            .replace("Ó", "O")
                            .replace("Í", "I")
                            .replace("É", "E")
                            .replace("Á", "A")
                            .replace("Ú", "U")
            );

            return true;
        } catch (IllegalArgumentException ex) {
            return false;
        }
    }

}
