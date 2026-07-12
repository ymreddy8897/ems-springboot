package com.comviva.ems.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI employeeManagementOpenAPI() {

        Server localServer = new Server();
        localServer.setUrl("http://localhost:9090");
        localServer.setDescription("Local Development Server");

        Contact contact = new Contact();
        contact.setName("EMS Development Team");
        contact.setEmail("support@ems.com");
        contact.setUrl("https://www.ems.com");

        License license = new License();
        license.setName("Apache License 2.0");
        license.setUrl("https://www.apache.org/licenses/LICENSE-2.0");

        Info info = new Info()
                .title("Employee Management System API")
                .version("1.0.0")
                .description("""
                        Enterprise Employee Management System

                        Features:
                        - Employee CRUD
                        - Validation
                        - Pagination
                        - Sorting
                        - Exception Handling
                        - Swagger Documentation
                        """)
                .contact(contact)
                .license(license);

        return new OpenAPI()
                .info(info)
                .servers(List.of(localServer))
                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation")
                        .url("https://company.com/docs"));
    }

}
