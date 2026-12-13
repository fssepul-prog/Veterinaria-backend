package cl.duoc.veterinaria_citas.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
  servers = @Server(url = "/"),
  info = @Info(title = "Veterinaria San Marcos - Citas API", version = "1.0",
    description = "Citas y reportes de atenciones"),
  security = @SecurityRequirement(name = "bearerAuth")
)
@SecurityScheme(name = "bearerAuth", type = SecuritySchemeType.HTTP,
  scheme = "bearer", bearerFormat = "JWT")
public class OpenApiConfig {}
