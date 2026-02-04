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
public class DouScraper {

    public List<Vacancy> scrapeVacancies() {
        List<Vacancy> vacancies = new ArrayList<>();
        
        try {
            Document doc = Jsoup.connect("https://jobs.dou.ua/vacancies/?category=Java&exp=0-1")
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            Elements jobElements = doc.select(".vacancy");
            
            for (Element job : jobElements) {
                String title = job.select(".title a").text();
                String company = job.select(".company").text();
                String url = job.select(".title a").attr("href");
                String description = job.select(".sh-info").text();

                if (!title.isEmpty() && !company.isEmpty()) {
                    vacancies.add(new Vacancy(title, company, url, "DOU.ua", description));
                }
            }
        } catch (Exception e) {
            System.err.println("Error scraping DOU.ua: " + e.getMessage());
        }

        return vacancies;
    }
}
