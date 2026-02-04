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
public class LinkedInScraper {

    public List<Vacancy> scrapeVacancies() {
        List<Vacancy> vacancies = new ArrayList<>();
        
        try {
            Document doc = Jsoup.connect("https://www.linkedin.com/jobs/search/?keywords=java%20junior")
                    .userAgent("Mozilla/5.0")
                    .timeout(10000)
                    .get();

            Elements jobElements = doc.select(".job-search-card");
            
            for (Element job : jobElements) {
                String title = job.select(".job-title").text();
                String company = job.select(".company-name").text();
                String url = job.select("a").attr("href");
                String description = job.select(".job-snippet").text();

                if (!title.isEmpty() && !company.isEmpty()) {
                    vacancies.add(new Vacancy(title, company, url, "LinkedIn", description));
                }
            }
        } catch (Exception e) {
            System.err.println("Error scraping LinkedIn: " + e.getMessage());
        }

        return vacancies;
    }
}
