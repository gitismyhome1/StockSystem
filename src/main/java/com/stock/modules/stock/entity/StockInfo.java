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
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 股票基本信息
 *
 * @author stock-team
 */
@Data
@TableName("stock_info")
@Schema(description = "股票基本信息")
public class StockInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "股票代码")
    private String stockCode;

    @Schema(description = "股票名称")
    private String stockName;

    @Schema(description = "市场类型：SH/SZ/BJ")
    private String marketType;

    @Schema(description = "所属板块代码")
    private String sectorCode;

    @Schema(description = "所属行业")
    private String industry;

    @Schema(description = "概念板块")
    private String concept;

    @Schema(description = "上市日期")
    private LocalDate listingDate;

    @Schema(description = "总股本")
    private Long totalShares;

    @Schema(description = "流通股本")
    private Long circulatingShares;

    @Schema(description = "状态")
    private Integer status;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
