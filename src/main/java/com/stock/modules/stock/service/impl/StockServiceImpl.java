package com.stock.modules.stock.service.impl;

import com.stock.modules.stock.config.MockProperties;
import com.stock.modules.stock.dto.request.StockRankingRequest;
import com.stock.modules.stock.mapper.IndexQuoteMapper;
import com.stock.modules.stock.mapper.SectorQuoteMapper;
import com.stock.modules.stock.mapper.StockRankingMapper;
import com.stock.modules.stock.mock.MockDataFactory;
import com.stock.modules.stock.service.StockService;
import com.stock.modules.stock.vo.IndexQuoteVO;
import com.stock.modules.stock.vo.SectorQuoteVO;
import com.stock.modules.stock.vo.StockRankingVO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 股票 Service 实现
 *
 * @author stock-team
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StockServiceImpl implements StockService {

    private final IndexQuoteMapper indexQuoteMapper;
    private final StockRankingMapper stockRankingMapper;
    private final SectorQuoteMapper sectorQuoteMapper;
    private final MockProperties mockProperties;

    @Override
    public List<IndexQuoteVO> listIndexQuotes() {
        if (mockProperties.isEnabled()) {
            log.debug("[MOCK] 返回指数总览模拟数据");
            return MockDataFactory.mockIndexQuotes();
        }
        try {
            List<IndexQuoteVO> list = indexQuoteMapper.selectLatestQuotes();
            return list == null ? Collections.emptyList() : list;
        } catch (Exception e) {
            log.warn("查询指数行情失败, 返回空列表: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    @Override
    public List<StockRankingVO> listStockRanking(StockRankingRequest request) {
        if (mockProperties.isEnabled()) {
            log.debug("[MOCK] 返回股票热榜模拟数据, rankType={}", request.getRankType());
            return MockDataFactory.mockStockRankings(request.getRankType(), request.getLimit());
        }
        try {
            List<StockRankingVO> list = stockRankingMapper.selectLatestRanking(
                    request.getRankType(), request.getLimit());
            return list == null ? Collections.emptyList() : list;
        } catch (Exception e) {
            log.warn("查询股票热榜失败, 返回空列表: {}", e.getMessage());
            return Collections.emptyList();
        }
    }

    @Override
    public List<SectorQuoteVO> listSectorRanking(Integer limit) {
        if (mockProperties.isEnabled()) {
            log.debug("[MOCK] 返回板块行情模拟数据");
            return MockDataFactory.mockSectorRankings(limit == null ? 20 : limit);
        }
        try {
            List<SectorQuoteVO> list = sectorQuoteMapper.selectLatestSectorRanking(limit);
            return list == null ? Collections.emptyList() : list;
        } catch (Exception e) {
            log.warn("查询板块行情失败, 返回空列表: {}", e.getMessage());
            return Collections.emptyList();
        }
    }
}
