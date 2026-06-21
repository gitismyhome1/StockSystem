package com.stock.modules.stock.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 股票实时行情
 *
 * @author stock-team
 */
@Data
@TableName("stock_quote")
@Schema(description = "股票实时行情")
public class StockQuote implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String stockCode;

    @Schema(description = "当前价格")
    private BigDecimal currentPrice;

    @Schema(description = "涨跌额")
    private BigDecimal changePrice;

    @Schema(description = "涨跌幅（%）")
    private BigDecimal changePercent;

    @Schema(description = "今开")
    private BigDecimal openPrice;

    @Schema(description = "昨收")
    private BigDecimal closePrice;

    @Schema(description = "最高")
    private BigDecimal highPrice;

    @Schema(description = "最低")
    private BigDecimal lowPrice;

    @Schema(description = "成交量（手）")
    private Long volume;

    @Schema(description = "成交金额（元）")
    private BigDecimal turnover;

    @Schema(description = "换手率（%）")
    private BigDecimal turnoverRate;

    @Schema(description = "市盈率")
    private BigDecimal peRatio;

    @Schema(description = "市净率")
    private BigDecimal pbRatio;

    @Schema(description = "振幅（%）")
    private BigDecimal amplitude;

    @Schema(description = "行情时间")
    private LocalDateTime quoteTime;

    @Schema(description = "交易日期")
    private LocalDate tradeDate;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
