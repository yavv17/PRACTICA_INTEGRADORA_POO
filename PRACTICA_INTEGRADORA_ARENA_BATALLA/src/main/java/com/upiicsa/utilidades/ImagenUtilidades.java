package com.upiicsa.utilidades;

import java.awt.Image;
import java.io.File;
import java.net.URI;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import java.awt.image.BufferedImage;

public class ImagenUtilidades {

    public ImageIcon escalarImagen(BufferedImage imagen, int anchoMaximo, int altoMaximo) {
        if (imagen == null) {
            return null;
        }

        double escala = Math.min(
                (double) anchoMaximo / imagen.getWidth(),
                (double) altoMaximo / imagen.getHeight()
        );

        int nuevoAncho = Math.max(1, (int) (imagen.getWidth() * escala));
        int nuevoAlto = Math.max(1, (int) (imagen.getHeight() * escala));

        Image escalada = imagen.getScaledInstance(nuevoAncho, nuevoAlto, Image.SCALE_SMOOTH);
        return new ImageIcon(escalada);
    }

    public BufferedImage descargarImagen(String ruta) {
        if (ruta == null || ruta.isBlank()) {
            return null;
        }
        try {
            if (ruta.startsWith("http://") || ruta.startsWith("https://")) {
                return ImageIO.read(URI.create(ruta).toURL());
            }
            return ImageIO.read(new File(ruta));
        } catch (Exception ex) {
            return null;
        }
    }
}
