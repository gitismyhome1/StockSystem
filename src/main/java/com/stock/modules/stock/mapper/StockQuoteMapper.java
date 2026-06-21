package com.stock.modules.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stock.modules.stock.entity.StockQuote;
import org.apache.ibatis.annotations.Mapper;

/**
 * 股票行情 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface StockQuoteMapper extends BaseMapper<StockQuote> {
}
