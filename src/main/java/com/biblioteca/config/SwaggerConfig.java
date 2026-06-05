package com.biblioteca.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

//Configuração do Swagger / OpenAPI para documentação da API REST.
//Acesse a documentação em: http://localhost:8080/swagger-ui.html
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI openAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API - Sistema de Biblioteca")
                        .description("API REST para gerenciamento de livros, autores e editoras")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Sistema Biblioteca")
                                .email("biblioteca@email.com")));
    }
}
