package com.upiicsa.servicios;

import com.upiicsa.configuracion.ConfiguracionApiImageKit;
import io.imagekit.client.ImageKitClient;
import io.imagekit.client.okhttp.ImageKitOkHttpClient;
import io.imagekit.models.files.FileUploadParams;
import io.imagekit.models.files.FileUploadResponse;
import java.nio.file.Path;

public class ImageKitServicio {

    private final ImageKitClient cliente;

    public ImageKitServicio() {
        cliente = ImageKitOkHttpClient.builder()
                .privateKey(ConfiguracionApiImageKit.obtener("IK_PRIVATE"))
                .build();
    }


    public String subirImagen(Path archivo, String nuevoNombre) {

        FileUploadParams parametros = FileUploadParams.builder()
                .file(archivo)
                .fileName(nuevoNombre)
                .folder("/personajes")
                .useUniqueFileName(false)
                .build();

        FileUploadResponse respuesta = cliente.files().upload(parametros);

        return respuesta.url().orElseThrow(
                () -> new RuntimeException("ImageKit no devolvió una URL")
        );
    }
    
    
}