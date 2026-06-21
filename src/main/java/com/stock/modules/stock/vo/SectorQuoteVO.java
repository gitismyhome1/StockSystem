package com.stock.modules.stock.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 板块行情 VO
 *
 * @author stock-team
 */
@Data
@Schema(description = "板块行情")
public class SectorQuoteVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private String sectorCode;

    private String sectorName;

    @Schema(description = "板块类型：INDUSTRY/CONCEPT/REGION")
    private String sectorType;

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

    @Schema(description = "领涨股票名称")
    private String leaderStock;

    @Schema(description = "领涨股票涨幅")
    private BigDecimal leaderChange;

    @Schema(description = "市场状态：红盘/绿盘/平盘")
    private String marketStatus;

    @Schema(description = "行情时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime quoteTime;
}
