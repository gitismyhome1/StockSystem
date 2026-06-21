package com.stock.modules.news.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/**
 * 新闻总览 VO
 *
 * @author stock-team
 */
@Data
@Schema(description = "新闻总览")
public class NewsOverviewVO implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Schema(description = "新闻总数")
    private Long total;

    @Schema(description = "利好数")
    private Long positive;

    @Schema(description = "利空数")
    private Long negative;

    @Schema(description = "无属性数")
    private Long neutral;

    @Schema(description = "各领域未来走势评估")
    private List<SectorTrend> sectorTrends;

    @Schema(description = "各领域新闻数（柱状图数据）")
    private List<Map<String, Object>> sectorBar;

    @Data
    @Schema(description = "领域走势")
    public static class SectorTrend implements Serializable {
        @Schema(description = "领域")
        private String subject;
        @Schema(description = "走势评估（看多/看空/中性）")
        private String trend;
        @Schema(description = "利好数")
        private Long positive;
        @Schema(description = "利空数")
        private Long negative;
        @Schema(description = "中性数")
        private Long neutral;
    }
}
