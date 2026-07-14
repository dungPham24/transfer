package com.example.myapp.infrastructure.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI myAppOpenApi() {
        return new OpenAPI().info(new Info()
                .title("MyApp API")
                .description("Sample Spring Boot Hexagonal Architecture API")
                .version("v1")
                .contact(new Contact().name("MyApp Team")));
    }
}
