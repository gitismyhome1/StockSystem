package com.stock;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.TestPropertySource;

@SpringBootTest
@TestPropertySource(properties = {"stock.mock.enabled=true"})
class StockApplicationTests {

    @Test
    void contextLoads() {
    }
}
