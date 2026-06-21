package com.stock.modules.stock.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 股票排行查询请求
 *
 * @author stock-team
 */
@Data
@Schema(description = "股票排行查询请求")
public class StockRankingRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "排行类型：GAIN-涨幅榜，TURNOVER-成交榜，ACTIVE-活跃榜，STRONG-强势榜",
            example = "GAIN")
    private String rankType = "GAIN";

    @Schema(description = "限制条数", example = "20")
    private Integer limit = 20;
}
