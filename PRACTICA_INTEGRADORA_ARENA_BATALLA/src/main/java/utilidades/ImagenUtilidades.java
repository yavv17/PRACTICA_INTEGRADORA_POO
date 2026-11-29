package utilidades;

import java.awt.Image;
import javax.swing.ImageIcon;

public class ImagenUtilidades {

    public ImageIcon escalarImagen(
            String ruta,
            int anchoMaximo,
            int altoMaximo) {

        ImageIcon iconoOriginal = new ImageIcon(ruta);

        int anchoOriginal = iconoOriginal.getIconWidth();
        int altoOriginal = iconoOriginal.getIconHeight();

        if (anchoOriginal <= 0 || altoOriginal <= 0) {
            return null;
        }

        double escala = Math.min(
                (double) anchoMaximo / anchoOriginal,
                (double) altoMaximo / altoOriginal
        );

        int nuevoAncho = (int) (anchoOriginal * escala);
        int nuevoAlto = (int) (altoOriginal * escala);

        Image imagenEscalada = iconoOriginal.getImage()
                .getScaledInstance(
                        nuevoAncho,
                        nuevoAlto,
                        Image.SCALE_SMOOTH
                );

        return new ImageIcon(imagenEscalada);
    }
}
