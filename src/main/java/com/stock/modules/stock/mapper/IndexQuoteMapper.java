package com.stock.modules.stock.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.stock.modules.stock.entity.IndexQuote;
import com.stock.modules.stock.vo.IndexQuoteVO;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 指数行情 Mapper
 *
 * @author stock-team
 */
@Mapper
public interface IndexQuoteMapper extends BaseMapper<IndexQuote> {

    /**
     * 查询最新指数行情（join index_info）
     */
    List<IndexQuoteVO> selectLatestQuotes();

    /**
     * 按 indexCode 查询最新行情
     */
    IndexQuoteVO selectLatestByCode(@Param("indexCode") String indexCode);
}
