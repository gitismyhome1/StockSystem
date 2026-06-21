package com.stock.modules.stock.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 指数行情 VO
 *
 * @author stock-team
 */
@Data
@Schema(description = "指数行情")
public class IndexQuoteVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "指数名称")
    private String indexName;

    @Schema(description = "指数代码")
    private String indexCode;

    @Schema(description = "当前最新点数")
    private BigDecimal currentPoint;

    @Schema(description = "涨跌额")
    private BigDecimal changePoint;

    @Schema(description = "涨跌幅（%）")
    private BigDecimal changePercent;

    @Schema(description = "成交金额（亿元）")
    private BigDecimal turnover;

    @Schema(description = "今开")
    private BigDecimal openPoint;

    @Schema(description = "最高")
    private BigDecimal highPoint;

    @Schema(description = "最低")
    private BigDecimal lowPoint;

    @Schema(description = "昨日收盘")
    private BigDecimal previousClose;

    @Schema(description = "行情时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime quoteTime;
}
