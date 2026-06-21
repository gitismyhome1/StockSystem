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
 * 指数实时行情
 *
 * @author stock-team
 */
@Data
@TableName("index_quote")
@Schema(description = "指数实时行情")
public class IndexQuote implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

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

    @Schema(description = "成交量")
    private Long volume;

    @Schema(description = "振幅（%）")
    private BigDecimal amplitude;

    @Schema(description = "行情时间")
    private LocalDateTime quoteTime;

    @Schema(description = "交易日期")
    private LocalDate tradeDate;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
