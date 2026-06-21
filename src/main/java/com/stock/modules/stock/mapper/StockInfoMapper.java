package com.stock.modules.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stock.modules.stock.entity.StockInfo;
import org.apache.ibatis.annotations.Mapper;

/**
 * 股票基本信息 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface StockInfoMapper extends BaseMapper<StockInfo> {
}
