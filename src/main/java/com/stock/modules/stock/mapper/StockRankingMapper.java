package com.stock.modules.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stock.modules.stock.entity.StockRanking;
import com.stock.modules.stock.vo.StockRankingVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 股票排行 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface StockRankingMapper extends BaseMapper<StockRanking> {

    /**
     * 查询最新排行榜
     */
    List<StockRankingVO> selectLatestRanking(@Param("rankType") String rankType,
                                             @Param("limit") Integer limit);
}
