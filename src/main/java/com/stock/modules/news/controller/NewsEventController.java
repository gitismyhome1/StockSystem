package com.stock.modules.news.controller;

import com.stock.common.result.PageResult;
import com.stock.common.result.Result;
import com.stock.modules.news.dto.request.NewsQueryRequest;
import com.stock.modules.news.dto.response.NewsResponse;
import com.stock.modules.news.entity.NewsEvent;
import com.stock.modules.news.service.NewsEventService;
import com.stock.modules.news.vo.NewsOverviewVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Map;

/**
 * 新闻 Controller
 *
 * @author stock-team
 */
@Tag(name = "新闻接口")
@RestController
@RequestMapping("/v1/news")
@RequiredArgsConstructor
public class NewsEventController {

    private final NewsEventService newsEventService;

    @Operation(summary = "分页查询新闻（全局查询）")
    @PostMapping("/page")
    public Result<PageResult<NewsResponse>> pageNews(@Valid @RequestBody NewsQueryRequest request) {
        return Result.success(newsEventService.pageNews(request));
    }

    @Operation(summary = "新闻总览")
    @GetMapping("/overview")
    public Result<NewsOverviewVO> overview() {
        return Result.success(newsEventService.getOverview());
    }

    @Operation(summary = "柱状图：各领域利空/利好新闻数")
    @GetMapping("/chart/sector-bar")
    public Result<List<Map<String, Object>>> sectorBar() {
        return Result.success(newsEventService.getSectorBarData());
    }

    @Operation(summary = "走势图：近期各领域走势")
    @GetMapping("/chart/trend")
    public Result<List<Map<String, Object>>> trendChart() {
        return Result.success(newsEventService.getTrendData());
    }

    @Operation(summary = "领域下拉列表")
    @GetMapping("/subjects")
    public Result<List<String>> subjects() {
        return Result.success(newsEventService.listSubjects());
    }

    @Operation(summary = "新闻来源下拉列表")
    @GetMapping("/sources")
    public Result<List<String>> sources() {
        return Result.success(newsEventService.listSources());
    }

    @Operation(summary = "新增新闻")
    @PostMapping
    public Result<Boolean> addNews(@RequestBody NewsEvent news) {
        return Result.success(newsEventService.saveNews(news));
    }

    @Operation(summary = "简单查询（GET 方式）")
    @GetMapping("/search")
    public Result<PageResult<NewsResponse>> search(@RequestParam(required = false) String source,
                                                   @RequestParam(required = false) String newsAttr,
                                                   @RequestParam(required = false) String keyword,
                                                   @RequestParam(defaultValue = "1") Long current,
                                                   @RequestParam(defaultValue = "20") Long size) {
        NewsQueryRequest req = new NewsQueryRequest();
        req.setSource(source);
        req.setNewsAttr(newsAttr);
        req.setKeyword(keyword);
        req.setCurrent(current);
        req.setSize(size);
        return Result.success(newsEventService.pageNews(req));
    }
}
