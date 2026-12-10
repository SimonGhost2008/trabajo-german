package com.example.tiendaya.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Título y descripción que se ven arriba en Swagger UI.
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI tiendaYaOpenAPI() {
        return new OpenAPI().info(new Info()
                .title("TiendaYa API")
                .version("1.0")
                .description("API REST para la gestión de tiendas de barrio"));
    }
}
