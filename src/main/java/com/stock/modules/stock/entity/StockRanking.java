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
 * 股票热榜排行
 *
 * @author stock-team
 */
@Data
@TableName("stock_ranking")
@Schema(description = "股票热榜排行")
public class StockRanking implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    private String stockCode;

    @Schema(description = "排行类型：GAIN/TURNOVER/ACTIVE/STRONG")
    private String rankType;

    @Schema(description = "排名")
    private Integer rankOrder;

    @Schema(description = "涨跌幅（%）")
    private BigDecimal changePercent;

    @Schema(description = "当前价格")
    private BigDecimal currentPrice;

    @Schema(description = "成交金额")
    private BigDecimal turnover;

    @Schema(description = "换手率（%）")
    private BigDecimal turnoverRate;

    @Schema(description = "涨停次数")
    private Integer limitUpTimes;

    @Schema(description = "行情时间")
    private LocalDateTime quoteTime;

    @Schema(description = "排名日期")
    private LocalDate rankDate;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
