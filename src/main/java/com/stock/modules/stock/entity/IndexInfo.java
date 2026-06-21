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
 * 指数信息
 *
 * @author stock-team
 */
@Data
@TableName("index_info")
@Schema(description = "指数信息")
public class IndexInfo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "指数代码")
    private String indexCode;

    @Schema(description = "指数名称")
    private String indexName;

    @Schema(description = "指数类型")
    private String indexType;

    @Schema(description = "基期点数")
    private BigDecimal basePoint;

    @Schema(description = "基期日期")
    private LocalDate baseDate;

    @Schema(description = "发布日期")
    private LocalDate publishDate;

    @Schema(description = "计算方式")
    private String calculationType;

    @Schema(description = "状态")
    private Integer status;

    @Schema(description = "排序")
    private Integer sortOrder;

    @Schema(description = "备注")
    private String remark;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
