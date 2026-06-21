package com.stock.modules.news.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stock.modules.news.entity.NewsEvent;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 新闻 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface NewsEventMapper extends BaseMapper<NewsEvent> {

    /**
     * 分页查询新闻
     */
    IPage<NewsEvent> selectNewsPage(Page<NewsEvent> page,
                                    @Param("source") String source,
                                    @Param("newsAttr") String newsAttr,
                                    @Param("startTime") LocalDateTime startTime,
                                    @Param("endTime") LocalDateTime endTime,
                                    @Param("keyword") String keyword);

    /**
     * 统计新闻属性分布
     */
    List<Map<String, Object>> countByAttr(@Param("startTime") LocalDateTime startTime,
                                          @Param("endTime") LocalDateTime endTime);

    /**
     * 统计各领域新闻数（按事件主体聚合）
     */
    List<Map<String, Object>> countBySubject(@Param("newsAttr") String newsAttr,
                                              @Param("startTime") LocalDateTime startTime,
                                              @Param("endTime") LocalDateTime endTime);

    /**
     * 走势评估（按领域聚合涨跌）
     */
    List<Map<String, Object>> trendBySubject(@Param("startTime") LocalDateTime startTime,
                                              @Param("endTime") LocalDateTime endTime);

    /**
     * 按日期统计
     */
    List<Map<String, Object>> countByDate(@Param("newsAttr") String newsAttr,
                                           @Param("startTime") LocalDateTime startTime,
                                           @Param("endTime") LocalDateTime endTime);
}
