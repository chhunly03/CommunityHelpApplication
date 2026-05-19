package com.communityhelp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        final String securitySchemeName =
                "bearerAuth";

        return new OpenAPI()

                .info(
                        new Info()
                                .title("Community Help API")
                                .version("1.0")
                                .description("Emergency Help System API")
                )

                /**
                 * Global Security
                 */
                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(securitySchemeName)
                )

                /**
                 * JWT Config
                 */
                .schemaRequirement(

                        securitySchemeName,

                        new SecurityScheme()

                                .name("Authorization")

                                .type(SecurityScheme.Type.HTTP)

                                .scheme("bearer")

                                .bearerFormat("JWT")

                                .in(SecurityScheme.In.HEADER)
                );
    }
}