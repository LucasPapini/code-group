package br.com.code.group.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    OpenAPI customOpenApi() {
        return new OpenAPI()
                .info(new Info()
                        .title("REST API for CODE GROUP")
                        .version("v1")
                        .description("Simples API para sistema de gerenciamento de Projetos.")
                        .termsOfService("https://github.com/lucasPapini")
                        .license(new License()
                                .name("Apache 2")
                                .url("https://github.com/lucasPapini")
                        )
                );
    }
}
