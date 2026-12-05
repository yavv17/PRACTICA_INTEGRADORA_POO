package com.upiicsa.componentes.renders;

import com.upiicsa.modelo.clases.PersonajeBase;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.ListCellRenderer;

public class CombatienteComboRenderer
        implements ListCellRenderer<PersonajeBase> {

    private final Color colorClase;

    private static final Color COLOR_FONDO = new Color(8, 16, 35);
    private static final Color COLOR_TEXTO = Color.WHITE;

    public CombatienteComboRenderer(Color colorClase) {
        this.colorClase = colorClase;
    }

    @Override
    public Component getListCellRendererComponent(
            JList<? extends PersonajeBase> list,
            PersonajeBase personaje,
            int index,
            boolean isSelected,
            boolean cellHasFocus) {

        JPanel panel = new JPanel(new BorderLayout(0, 3));

        JLabel lblIdentificacion = new JLabel();
        JLabel lblClase = new JLabel();

        if (personaje != null) {

            // Primera fila: ID y nombre
            lblIdentificacion.setText(
                    personaje.getId() + "    " + personaje.getNombre()
            );

            // Segunda fila: clase
            lblClase.setText(
                    "Clase: " + personaje.getTipoClase()
            );
        }

        // Estilo de ID y nombre
        lblIdentificacion.setForeground(COLOR_TEXTO);
        lblIdentificacion.setFont(
                new Font("Segoe UI", Font.BOLD, 14)
        );

        // Estilo de clase
        lblClase.setForeground(colorClase);
        lblClase.setFont(
                new Font("Segoe UI", Font.PLAIN, 11)
        );

        // Fondo de ambos labels
        lblIdentificacion.setBackground(COLOR_FONDO);
        lblClase.setBackground(COLOR_FONDO);

        lblIdentificacion.setOpaque(true);
        lblClase.setOpaque(true);

        // Agregar las dos filas
        panel.add(lblIdentificacion, BorderLayout.NORTH);
        panel.add(lblClase, BorderLayout.SOUTH);

        // Fondo general
        panel.setBackground(COLOR_FONDO);
        panel.setOpaque(true);

        // Resaltar elemento seleccionado
        if (isSelected) {
            panel.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    list.getSelectionBackground(), 1
                            ),
                            BorderFactory.createEmptyBorder(4, 7, 4, 7)
                    )
            );
        } else {
            panel.setBorder(
                    BorderFactory.createEmptyBorder(5, 8, 5, 8)
            );
        }

        panel.setPreferredSize(new Dimension(0, 46));

        return panel;
    }
}
