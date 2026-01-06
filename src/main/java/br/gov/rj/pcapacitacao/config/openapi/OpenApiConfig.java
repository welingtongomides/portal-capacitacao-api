package br.gov.rj.pcapacitacao.config.openapi;

import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;

@Configuration
@OpenAPIDefinition(
        info = @io.swagger.v3.oas.annotations.info.Info(title = "${info.application.name}",
                version = "${info.application.version}",
                description = "${info.application.description}"
        ),
        security = @SecurityRequirement(name = "bearerAuth") , // globalmente exige esse esquema
        servers = {@Server(url = "${server.servlet.context-path}", description = "${info.application.description}")}
)
@SecurityScheme(
        name = "bearerAuth", 
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",              
        in = SecuritySchemeIn.HEADER
    )
public class OpenApiConfig {}
