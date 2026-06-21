package com.stock.modules.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stock.modules.stock.entity.SectorQuote;
import com.stock.modules.stock.vo.SectorQuoteVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 板块行情 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface SectorQuoteMapper extends BaseMapper<SectorQuote> {

    /**
     * 查询最新板块排行
     */
    List<SectorQuoteVO> selectLatestSectorRanking(@Param("limit") Integer limit);
}
