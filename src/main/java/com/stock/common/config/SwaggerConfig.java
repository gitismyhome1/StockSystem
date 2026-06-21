package com.stock.common.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * API 文档配置（Knife4j / OpenAPI3）
 *
 * @author stock-team
 */
@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI stockHelperOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Stock Helper API")
                        .description("股票助手后端接口文档")
                        .version("1.0.0")
                        .contact(new Contact().name("stock-team")));
    }
}
