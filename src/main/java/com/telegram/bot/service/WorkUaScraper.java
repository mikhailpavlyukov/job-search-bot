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
public class WorkUaScraper {

    public List<Vacancy> scrapeVacancies() {
        List<Vacancy> vacancies = new ArrayList<>();
        
        try {
            Document doc = Jsoup.connect("https://www.work.ua/jobs-java/?advs=1")
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            Elements jobElements = doc.select(".job-link");
            
            for (Element job : jobElements) {
                String title = job.select("h2").text();
                String company = job.select(".add-left").text();
                String url = "https://www.work.ua" + job.attr("href");
                String description = job.select(".mb-0").text();

                if (!title.isEmpty() && !company.isEmpty()) {
                    vacancies.add(new Vacancy(title, company, url, "Work.ua", description));
                }
            }
        } catch (Exception e) {
            System.err.println("Error scraping Work.ua: " + e.getMessage());
        }

        return vacancies;
    }
}
