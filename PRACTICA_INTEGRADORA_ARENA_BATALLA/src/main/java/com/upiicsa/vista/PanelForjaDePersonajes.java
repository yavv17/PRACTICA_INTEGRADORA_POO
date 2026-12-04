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
import com.upiicsa.utilidades.ImagenUtilidades;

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
        jXPanel3 = new org.jdesktop.swingx.JXPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        TableRegistroCombatientes = new javax.swing.JTable();
        PanelFondoTituloForjaDePersonajes = new org.jdesktop.swingx.JXPanel();
        lblRegistroCombatientes = new org.jdesktop.swingx.JXLabel();
        lblImageAvatarCombatiente = new javax.swing.JLabel();
        BtnSubirAvatar = new javax.swing.JButton();
        jXLabel3 = new org.jdesktop.swingx.JXLabel();
        lblRegistroIdCombatiente = new org.jdesktop.swingx.JXLabel();
        jXLabel5 = new org.jdesktop.swingx.JXLabel();
        jXLabel4 = new org.jdesktop.swingx.JXLabel();
        lblRegistroArmaCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroPoderCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroClaseCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroDefensaCombatiente = new org.jdesktop.swingx.JXLabel();
        lblRegistroHabilidadExtra1 = new org.jdesktop.swingx.JXLabel();
        lblRegistroHabilidadExtra3 = new org.jdesktop.swingx.JXLabel();
        lblRegistroHabilidadExtra2 = new org.jdesktop.swingx.JXLabel();
        lblRegistroHabilidadExtra4 = new org.jdesktop.swingx.JXLabel();
        TxtId = new org.jdesktop.swingx.JXTextField();
        TxtArma = new org.jdesktop.swingx.JXTextField();
        TxtNombre = new org.jdesktop.swingx.JXTextField();
        TxtFuerza = new org.jdesktop.swingx.JXTextField();
        TxtVida = new org.jdesktop.swingx.JXTextField();
        TxtPoder = new org.jdesktop.swingx.JXTextField();
        TxtHabilidadExtra1 = new org.jdesktop.swingx.JXTextField();
        TxtHabilidadExtra2 = new org.jdesktop.swingx.JXTextField();
        TxtDefensa = new org.jdesktop.swingx.JXTextField();
        TxtHabilidadExtra3 = new org.jdesktop.swingx.JXTextField();
        TxtHabilidadExtra4 = new org.jdesktop.swingx.JXTextField();
        lblRegistroNombreCombatiente = new org.jdesktop.swingx.JXLabel();
        BtnGuardar = new org.jdesktop.swingx.JXButton();
        BtnBuscar = new org.jdesktop.swingx.JXButton();
        BtnActualizar = new org.jdesktop.swingx.JXButton();
        BtnEliminar = new org.jdesktop.swingx.JXButton();
        BtnLimpiar = new org.jdesktop.swingx.JXButton();
        ComboClaseSelecionada = new javax.swing.JComboBox<>();
        CheckBoxHabilidadBooleana = new javax.swing.JCheckBox();
        jXPanel2 = new org.jdesktop.swingx.JXPanel();
        lblForjaDePersonajes = new org.jdesktop.swingx.JXLabel();

        setBackground(new java.awt.Color(242, 242, 0));
        setPreferredSize(new java.awt.Dimension(1481, 797));

        ScrollPaneFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        ScrollPaneFondoForjaDePersonajes.setBorder(null);
        ScrollPaneFondoForjaDePersonajes.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        ScrollPaneFondoForjaDePersonajes.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_ALWAYS);
        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        PanelFondoForjaDePersonajes.setBackground(new java.awt.Color(7, 15, 34));
        PanelFondoForjaDePersonajes.setPreferredSize(new java.awt.Dimension(1450, 1000));

        jXPanel3.setBackground(new java.awt.Color(19, 27, 46));

        jScrollPane1.setPreferredSize(new java.awt.Dimension(64, 22));

        TableRegistroCombatientes.setBackground(new java.awt.Color(17, 25, 44));
        TableRegistroCombatientes.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TableRegistroCombatientes.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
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
        jScrollPane1.setViewportView(TableRegistroCombatientes);

        javax.swing.GroupLayout jXPanel3Layout = new javax.swing.GroupLayout(jXPanel3);
        jXPanel3.setLayout(jXPanel3Layout);
        jXPanel3Layout.setHorizontalGroup(
            jXPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jXPanel3Layout.setVerticalGroup(
            jXPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(167, Short.MAX_VALUE))
        );

        PanelFondoTituloForjaDePersonajes.setBackground(new java.awt.Color(17, 25, 44));

        lblRegistroCombatientes.setForeground(new java.awt.Color(214, 222, 245));
        lblRegistroCombatientes.setText("Registro de Combatientes");
        lblRegistroCombatientes.setFont(new java.awt.Font("Sora", 1, 18)); // NOI18N

        lblImageAvatarCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        lblImageAvatarCombatiente.setForeground(new java.awt.Color(214, 222, 245));
        lblImageAvatarCombatiente.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblImageAvatarCombatiente.setText("Sin imagen");

        BtnSubirAvatar.setBackground(new java.awt.Color(23, 31, 50));
        BtnSubirAvatar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnSubirAvatar.setForeground(new java.awt.Color(89, 161, 185));
        BtnSubirAvatar.setText("Subir Avatar");

        jXLabel3.setForeground(new java.awt.Color(76, 151, 174));
        jXLabel3.setText("PER-000");
        jXLabel3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroIdCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroIdCombatiente.setText("ID de Personaje");
        lblRegistroIdCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel5.setForeground(new java.awt.Color(199, 162, 107));
        jXLabel5.setText("Fuerza");
        jXLabel5.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        jXLabel4.setForeground(new java.awt.Color(62, 119, 110));
        jXLabel4.setText("Vida (HP)");
        jXLabel4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroArmaCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroArmaCombatiente.setText("Arma");
        lblRegistroArmaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroPoderCombatiente.setForeground(new java.awt.Color(76, 151, 174));
        lblRegistroPoderCombatiente.setText("Poder");
        lblRegistroPoderCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroClaseCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroClaseCombatiente.setText("Clase del Combatiente");
        lblRegistroClaseCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroDefensaCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroDefensaCombatiente.setText("Defensa");
        lblRegistroDefensaCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra1.setText("Habilidad especial  1");
        lblRegistroHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra3.setText("Habilidad especial  3");
        lblRegistroHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra2.setText("Habilidad especial  2");
        lblRegistroHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroHabilidadExtra4.setText("Habilidad especial  4");
        lblRegistroHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtId.setBackground(new java.awt.Color(7, 14, 32));
        TxtId.setForeground(new java.awt.Color(145, 154, 169));
        TxtId.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtId.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtIdActionPerformed(evt);
            }
        });

        TxtArma.setBackground(new java.awt.Color(7, 14, 32));
        TxtArma.setForeground(new java.awt.Color(145, 154, 169));
        TxtArma.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtArma.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtArmaActionPerformed(evt);
            }
        });

        TxtNombre.setBackground(new java.awt.Color(7, 14, 32));
        TxtNombre.setForeground(new java.awt.Color(145, 154, 169));
        TxtNombre.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        TxtNombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                TxtNombreActionPerformed(evt);
            }
        });

        TxtFuerza.setBackground(new java.awt.Color(7, 14, 32));
        TxtFuerza.setForeground(new java.awt.Color(199, 162, 107));
        TxtFuerza.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtFuerza.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtVida.setBackground(new java.awt.Color(7, 14, 32));
        TxtVida.setForeground(new java.awt.Color(62, 119, 110));
        TxtVida.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtPoder.setBackground(new java.awt.Color(7, 14, 32));
        TxtPoder.setForeground(new java.awt.Color(65, 156, 187));
        TxtPoder.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtPoder.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra1.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra1.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra1.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra2.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra2.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra2.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtDefensa.setBackground(new java.awt.Color(7, 14, 32));
        TxtDefensa.setForeground(new java.awt.Color(145, 154, 169));
        TxtDefensa.setHorizontalAlignment(javax.swing.JTextField.CENTER);
        TxtDefensa.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra3.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra3.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra3.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        TxtHabilidadExtra4.setBackground(new java.awt.Color(7, 14, 32));
        TxtHabilidadExtra4.setForeground(new java.awt.Color(145, 154, 169));
        TxtHabilidadExtra4.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        lblRegistroNombreCombatiente.setForeground(new java.awt.Color(145, 154, 169));
        lblRegistroNombreCombatiente.setText("Nombre");
        lblRegistroNombreCombatiente.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnGuardar.setBackground(new java.awt.Color(24, 190, 138));
        BtnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        BtnGuardar.setText("Guardar");
        BtnGuardar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnGuardarActionPerformed(evt);
            }
        });

        BtnBuscar.setBackground(new java.awt.Color(59, 45, 92));
        BtnBuscar.setForeground(new java.awt.Color(255, 255, 255));
        BtnBuscar.setText("Buscar");
        BtnBuscar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnActualizar.setBackground(new java.awt.Color(242, 160, 0));
        BtnActualizar.setForeground(new java.awt.Color(255, 255, 255));
        BtnActualizar.setText("Actualizar");
        BtnActualizar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        BtnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnActualizarActionPerformed(evt);
            }
        });

        BtnEliminar.setBackground(new java.awt.Color(178, 13, 32));
        BtnEliminar.setForeground(new java.awt.Color(255, 255, 255));
        BtnEliminar.setText("Eliminar");
        BtnEliminar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        BtnLimpiar.setBackground(new java.awt.Color(45, 51, 73));
        BtnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        BtnLimpiar.setText("Limpiar");
        BtnLimpiar.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N

        ComboClaseSelecionada.setBackground(new java.awt.Color(7, 14, 32));
        ComboClaseSelecionada.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        ComboClaseSelecionada.setForeground(new java.awt.Color(145, 154, 169));
        ComboClaseSelecionada.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        CheckBoxHabilidadBooleana.setFont(new java.awt.Font("Sora", 1, 12)); // NOI18N
        CheckBoxHabilidadBooleana.setForeground(new java.awt.Color(145, 154, 169));
        CheckBoxHabilidadBooleana.setText("Habilidad boleana");

        javax.swing.GroupLayout PanelFondoTituloForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoTituloForjaDePersonajes);
        PanelFondoTituloForjaDePersonajes.setLayout(PanelFondoTituloForjaDePersonajesLayout);
        PanelFondoTituloForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(79, 79, 79)
                        .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(BtnSubirAvatar))
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 273, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(98, 98, 98)
                                .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                .addGap(61, 61, 61)
                                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addComponent(TxtVida, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addGroup(javax.swing.GroupLayout.Alignment.LEADING, PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                        .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtId, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                                    .addComponent(jXLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGap(150, 150, 150)
                                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(TxtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                                        .addComponent(TxtFuerza, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                    .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                                .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                                .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                        .addGap(186, 186, 186))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                        .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(109, 109, 109))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(TxtPoder, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(ComboClaseSelecionada, 0, 190, Short.MAX_VALUE))
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(TxtDefensa, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(TxtArma, javax.swing.GroupLayout.DEFAULT_SIZE, 190, Short.MAX_VALUE)
                                            .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                        .addGap(47, 47, 47))))
                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(49, 49, 49)
                                .addComponent(BtnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addContainerGap())))
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(CheckBoxHabilidadBooleana, javax.swing.GroupLayout.PREFERRED_SIZE, 911, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))))
        );
        PanelFondoTituloForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblRegistroCombatientes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24)
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(lblRegistroIdCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblRegistroArmaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(lblRegistroClaseCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jXLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroNombreCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(TxtId, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(ComboClaseSelecionada, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(TxtArma, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lblImageAvatarCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(BtnSubirAvatar)
                            .addComponent(TxtHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(PanelFondoTituloForjaDePersonajesLayout.createSequentialGroup()
                        .addGap(89, 89, 89)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jXLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroPoderCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroDefensaCombatiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jXLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtFuerza, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtPoder, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtDefensa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtVida, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(102, 102, 102)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblRegistroHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lblRegistroHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(TxtHabilidadExtra2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtHabilidadExtra3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(TxtHabilidadExtra4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 89, Short.MAX_VALUE)
                .addComponent(CheckBoxHabilidadBooleana)
                .addGap(49, 49, 49)
                .addGroup(PanelFondoTituloForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(BtnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnActualizar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(22, 22, 22))
        );

        jXPanel2.setBackground(new java.awt.Color(17, 25, 44));

        lblForjaDePersonajes.setForeground(new java.awt.Color(76, 215, 213));
        lblForjaDePersonajes.setText("Forja de Personajes");
        lblForjaDePersonajes.setFont(new java.awt.Font("Sora", 1, 24)); // NOI18N

        javax.swing.GroupLayout jXPanel2Layout = new javax.swing.GroupLayout(jXPanel2);
        jXPanel2.setLayout(jXPanel2Layout);
        jXPanel2Layout.setHorizontalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jXPanel2Layout.createSequentialGroup()
                .addGap(106, 106, 106)
                .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jXPanel2Layout.setVerticalGroup(
            jXPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jXPanel2Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );

        javax.swing.GroupLayout PanelFondoForjaDePersonajesLayout = new javax.swing.GroupLayout(PanelFondoForjaDePersonajes);
        PanelFondoForjaDePersonajes.setLayout(PanelFondoForjaDePersonajesLayout);
        PanelFondoForjaDePersonajesLayout.setHorizontalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jXPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addComponent(jXPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        PanelFondoForjaDePersonajesLayout.setVerticalGroup(
            PanelFondoForjaDePersonajesLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(PanelFondoForjaDePersonajesLayout.createSequentialGroup()
                .addComponent(jXPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(PanelFondoTituloForjaDePersonajes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jXPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        ScrollPaneFondoForjaDePersonajes.setViewportView(PanelFondoForjaDePersonajes);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.DEFAULT_SIZE, 1530, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(ScrollPaneFondoForjaDePersonajes, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 833, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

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
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra1;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra2;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra3;
    private org.jdesktop.swingx.JXTextField TxtHabilidadExtra4;
    private org.jdesktop.swingx.JXTextField TxtId;
    private org.jdesktop.swingx.JXTextField TxtNombre;
    private org.jdesktop.swingx.JXTextField TxtPoder;
    private org.jdesktop.swingx.JXTextField TxtVida;
    private javax.swing.JScrollPane jScrollPane1;
    private org.jdesktop.swingx.JXLabel jXLabel3;
    private org.jdesktop.swingx.JXLabel jXLabel4;
    private org.jdesktop.swingx.JXLabel jXLabel5;
    private org.jdesktop.swingx.JXPanel jXPanel2;
    private org.jdesktop.swingx.JXPanel jXPanel3;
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
