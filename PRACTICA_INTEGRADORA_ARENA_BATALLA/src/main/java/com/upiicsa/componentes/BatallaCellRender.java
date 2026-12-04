
package com.upiicsa.componentes;

import java.awt.Color;
import java.awt.Component;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

public class BatallaCellRender extends DefaultTableCellRenderer {

    private final Color colorTexto;
    private final int alineacion;

    public BatallaCellRender(Color colorTexto, int alineacion) {
        this.colorTexto = colorTexto;
        this.alineacion = alineacion;
        setHorizontalAlignment(alineacion);
    }

    @Override
    public Component getTableCellRendererComponent(
            JTable tabla,
            Object valor,
            boolean seleccionado,
            boolean tieneFoco,
            int fila,
            int columna) {

        Component componente = super.getTableCellRendererComponent(
                tabla,
                valor,
                seleccionado,
                tieneFoco,
                fila,
                columna
        );

        setHorizontalAlignment(alineacion);

        if (!seleccionado) {
            componente.setForeground(colorTexto);
        }

        return this;
    }
}
