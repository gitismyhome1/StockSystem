package com.stock.modules.news.dto.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * 新闻响应
 *
 * @author stock-team
 */
@Data
@Schema(description = "新闻响应")
public class NewsResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "主键ID")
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
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime eventCreatedAt;

    @Schema(description = "事件持续时间")
    private String duration;

    @Schema(description = "影响范围")
    private String scale;

    @Schema(description = "原因")
    private String reason;

    @Schema(description = "影响路径")
    private String effect;

    @Schema(description = "新闻属性")
    private String newsAttr;

    @Schema(description = "新闻链接")
    private String webUrl;
}
