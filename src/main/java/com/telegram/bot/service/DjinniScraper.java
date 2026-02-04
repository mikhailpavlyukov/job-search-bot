package com.telegram.bot.service;

import com.telegram.bot.model.Vacancy;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DjinniScraper {

    public List<Vacancy> scrapeVacancies() {
        List<Vacancy> vacancies = new ArrayList<>();
        
        try {
            Document doc = Jsoup.connect("https://djinni.co/jobs/?keyword=java+junior")
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            Elements jobElements = doc.select(".job-list-item");
            
            for (Element job : jobElements) {
                String title = job.select(".job-item-title a").text();
                String company = job.select(".company-name a").text();
                String url = "https://djinni.co" + job.select(".job-item-title a").attr("href");
                String description = job.select(".job-item-desc").text();

                if (!title.isEmpty() && !company.isEmpty()) {
                    vacancies.add(new Vacancy(title, company, url, "Djinni.co", description));
                }
            }
        } catch (Exception e) {
            System.err.println("Error scraping Djinni.co: " + e.getMessage());
        }

        return vacancies;
    }
}
