package com.stock.modules.news.entity;

import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 新闻事件实体
 *
 * @author stock-team
 */
@Data
@TableName("news_event")
@Schema(description = "新闻事件")
public class NewsEvent implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "信息来源")
    private String source;

    @Schema(description = "新闻标题")
    private String title;

    @Schema(description = "事件主体")
    private String subject;

    @Schema(description = "事件")
    private String event;

    @Schema(description = "事件发生时间")
    private LocalDateTime eventCreatedAt;

    @Schema(description = "事件持续时间")
    private String duration;

    @Schema(description = "影响范围")
    private String scale;

    @Schema(description = "原因")
    private String reason;

    @Schema(description = "影响路径")
    private String effect;

    @Schema(description = "新闻属性：利好/利空/无属性")
    private String newsAttr;

    @Schema(description = "新闻链接")
    private String webUrl;

    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "更新时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
