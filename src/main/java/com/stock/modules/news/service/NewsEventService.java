package com.stock.modules.news.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.stock.common.result.PageResult;
import com.stock.modules.news.dto.request.NewsQueryRequest;
import com.stock.modules.news.dto.response.NewsResponse;
import com.stock.modules.news.entity.NewsEvent;
import com.stock.modules.news.vo.NewsOverviewVO;

import java.util.List;
import java.util.Map;

/**
 * 新闻 Service
 *
 * @author stock-team
 */
public interface NewsEventService {

    /**
     * 分页查询新闻
     */
    PageResult<NewsResponse> pageNews(NewsQueryRequest request);

    /**
     * 获取新闻总览
     */
    NewsOverviewVO getOverview();

    /**
     * 各领域柱状图数据
     */
    List<Map<String, Object>> getSectorBarData();

    /**
     * 走势图数据
     */
    List<Map<String, Object>> getTrendData();

    /**
     * 获取领域列表（用于下拉筛选）
     */
    List<String> listSubjects();

    /**
     * 获取新闻来源列表
     */
    List<String> listSources();

    /**
     * 保存新闻（用于爬虫/手工录入）
     */
    boolean saveNews(NewsEvent news);
}
