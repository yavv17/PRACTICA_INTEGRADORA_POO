package com.upiicsa.componentes;

import com.upiicsa.componentes.renders.RenderizadorComboClase;
import java.awt.Color;
import java.awt.Component;
import javax.swing.JComponent;
import org.jdesktop.swingx.decorator.AbstractHighlighter;
import org.jdesktop.swingx.decorator.ComponentAdapter;

public class HighlighterColorClase extends AbstractHighlighter {

    private static final Color COLOR_FONDO = new Color(7, 14, 32);

    @Override
    protected Component doHighlight(
            Component componente,
            ComponentAdapter adaptador) {

        Object valor = adaptador.getValue();

        componente.setForeground(
                RenderizadorComboClase.obtenerColorClase(valor)
        );

        componente.setBackground(COLOR_FONDO);

        if (componente instanceof JComponent) {
            ((JComponent) componente).setOpaque(true);
        }

        return componente;
    }
}
