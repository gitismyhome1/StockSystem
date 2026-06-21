package com.stock;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;
import org.springframework.cache.annotation.EnableCaching;

/**
 * 股票助手启动类
 *
 * @author stock-team
 */
@SpringBootApplication
@MapperScan("com.stock.modules.**.mapper")
@ConfigurationPropertiesScan("com.stock")
@EnableCaching
public class StockApplication {

    public static void main(String[] args) {
        SpringApplication.run(StockApplication.class, args);
        System.out.println("""

                 ____  _             _    _ _            _    _
                / ___|| |_ __ _  ___| | _(_) |_ ___  ___| | _| |__
                \\___ \\| __/ _` |/ __| |/ / | __/ _ \\/ __| |/ / '_ \\
                 ___) | || (_| | (__|   <| | ||  __/ (__|   <| |_) |
                |____/ \\__\\__,_|\\___|_|\\_\\_|\\__\\___|\\___|_|\\_\\_.__/

                Stock Helper Backend started.    http://localhost:8080/api
                """);
    }
}
