package com.example.newsapi.service;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.springframework.stereotype.Service;

@Service
public class AutoCrawlerService {

    /**
     * ✅ 네이버 뉴스 전용 크롤러
     * URL을 받아서 기사 제목과 본문을 추출
     */
    public String crawlNaverNews(String url) {
        if (url == null || !url.contains("n.news.naver.com")) {
            return "❌ 유효하지 않은 네이버 뉴스 주소입니다.";
        }

        try {
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64)")
                    .referrer("https://www.google.com/")
                    .timeout(8000)
                    .get();

            // ✅ 제목 추출
            String title = doc.select("h2.media_end_head_headline, h1#title_area, meta[property=og:title]").text();

            // ✅ 본문 추출
            String content = doc.select("div#dic_area, div.article_body, div[itemprop=articleBody]").text();

            if (title.isEmpty() || content.isEmpty()) {
                return "⚠️ 기사 본문을 찾을 수 없습니다. 페이지 구조가 변경된 것 같습니다.";
            }

            return "📰 제목: " + title + "\n\n" +
                   "📄 본문: " + content.substring(0, Math.min(content.length(), 1000)) + "...";

        } catch (Exception e) {
            return "❌ 크롤링 중 오류 발생: " + e.getMessage();
        }
    }
}
