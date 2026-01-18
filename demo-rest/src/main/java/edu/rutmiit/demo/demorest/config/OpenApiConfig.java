package edu.rutmiit.demo.demorest.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI gameRentalOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("API проката дисков с играми")
                        .description("REST API для управления каталогом игр, издателями и оценки игр. " +
                                "Система поддерживает прокат дисков с играми с возможностью оценки игр по шкале от 1.0 до 10.0.")
                        .version("1.0.0")
                        .contact(new Contact()
                                .name("Game Rental Service")
                                .email("support@gamerental.com"))
                        .license(new License()
                                .name("Apache 2.0")
                                .url("https://www.apache.org/licenses/LICENSE-2.0.html")))
                .servers(List.of(
                        new Server()
                                .url("http://localhost:8080")
                                .description("Локальный сервер разработки")
                ));
    }

    @Bean
    public GroupedOpenApi gameRentalApi() {
        return GroupedOpenApi.builder()
                .group("game-rental-api")
                .pathsToExclude("/graphql", "/schema.json")
                .pathsToMatch("/api/**")
                .build();
    }
}

