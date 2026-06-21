package com.stock.modules.news.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * 新闻查询请求
 *
 * @author stock-team
 */
@Data
@Schema(description = "新闻查询请求")
public class NewsQueryRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "信息来源")
    private String source;

    @Schema(description = "新闻属性：利好/利空/无属性")
    private String newsAttr;

    @Schema(description = "开始日期")
    private LocalDate startDate;

    @Schema(description = "结束日期")
    private LocalDate endDate;

    @Schema(description = "关键词")
    private String keyword;

    @Schema(description = "页码", example = "1")
    private Long current = 1L;

    @Schema(description = "每页大小", example = "20")
    private Long size = 20L;

    public LocalDateTime getStartTime() {
        return startDate == null ? null : startDate.atStartOfDay();
    }

    public LocalDateTime getEndTime() {
        return endDate == null ? null : endDate.atTime(23, 59, 59);
    }
}
