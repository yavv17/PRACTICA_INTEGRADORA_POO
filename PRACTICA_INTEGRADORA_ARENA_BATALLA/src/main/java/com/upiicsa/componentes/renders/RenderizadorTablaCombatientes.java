package com.upiicsa.componentes.renders;

import com.upiicsa.modelo.enumeraciones.ClaseCombatiente;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class RenderizadorTablaCombatientes extends DefaultTableCellRenderer {

    private final int columna;
    private final int alineacion;

    private static final Color COLOR_FONDO = new Color(7, 14, 32);
    private static final Color COLOR_SELECCION = new Color(28, 45, 65);
    private static final Color COLOR_ID_SELECCION = new Color(70, 170, 255);
    private static final Color COLOR_TEXTO = Color.WHITE;

    public RenderizadorTablaCombatientes(int columna, int alineacion) {

        this.columna = columna;
        this.alineacion = alineacion;

        setHorizontalAlignment(alineacion);
        setVerticalAlignment(SwingConstants.CENTER);
        setOpaque(true);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable tabla,
            Object valor,
            boolean seleccionado,
            boolean tieneFoco,
            int fila,
            int columnaVista) {

        super.getTableCellRendererComponent(
                tabla,
                valor,
                seleccionado,
                tieneFoco,
                fila,
                columnaVista
        );

        int columnaModelo = tabla.convertColumnIndexToModel(columnaVista);

        setHorizontalAlignment(alineacion);
        setVerticalAlignment(SwingConstants.CENTER);
        setOpaque(true);

        setBackground(
                seleccionado ? COLOR_SELECCION : COLOR_FONDO
        );

        if (columnaModelo == 2) {

            // El color depende de la clase de ESTA fila.
            setForeground(obtenerColorClase(valor));

        } else if (seleccionado && columnaModelo == 0) {

            setForeground(COLOR_ID_SELECCION);

        } else if (seleccionado) {

            setForeground(COLOR_TEXTO);

        } else {

            setForeground(obtenerColorTexto());
        }

        return this;
    }

    private Color obtenerColorClase(Object valor) {
        if (valor == null) {
            return COLOR_TEXTO;
        }


        try {

            String nombreClase = valor.toString().trim();

            ClaseCombatiente clase = ClaseCombatiente.valueOf(
                    nombreClase.toUpperCase()
            );

            Color color = clase.getColor();


            return color;

        } catch (IllegalArgumentException ex) {
            ex.printStackTrace();

            return COLOR_TEXTO;
        }
    }

    private Color obtenerColorTexto() {

        switch (columna) {

            case 3:
                return new Color(62, 119, 110);

            case 4:
                return new Color(199, 162, 107);

            case 5:
                return new Color(76, 151, 174);

            case 6:
                return new Color(154, 136, 196);

            default:
                return COLOR_TEXTO;
        }
    }
}
