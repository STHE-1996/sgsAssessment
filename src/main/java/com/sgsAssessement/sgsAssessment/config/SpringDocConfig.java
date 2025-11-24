package com.sgsAssessement.sgsAssessment.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SpringDocConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("sgs API")
                        .version("1.0")
                        .description("API documentation for sgs")
                        .termsOfService("http://sgs.com/")
                        .contact(new Contact()
                                .name("sgs")
                                .url("https://sthe-1996.github.io/portfolio_front-end/")
                                .email("sthembisobuthelezi774@gmail.com"))
                        .license(new io.swagger.v3.oas.models.info.License()
                                .name("sgs License Version 1.0")
                                .url("http://sgs.com/")));
    }




}
