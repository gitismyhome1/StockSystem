package com.stock.modules.stock.service;

import com.stock.modules.stock.dto.request.StockRankingRequest;
import com.stock.modules.stock.vo.IndexQuoteVO;
import com.stock.modules.stock.vo.SectorQuoteVO;
import com.stock.modules.stock.vo.StockRankingVO;

import java.util.List;

/**
 * 股票 Service
 *
 * @author stock-team
 */
public interface StockService {

    /**
     * 获取指数总览（上证、深证、创业板、科创50等11个指数）
     */
    List<IndexQuoteVO> listIndexQuotes();

    /**
     * 获取市场热榜
     */
    List<StockRankingVO> listStockRanking(StockRankingRequest request);

    /**
     * 获取热点板块排行
     */
    List<SectorQuoteVO> listSectorRanking(Integer limit);
}
