
package com.upiicsa.utilidades;

import java.awt.Image;
import java.io.File;
import java.net.URI;
import java.net.URL;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.image.BufferedImage;

public class ImagenUtilidades {

    public ImageIcon escalarImagen(
            String ruta,
            int anchoMaximo,
            int altoMaximo) {

        if (ruta == null || ruta.isBlank()) {
            return null;
        }

        try {
            BufferedImage imagenOriginal;

            if (ruta.startsWith("http://") || ruta.startsWith("https://")) {
                URL url = URI.create(ruta).toURL();
                imagenOriginal = ImageIO.read(url);
            } else {
                imagenOriginal = ImageIO.read(new File(ruta));
            }

            if (imagenOriginal == null) {
                return null;
            }

            int anchoOriginal = imagenOriginal.getWidth();
            int altoOriginal = imagenOriginal.getHeight();

            double escala = Math.min(
                    (double) anchoMaximo / anchoOriginal,
                    (double) altoMaximo / altoOriginal
            );

            int nuevoAncho = Math.max(1, (int) (anchoOriginal * escala));
            int nuevoAlto = Math.max(1, (int) (altoOriginal * escala));

            Image imagenEscalada = imagenOriginal.getScaledInstance(
                    nuevoAncho,
                    nuevoAlto,
                    Image.SCALE_SMOOTH
            );

            return new ImageIcon(imagenEscalada);

        } catch (Exception e) {
            System.err.println("Error al cargar imagen: " + ruta);
            e.printStackTrace();
            return null;
        }
    }
}
