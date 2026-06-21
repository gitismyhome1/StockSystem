package com.stock.modules.stock.mock;

import com.stock.modules.news.dto.response.NewsResponse;
import com.stock.modules.news.vo.NewsOverviewVO;
import com.stock.modules.stock.vo.IndexQuoteVO;
import com.stock.modules.stock.vo.SectorQuoteVO;
import com.stock.modules.stock.vo.StockRankingVO;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * 模拟数据生成器
 * <p>
 * 用于无数据库场景下的前端联调，生成稳定可复现的演示数据。
 *
 * @author stock-team
 */
public class MockDataFactory {

    private static final Random RANDOM = new Random(42);
    private static final DateTimeFormatter DTF = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private static final String[] INDEX_CODES = {
            "000001", "399001", "399006", "000688", "899050",
            "000689", "000903", "000300", "000852", "000016", "399330"
    };
    private static final String[] INDEX_NAMES = {
            "上证指数", "深证成指", "创业板指", "科创50", "北证50",
            "科创综指", "中证A500", "沪深300", "中证1000", "上证50", "深证100"
    };
    private static final String[] INDEX_TYPES = {
            "SH", "SZ", "SZ", "SH", "OTHER",
            "SH", "CSI", "CSI", "CSI", "SH", "SZ"
    };
    private static final BigDecimal[] INDEX_BASES = {
            new BigDecimal("3120.45"), new BigDecimal("9850.20"), new BigDecimal("1880.50"),
            new BigDecimal("950.30"), new BigDecimal("1100.85"), new BigDecimal("1280.66"),
            new BigDecimal("3650.18"), new BigDecimal("3520.42"), new BigDecimal("5680.15"),
            new BigDecimal("2580.32"), new BigDecimal("2980.78")
    };

    private static final String[] SECTOR_CODES = {
            "BK0438", "BK0450", "BK0475", "BK0445", "BK0455",
            "BK0460", "BK0465", "BK0470", "BK0480", "BK0485"
    };
    private static final String[] SECTOR_NAMES = {
            "半导体", "新能源汽车", "人工智能", "医药生物", "券商概念",
            "光伏", "锂电池", "银行", "消费电子", "煤炭"
    };
    private static final String[] SECTOR_TYPES = {
            "INDUSTRY", "CONCEPT", "CONCEPT", "INDUSTRY", "CONCEPT",
            "INDUSTRY", "INDUSTRY", "INDUSTRY", "INDUSTRY", "INDUSTRY"
    };
    private static final String[] LEADER_STOCKS = {
            "中芯国际", "宁德时代", "科大讯飞", "恒瑞医药", "东方财富",
            "隆基绿能", "亿纬锂能", "招商银行", "立讯精密", "中国神华"
    };
    private static final String[] LEADER_CODES = {
            "688981", "300750", "002230", "600276", "300059",
            "601012", "300014", "600036", "002475", "601088"
    };

    private static final String[] STOCK_NAMES = {
            "招商银行", "宁德时代", "贵州茅台", "中国平安", "隆基绿能",
            "比亚迪", "中芯国际", "立讯精密", "五粮液", "恒瑞医药",
            "科大讯飞", "东方财富", "美的集团", "海康威视", "迈瑞医疗",
            "中信证券", "伊利股份", "兴业银行", "顺丰控股", "京东方A"
    };
    private static final String[] STOCK_CODES = {
            "600036", "300750", "600519", "601318", "601012",
            "002594", "688981", "002475", "000858", "600276",
            "002230", "300059", "000333", "002415", "300760",
            "600030", "600887", "601166", "002352", "000725"
    };
    private static final String[] INDUSTRIES = {
            "银行", "新能源", "白酒", "保险", "光伏",
            "汽车", "半导体", "消费电子", "白酒", "医药",
            "人工智能", "券商", "家电", "安防", "医疗器械",
            "券商", "食品饮料", "银行", "物流", "面板"
    };

    private static final String[] SOURCES = {"财联社", "东方财富", "新浪财经", "上海证券报", "证券时报", "21世纪经济报道"};
    private static final String[] SUBJECTS = {"半导体", "新能源汽车", "人工智能", "医药生物", "券商", "光伏", "银行", "白酒", "消费", "煤炭"};
    private static final String[] SCALES = {"全球", "全国", "区域", "行业", "企业"};
    private static final String[] ATTRS = {"利好", "利空", "无属性"};

