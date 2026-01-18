package ait._1.shop.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;

@OpenAPIDefinition(
        info = @Info(
                title = "Application Shop",
                description = "Application for various operations with Customers and Products",
                version = "1.0.0",
                contact = @Contact(
                        name = "Olexandra C.",
                        email = "alexandra.25101980@gmail.com",
                        url = "https://ait-tr.de"
                )
        )
)
public class SwaggerConfig { }

