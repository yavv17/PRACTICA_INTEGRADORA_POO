package com.upiicsa.componentes.renders;

import com.upiicsa.componentes.estilos.EstiloPersonaje;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;
import javax.swing.SwingConstants;

public class RenderizadorComboClase extends DefaultListCellRenderer {

    private static final Color COLOR_FONDO = new Color(7, 14, 32);

    private static final Font FUENTE = new Font("Sora", Font.BOLD, 14);

    public RenderizadorComboClase() {
        setHorizontalAlignment(SwingConstants.LEFT);
        setVerticalAlignment(SwingConstants.CENTER);
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        setOpaque(true);
    }

    @Override
    public Component getListCellRendererComponent(
            JList<?> lista,
            Object valor,
            int indice,
            boolean seleccionado,
            boolean tieneFoco) {

        super.getListCellRendererComponent(
                lista, valor, indice, seleccionado, tieneFoco);

        setFont(FUENTE);
        setForeground(obtenerColorClase(valor));
        setBackground(COLOR_FONDO);
        setHorizontalAlignment(SwingConstants.LEFT);
        setVerticalAlignment(SwingConstants.CENTER);
        setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        setOpaque(true);

        return this;
    }

    public static Color obtenerColorClase(Object valor) {
        return EstiloPersonaje.colorDe(valor);
    }
}
