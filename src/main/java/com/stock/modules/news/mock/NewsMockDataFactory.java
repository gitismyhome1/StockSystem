package com.stock.modules.news.mock;

import com.stock.modules.news.dto.response.NewsResponse;
import com.stock.modules.news.vo.NewsOverviewVO;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

/**
 * 新闻模拟数据生成器
 *
 * @author stock-team
 */
public class NewsMockDataFactory {

    private static final Random RANDOM = new Random(7);
    private static final DateTimeFormatter DF = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private static final String[] SOURCES = {"财联社", "东方财富", "新浪财经", "上海证券报", "证券时报", "21世纪经济报道", "第一财经", "经济观察报"};
    private static final String[] SUBJECTS = {"半导体", "新能源汽车", "人工智能", "医药生物", "券商", "光伏", "银行", "白酒", "消费电子", "煤炭"};
    private static final String[] SCALES = {"全球", "全国", "区域", "行业", "企业"};
    private static final String[] ATTRS = {"利好", "利空", "无属性"};

    public static List<NewsResponse> mockNews(int size) {
        List<NewsResponse> list = new ArrayList<>();
        LocalDateTime base = LocalDateTime.now();
        for (int i = 0; i < size; i++) {
            NewsResponse n = new NewsResponse();
            n.setId((long) (i + 1));
            n.setSource(SOURCES[RANDOM.nextInt(SOURCES.length)]);
            String subject = SUBJECTS[RANDOM.nextInt(SUBJECTS.length)];
            n.setTitle(subject + "行业重要动态：政策面与市场面" + (i + 1));
            n.setSubject(subject);
            n.setEvent("相关企业发布最新业绩公告，监管层出台新规");
            n.setEventCreatedAt(base.minusHours(i * 3L));
            n.setDuration((RANDOM.nextInt(30) + 1) + "天");
            n.setScale(SCALES[RANDOM.nextInt(SCALES.length)]);
            n.setReason("市场需求变化、政策推动、技术突破等多重因素叠加");
            n.setEffect("短期提振板块情绪，中期影响产业链供需平衡");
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
            t.setPositive((long) (RANDOM.nextInt(15) + 3));
            t.setNegative((long) (RANDOM.nextInt(12) + 1));
            t.setNeutral((long) (RANDOM.nextInt(8)));
            t.setTrend(t.getPositive() > t.getNegative() ? "看多"
                    : (t.getNegative() > t.getPositive() ? "看空" : "中性"));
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
            m.put("positive", RANDOM.nextInt(20) + 3);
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
