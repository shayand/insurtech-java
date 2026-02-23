package net.sepidan.insurtech.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.servers.Server;
import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(servers = {
    @Server(url = "http://localhost:9099", description = "local env"),
    @Server(url = "https://gateway.sepidan.net/loyalty", description = "main env")
})
public class OpenApiConfig {

  @Bean
  public OpenAPI baseOpenApi() {
    return new OpenAPI().components(new Components()).info(
            new Info().title("insurtech api").description("guide for insuretech app")
                .summary("insuretech app summary")
        );
  }
}
