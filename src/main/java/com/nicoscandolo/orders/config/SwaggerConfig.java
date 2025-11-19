package com.nicoscandolo.orders.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("High Concurrency Order API")
                        .version("1.0.0")
                        .description("API developed by Nicolás Scandolo for concurrency challenge")
                        .contact(new Contact()
                                .name("Nicolás Scandolo")
                                .email("nico.scandolo@live.com")
                                .url("https://github.com/nicoscandolo")));
    }
}