    public static List<IndexQuoteVO> mockIndexQuotes() {
        LocalDateTime now = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0);
        List<IndexQuoteVO> list = new ArrayList<>();
        for (int i = 0; i < INDEX_CODES.length; i++) {
            BigDecimal base = INDEX_BASES[i];
            double ratio = (RANDOM.nextDouble() - 0.45) * 0.04;
            BigDecimal changePoint = base.multiply(BigDecimal.valueOf(ratio)).setScale(4, RoundingMode.HALF_UP);
            BigDecimal changePercent = BigDecimal.valueOf(ratio * 100).setScale(4, RoundingMode.HALF_UP);
            BigDecimal current = base.add(changePoint);

            IndexQuoteVO v = new IndexQuoteVO();
            v.setIndexName(INDEX_NAMES[i]);
            v.setIndexCode(INDEX_CODES[i]);
            v.setCurrentPoint(current);
            v.setChangePoint(changePoint);
            v.setChangePercent(changePercent);
            v.setTurnover(BigDecimal.valueOf(100 + RANDOM.nextDouble() * 800).setScale(2, RoundingMode.HALF_UP));
            v.setOpenPoint(base.subtract(BigDecimal.valueOf(RANDOM.nextDouble() * 10)));
            v.setHighPoint(current.add(BigDecimal.valueOf(RANDOM.nextDouble() * 25)));
            v.setLowPoint(current.subtract(BigDecimal.valueOf(RANDOM.nextDouble() * 25)));
            v.setPreviousClose(base);
            v.setQuoteTime(now);
            list.add(v);
        }
        return list;
    }

    public static List<StockRankingVO> mockStockRankings(String rankType, int limit) {
        LocalDateTime now = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0);
        List<StockRankingVO> list = new ArrayList<>();
        int n = Math.min(limit, STOCK_CODES.length);
        for (int i = 0; i < n; i++) {
            StockRankingVO v = new StockRankingVO();
            v.setRankOrder(i + 1);
            v.setStockCode(STOCK_CODES[i]);
            v.setStockName(STOCK_NAMES[i]);
            BigDecimal price = BigDecimal.valueOf(10 + RANDOM.nextDouble() * 200).setScale(3, RoundingMode.HALF_UP);
            BigDecimal changePercent = BigDecimal.valueOf((RANDOM.nextDouble() * 19.9) - 2.0).setScale(4, RoundingMode.HALF_UP);
            BigDecimal changePrice = price.multiply(changePercent).divide(BigDecimal.valueOf(100), 3, RoundingMode.HALF_UP);
            v.setCurrentPrice(price);
            v.setChangePercent(changePercent);
            v.setChangePrice(changePrice);
            v.setTurnover(BigDecimal.valueOf(1_0000_0000 + RANDOM.nextDouble() * 50_0000_0000).setScale(2, RoundingMode.HALF_UP));
            v.setTurnoverRate(BigDecimal.valueOf(RANDOM.nextDouble() * 15).setScale(4, RoundingMode.HALF_UP));
            v.setIndustry(INDUSTRIES[i]);
            v.setLimitUpTimes(RANDOM.nextInt(4));
            v.setQuoteTime(now);
            list.add(v);
        }
        if ("GAIN".equalsIgnoreCase(rankType)) {
            list.sort((a, b) -> Double.compare(b.getChangePercent().doubleValue(), a.getChangePercent().doubleValue()));
            for (int i = 0; i < list.size(); i++) {
                list.get(i).setRankOrder(i + 1);
            }
        }
        return list;
    }

    public static List<SectorQuoteVO> mockSectorRankings(int limit) {
        LocalDateTime now = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0);
        List<SectorQuoteVO> list = new ArrayList<>();
        int n = Math.min(limit, SECTOR_CODES.length);
        for (int i = 0; i < n; i++) {
            SectorQuoteVO v = new SectorQuoteVO();
            v.setSectorCode(SECTOR_CODES[i]);
            v.setSectorName(SECTOR_NAMES[i]);
            v.setSectorType(SECTOR_TYPES[i]);
            BigDecimal changePercent = BigDecimal.valueOf((RANDOM.nextDouble() * 8) - 3).setScale(4, RoundingMode.HALF_UP);
            v.setChangePercent(changePercent);
            v.setChangePoint(changePercent.multiply(BigDecimal.valueOf(10)).setScale(4, RoundingMode.HALF_UP));
            v.setCurrentPoint(BigDecimal.valueOf(1000 + RANDOM.nextDouble() * 3000).setScale(4, RoundingMode.HALF_UP));
            v.setAdvanceStocks(20 + RANDOM.nextInt(60));
            v.setDeclineStocks(5 + RANDOM.nextInt(30));
            v.setLimitUpStocks(RANDOM.nextInt(8));
            v.setLimitDownStocks(RANDOM.nextInt(3));
            v.setTurnover(BigDecimal.valueOf(10_0000_0000 + RANDOM.nextDouble() * 100_0000_0000).setScale(2, RoundingMode.HALF_UP));
            v.setLeaderStock(LEADER_STOCKS[i]);
            v.setLeaderChange(BigDecimal.valueOf(RANDOM.nextDouble() * 10).setScale(4, RoundingMode.HALF_UP));
            v.setMarketStatus(changePercent.doubleValue() > 0 ? "红盘" : (changePercent.doubleValue() < 0 ? "绿盘" : "平盘"));
            v.setQuoteTime(now);
            list.add(v);
        }
        list.sort((a, b) -> Double.compare(b.getChangePercent().doubleValue(), a.getChangePercent().doubleValue()));
        return list;
    }

    public static List<NewsResponse> mockNews(int size) {
        List<NewsResponse> list = new ArrayList<>();
        LocalDateTime base = LocalDateTime.now();
        for (int i = 0; i < size; i++) {
            NewsResponse n = new NewsResponse();
            n.setId((long) (i + 1));
            n.setSource(SOURCES[RANDOM.nextInt(SOURCES.length)]);
            n.setTitle("示例新闻标题 #" + (i + 1) + "：" + SUBJECTS[RANDOM.nextInt(SUBJECTS.length)] + "行业动态");
            n.setSubject(SUBJECTS[RANDOM.nextInt(SUBJECTS.length)]);
            n.setEvent("行业发生重要事件，监管部门发布新政策，影响范围广泛");
            n.setEventCreatedAt(base.minusHours(i * 3L));
            n.setDuration(RANDOM.nextInt(30) + 1 + "天");
            n.setScale(SCALES[RANDOM.nextInt(SCALES.length)]);
            n.setReason("市场需求变化、政策推动、技术突破");
            n.setEffect("短期提振板块情绪，中期影响产业链供需");
            n.setNewsAttr(ATTRS[RANDOM.nextInt(ATTRS.length)]);
            n.setWebUrl("https://example.com/news/" + (i + 1));
            list.add(n);
        }
        return list;
    }

    public static NewsOverviewVO mockNewsOverview() {
        NewsOverviewVO vo = new NewsOverviewVO();
        long total = 128;
        long positive = 56;
        long negative = 38;
        long neutral = total - positive - negative;
        vo.setTotal(total);
        vo.setPositive(positive);
        vo.setNegative(negative);
        vo.setNeutral(neutral);

        List<NewsOverviewVO.SectorTrend> trends = new ArrayList<>();
        for (String s : SUBJECTS) {
            NewsOverviewVO.SectorTrend t = new NewsOverviewVO.SectorTrend();
            t.setSubject(s);
            t.setPositive((long) (RANDOM.nextInt(15) + 1));
            t.setNegative((long) (RANDOM.nextInt(12) + 1));
            t.setNeutral((long) (RANDOM.nextInt(8)));
            t.setTrend(t.getPositive() > t.getNegative() ? "看多" : (t.getNegative() > t.getPositive() ? "看空" : "中性"));
            trends.add(t);
        }
        vo.setSectorTrends(trends);
        return vo;
    }

    public static List<Map<String, Object>> mockSectorBar() {
        List<Map<String, Object>> list = new ArrayList<>();
        for (String s : SUBJECTS) {
            Map<String, Object> m = new LinkedHashMap<>();
            m.put("subject", s);
            m.put("positive", RANDOM.nextInt(20) + 1);
            m.put("negative", RANDOM.nextInt(15) + 1);
            m.put("neutral", RANDOM.nextInt(8));
            list.add(m);
        }
        return list;
    }

    public static List<Map<String, Object>> mockTrend() {
        List<Map<String, Object>> list = new ArrayList<>();
        LocalDate today = LocalDate.now();
        for (int i = 13; i >= 0; i--) {
            Map<String, Object> m = new LinkedHashMap<>();
            String date = today.minusDays(i).format(DF);
            m.put("date", date);
            m.put("positive", RANDOM.nextInt(30) + 5);
            m.put("negative", RANDOM.nextInt(20) + 3);
            list.add(m);
        }
        return list;
    }

    public static List<String> mockSubjects() {
        return Arrays.asList(SUBJECTS);
    }

    public static List<String> mockSources() {
        return Arrays.asList(SOURCES);
    }
}
