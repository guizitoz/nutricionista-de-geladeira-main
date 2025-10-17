package com.senai.br.bancointegrado.configs;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;

@Configuration
@OpenAPIDefinition(
    info = @Info(
        title = "Tá na Geladeira!",
        version = "1.0",
        description = "Um lugar onde você pode encontrar receitas saudáveis com ingredientes que você têm na geladeira."
    )
)
public class Swagger {

}
