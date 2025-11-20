package org.example.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Movies API")
                        .version("v1")
                        .description("Microservice de Movies — CRUD básico")
                        .contact(new Contact().name("Bruno Camargo").email("brunojcamargo1@gmail.com"))
                );
    }
}
