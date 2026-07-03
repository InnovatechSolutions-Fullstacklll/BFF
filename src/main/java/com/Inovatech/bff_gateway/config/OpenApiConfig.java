package com.Inovatech.bff_gateway.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI bffOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Innovatech BFF Gateway")

                        .version("1.0.0")

                        .description("""

                                ## Backend For Frontend

                                Este Backend For Frontend centraliza la comunicación entre
                                el Frontend y todos los microservicios del ecosistema InovaTech.

                                ### Microservicios conectados

                                ✔ Login Service

                                ✔ Register Service

                                ✔ Roles Service

                                ✔ Projects Service

                                ✔ Metrics Service

                                ### Funcionalidades

                                ✔ Dashboard consolidado

                                ✔ Dashboard Administrativo

                                ✔ Perfil de Usuario

                                ✔ Agregación de Microservicios

                                ✔ Caché

                                ✔ Circuit Breaker

                                ✔ Gateway

                                """)

                        .contact(

                                new Contact()

                                        .name("Equipo InovaTech")

                                        .email("admin@inovatech.cl")

                        )

                        .license(

                                new License()

                                        .name("Uso Académico")

                        )

                )

                .externalDocs(

                        new ExternalDocumentation()

                                .description("Repositorio del proyecto")

                                .url("https://github.com/InnovatechSolutions-Fullstacklll")

                );

    }

}