package com.stock.modules.stock.controller;

import com.stock.common.result.Result;
import com.stock.modules.stock.dto.request.StockRankingRequest;
import com.stock.modules.stock.service.StockService;
import com.stock.modules.stock.vo.IndexQuoteVO;
import com.stock.modules.stock.vo.SectorQuoteVO;
import com.stock.modules.stock.vo.StockRankingVO;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * 股票 Controller
 *
 * @author stock-team
 */
@Tag(name = "股票接口")
@RestController
@RequestMapping("/v1/stock")
@RequiredArgsConstructor
public class StockController {

    private final StockService stockService;

    @Operation(summary = "股票总览（11个核心指数）")
    @GetMapping("/index/overview")
    public Result<List<IndexQuoteVO>> indexOverview() {
        return Result.success(stockService.listIndexQuotes());
    }

    @Operation(summary = "市场热榜排行（按涨幅）")
    @GetMapping("/ranking")
    public Result<List<StockRankingVO>> ranking(@RequestParam(defaultValue = "GAIN") String rankType,
                                                @RequestParam(defaultValue = "20") Integer limit) {
        StockRankingRequest req = new StockRankingRequest();
        req.setRankType(rankType);
        req.setLimit(limit);
        return Result.success(stockService.listStockRanking(req));
    }

    @Operation(summary = "热点板块排行")
    @GetMapping("/sector/ranking")
    public Result<List<SectorQuoteVO>> sectorRanking(@RequestParam(defaultValue = "20") Integer limit) {
        return Result.success(stockService.listSectorRanking(limit));
    }
}
