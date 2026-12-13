package com.hunters.guild.hunterGuild;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.media.Schema;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Bean
    OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Hunter app")
                        .version("1.0.0")
                        .description("Documentation sur comment fonctionne ma guilde de Hunters")
                        .contact(new Contact()
                                .name("Geralt de Rive")
                                .email("geralt@mail.com")))
                .components(new Components()
                        .addSchemas("Hunter", new Schema<>()
                                .oneOf(List.of(
                                        new Schema<>().$ref("#/components/schemas/Mage"),
                                        new Schema<>().$ref("#/components/schemas/Warrior")
                                ))
                        ));
    }
}
