package com.stock.modules.stock.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * Mock 模式配置
 * <p>
 * 当 stock.mock.enabled = true 时，所有股票/新闻接口返回模拟数据，
 * 跳过数据库，便于在无数据库环境下联调前端。
 *
 * @author stock-team
 */
@Getter
@Setter
@Component
@ConfigurationProperties(prefix = "stock.mock")
public class MockProperties {

    /**
     * 是否启用 mock 模式
     */
    private boolean enabled = true;
}
