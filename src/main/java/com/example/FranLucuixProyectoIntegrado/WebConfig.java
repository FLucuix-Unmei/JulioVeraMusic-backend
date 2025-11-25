package com.example.FranLucuixProyectoIntegrado;

import java.nio.file.Paths;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Value("${imagenes.ruta}")
    private String directorioImagenes;

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String rutaAbsoluta = Paths.get(directorioImagenes).toAbsolutePath().toString();

        registry.addResourceHandler("/api/assets/img/productos/**")
                .addResourceLocations("file:" + rutaAbsoluta + "/");
    }
}
