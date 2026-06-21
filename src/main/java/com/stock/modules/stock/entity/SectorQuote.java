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
 * 板块实时行情
 *
 * @author stock-team
 */
@Data
@TableName("sector_quote")
@Schema(description = "板块实时行情")
public class SectorQuote implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String sectorCode;

    private String sectorName;

    @Schema(description = "板块指数")
    private BigDecimal currentPoint;

    @Schema(description = "涨跌幅（%）")
    private BigDecimal changePercent;

    @Schema(description = "涨跌点数")
    private BigDecimal changePoint;

    @Schema(description = "上涨家数")
    private Integer advanceStocks;

    @Schema(description = "下跌家数")
    private Integer declineStocks;

    @Schema(description = "涨停家数")
    private Integer limitUpStocks;

    @Schema(description = "跌停家数")
    private Integer limitDownStocks;

    @Schema(description = "成交额（元）")
    private BigDecimal turnover;

    @Schema(description = "领涨股票代码")
    private String leaderStock;

    @Schema(description = "领涨股票名称")
    private String leaderStockName;

    @Schema(description = "领涨股票涨幅")
    private BigDecimal leaderChangePercent;

    @Schema(description = "行情时间")
    private LocalDateTime quoteTime;

    @Schema(description = "交易日期")
    private LocalDate tradeDate;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
