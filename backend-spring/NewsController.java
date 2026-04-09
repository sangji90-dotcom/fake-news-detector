package com.example.newsapi.controller;

import com.example.newsapi.service.AutoCrawlerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class NewsController {

    private final AutoCrawlerService crawler;

    public NewsController(AutoCrawlerService crawler) {
        this.crawler = crawler;
    }

    /**
     * ✅ 네이버 뉴스 URL을 입력받아 크롤링
     * 예: http://localhost:8080/crawl?url=https://n.news.naver.com/article/005/0001703479
     */
    @GetMapping("/crawl")
    public String crawlNaver(@RequestParam String url) {
        return crawler.crawlNaverNews(url);
    }
}