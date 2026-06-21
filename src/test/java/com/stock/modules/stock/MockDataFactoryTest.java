package com.stock.modules.stock;

import com.stock.modules.stock.mock.MockDataFactory;
import com.stock.modules.stock.vo.IndexQuoteVO;
import com.stock.modules.stock.vo.SectorQuoteVO;
import com.stock.modules.stock.vo.StockRankingVO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * 模拟数据工厂的稳定性测试
 */
class MockDataFactoryTest {

    @Test
    void testMockIndexQuotesShouldReturnFixedSize() {
        List<IndexQuoteVO> list = MockDataFactory.mockIndexQuotes();
        assertEquals(11, list.size());
        list.forEach(q -> {
            assertNotNull(q.getIndexName());
            assertNotNull(q.getIndexCode());
            assertNotNull(q.getCurrentPoint());
        });
    }

    @Test
    void testMockStockRankingsShouldBeSortedByChangePercent() {
        List<StockRankingVO> list = MockDataFactory.mockStockRankings("GAIN", 20);
        assertTrue(list.size() > 0);
        for (int i = 0; i < list.size() - 1; i++) {
            assertTrue(list.get(i).getChangePercent().doubleValue()
                    >= list.get(i + 1).getChangePercent().doubleValue(),
                    "GAIN榜应按涨跌幅降序");
        }
    }

    @Test
    void testMockSectorRankingsShouldBeSortedByChangePercent() {
        List<SectorQuoteVO> list = MockDataFactory.mockSectorRankings(10);
        assertTrue(list.size() > 0);
        for (int i = 0; i < list.size() - 1; i++) {
            assertTrue(list.get(i).getChangePercent().doubleValue()
                    >= list.get(i + 1).getChangePercent().doubleValue());
        }
    }
}
