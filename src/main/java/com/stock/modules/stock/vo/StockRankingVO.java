package com.stock.modules.stock.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 股票热榜 VO
 *
 * @author stock-team
 */
@Data
@Schema(description = "股票热榜")
public class StockRankingVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "排名")
    private Integer rankOrder;

    @Schema(description = "股票代码")
    private String stockCode;

    @Schema(description = "股票名称")
    private String stockName;

    @Schema(description = "当前价格")
    private BigDecimal currentPrice;

    @Schema(description = "涨跌幅（%）")
    private BigDecimal changePercent;

    @Schema(description = "涨跌额")
    private BigDecimal changePrice;

    @Schema(description = "成交金额（元）")
    private BigDecimal turnover;

    @Schema(description = "换手率（%）")
    private BigDecimal turnoverRate;

    @Schema(description = "所属行业")
    private String industry;

    @Schema(description = "涨停次数")
    private Integer limitUpTimes;

    @Schema(description = "行情时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime quoteTime;
}
