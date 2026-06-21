package com.stock.modules.news.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.stock.common.result.PageResult;
import com.stock.modules.news.dto.request.NewsQueryRequest;
import com.stock.modules.news.dto.response.NewsResponse;
import com.stock.modules.news.entity.NewsEvent;
import com.stock.modules.news.mapper.NewsEventMapper;
import com.stock.modules.news.mock.NewsMockDataFactory;
import com.stock.modules.news.service.NewsEventService;
import com.stock.modules.news.vo.NewsOverviewVO;
import com.stock.modules.stock.config.MockProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * 新闻 Service 实现
 *
 * @author stock-team
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class NewsEventServiceImpl implements NewsEventService {

    private final NewsEventMapper newsEventMapper;
    private final MockProperties mockProperties;

    @Override
    public PageResult<NewsResponse> pageNews(NewsQueryRequest request) {
        if (mockProperties.isEnabled()) {
            log.debug("[MOCK] 返回新闻分页模拟数据");
            List<NewsResponse> all = NewsMockDataFactory.mockNews(60);
            long current = request.getCurrent() == null ? 1L : request.getCurrent();
            long size = request.getSize() == null ? 20L : request.getSize();
            int from = (int) Math.min((current - 1) * size, all.size());
            int to = (int) Math.min(from + size, all.size());
            return PageResult.of(current, size, (long) all.size(), new ArrayList<>(all.subList(from, to)));
        }
        Page<NewsEvent> page = new Page<>(request.getCurrent(), request.getSize());
        IPage<NewsEvent> result = newsEventMapper.selectNewsPage(
                page,
                request.getSource(),
                request.getNewsAttr(),
                request.getStartTime(),
                request.getEndTime(),
                request.getKeyword());
        List<NewsResponse> records = new ArrayList<>(result.getRecords().size());
        for (NewsEvent e : result.getRecords()) {
            NewsResponse r = new NewsResponse();
            BeanUtils.copyProperties(e, r);
            records.add(r);
        }
        return PageResult.of(result.getCurrent(), result.getSize(), result.getTotal(), records);
    }

    @Override
    public NewsOverviewVO getOverview() {
        if (mockProperties.isEnabled()) {
            return NewsMockDataFactory.mockNewsOverview();
        }
        NewsOverviewVO vo = new NewsOverviewVO();
        List<Map<String, Object>> attrCounts = newsEventMapper.countByAttr(null, null);
        long total = 0, positive = 0, negative = 0, neutral = 0;
        for (Map<String, Object> row : attrCounts) {
            String attr = String.valueOf(row.get("attr"));
            long cnt = ((Number) row.get("cnt")).longValue();
            total += cnt;
            switch (attr) {
                case "利好" -> positive = cnt;
                case "利空" -> negative = cnt;
                default -> neutral = cnt;
            }
        }
        vo.setTotal(total);
        vo.setPositive(positive);
        vo.setNegative(negative);
        vo.setNeutral(neutral);

        List<Map<String, Object>> trends = newsEventMapper.trendBySubject(null, null);
        List<NewsOverviewVO.SectorTrend> sectorTrends = new ArrayList<>();
        for (Map<String, Object> row : trends) {
            NewsOverviewVO.SectorTrend t = new NewsOverviewVO.SectorTrend();
            t.setSubject(String.valueOf(row.get("subject")));
            long pos = ((Number) row.getOrDefault("positive", 0)).longValue();
            long neg = ((Number) row.getOrDefault("negative", 0)).longValue();
            long neu = ((Number) row.getOrDefault("neutral", 0)).longValue();
            t.setPositive(pos);
            t.setNegative(neg);
            t.setNeutral(neu);
            if (pos > neg) {
                t.setTrend("看多");
            } else if (neg > pos) {
                t.setTrend("看空");
            } else {
                t.setTrend("中性");
            }
            sectorTrends.add(t);
        }
        sectorTrends.sort(Comparator.comparing(NewsOverviewVO.SectorTrend::getSubject));
        vo.setSectorTrends(sectorTrends);
        return vo;
    }

    @Override
    public List<Map<String, Object>> getSectorBarData() {
        if (mockProperties.isEnabled()) {
            return NewsMockDataFactory.mockSectorBar();
        }
        List<Map<String, Object>> rows = newsEventMapper.countBySubject(null, null, null);
        Map<String, Map<String, Object>> merged = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            String subject = String.valueOf(row.get("subject"));
            String attr = String.valueOf(row.get("attr"));
            long cnt = ((Number) row.get("cnt")).longValue();
            merged.computeIfAbsent(subject, k -> {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("subject", subject);
                m.put("positive", 0);
                m.put("negative", 0);
                m.put("neutral", 0);
                return m;
            });
            Map<String, Object> target = merged.get(subject);
            switch (attr) {
                case "利好" -> target.put("positive", cnt);
                case "利空" -> target.put("negative", cnt);
                default -> target.put("neutral", cnt);
            }
        }
        return new ArrayList<>(merged.values());
    }

    @Override
    public List<Map<String, Object>> getTrendData() {
        if (mockProperties.isEnabled()) {
            return NewsMockDataFactory.mockTrend();
        }
        List<Map<String, Object>> rows = newsEventMapper.countByDate(null, null, null);
        Map<String, Map<String, Object>> merged = new LinkedHashMap<>();
        for (Map<String, Object> row : rows) {
            String date = String.valueOf(row.get("date_str"));
            String attr = String.valueOf(row.get("attr"));
            long cnt = ((Number) row.get("cnt")).longValue();
            merged.computeIfAbsent(date, k -> {
                Map<String, Object> m = new LinkedHashMap<>();
                m.put("date", date);
                m.put("positive", 0);
                m.put("negative", 0);
                return m;
            });
            Map<String, Object> target = merged.get(date);
            if ("利好".equals(attr)) {
                target.put("positive", cnt);
            } else if ("利空".equals(attr)) {
                target.put("negative", cnt);
            }
        }
        return new ArrayList<>(merged.values());
    }

    @Override
    public List<String> listSubjects() {
        if (mockProperties.isEnabled()) {
            return NewsMockDataFactory.mockSubjects();
        }
        LambdaQueryWrapper<NewsEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(NewsEvent::getSubject).isNotNull(NewsEvent::getSubject).groupBy(NewsEvent::getSubject);
        List<NewsEvent> list = newsEventMapper.selectList(wrapper);
        return list.stream().map(NewsEvent::getSubject).filter(s -> s != null && !s.isBlank())
                .distinct().sorted().toList();
    }

    @Override
    public List<String> listSources() {
        if (mockProperties.isEnabled()) {
            return NewsMockDataFactory.mockSources();
        }
        LambdaQueryWrapper<NewsEvent> wrapper = new LambdaQueryWrapper<>();
        wrapper.select(NewsEvent::getSource).isNotNull(NewsEvent::getSource).groupBy(NewsEvent::getSource);
        List<NewsEvent> list = newsEventMapper.selectList(wrapper);
        return list.stream().map(NewsEvent::getSource).filter(s -> s != null && !s.isBlank())
                .distinct().sorted().toList();
    }

    @Override
    public boolean saveNews(NewsEvent news) {
        if (mockProperties.isEnabled()) {
            log.debug("[MOCK] 模拟保存新闻, title={}", news.getTitle());
            return true;
        }
        return newsEventMapper.insert(news) > 0;
    }
}
