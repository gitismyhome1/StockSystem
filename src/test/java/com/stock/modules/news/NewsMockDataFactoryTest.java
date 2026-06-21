package com.stock.modules.news;

import com.stock.modules.news.mock.NewsMockDataFactory;
import com.stock.modules.news.vo.NewsOverviewVO;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class NewsMockDataFactoryTest {

    @Test
    void testMockNewsReturnsRequestedSize() {
        List<com.stock.modules.news.dto.response.NewsResponse> list = NewsMockDataFactory.mockNews(30);
        assertEquals(30, list.size());
    }

    @Test
    void testOverviewHasSums() {
        NewsOverviewVO vo = NewsMockDataFactory.mockNewsOverview();
        assertEquals(vo.getPositive() + vo.getNegative() + vo.getNeutral(), vo.getTotal());
    }

    @Test
    void testTrendReturnsNonEmpty() {
        List<Map<String, Object>> trend = NewsMockDataFactory.mockTrend();
        assertEquals(14, trend.size());
    }
}
