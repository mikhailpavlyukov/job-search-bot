package com.telegram.bot.service;

import com.telegram.bot.model.Vacancy;
import com.telegram.bot.repository.VacancyRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.List;

@Service
public class TelegramBotService extends TelegramLongPollingBot {

    @Value("${telegram.bot.token}")
    private String botToken;

    @Value("${telegram.bot.username}")
    private String botUsername;

    @Value("${telegram.chat.id}")
    private Long chatId;

    private final VacancyRepository vacancyRepository;
    private final DouScraper douScraper;
    private final DjinniScraper djinniScraper;
    private final WorkUaScraper workUaScraper;
    private final LinkedInScraper linkedInScraper;

    public TelegramBotService(VacancyRepository vacancyRepository, DouScraper douScraper, 
                            DjinniScraper djinniScraper, WorkUaScraper workUaScraper,
                            LinkedInScraper linkedInScraper) {
        this.vacancyRepository = vacancyRepository;
        this.douScraper = douScraper;
        this.djinniScraper = djinniScraper;
        this.workUaScraper = workUaScraper;
        this.linkedInScraper = linkedInScraper;
    }

    @Override
    public void onUpdateReceived(Update update) {
        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            
            if (messageText.equals("/start")) {
                sendMessage("Привіт! Я шукаю Junior Java вакансії. Нові вакансії будуть надсилатися щодня.", chatId);
            } else if (messageText.equals("/search")) {
                searchAndSendVacancies();
            }
        }
    }

    public void searchAndSendVacancies() {
        StringBuilder message = new StringBuilder("🔍 Нові вакансії Junior Java:\n\n");

        List<Object> scrapers = List.of(douScraper, djinniScraper, workUaScraper, linkedInScraper);
        
        for (Object scraper : scrapers) {
            try {
                List<Vacancy> vacancies;
                
                if (scraper instanceof DouScraper) {
                    vacancies = ((DouScraper) scraper).scrapeVacancies();
                } else if (scraper instanceof DjinniScraper) {
                    vacancies = ((DjinniScraper) scraper).scrapeVacancies();
                } else if (scraper instanceof WorkUaScraper) {
                    vacancies = ((WorkUaScraper) scraper).scrapeVacancies();
                } else if (scraper instanceof LinkedInScraper) {
                    vacancies = ((LinkedInScraper) scraper).scrapeVacancies();
                } else {
                    continue;
                }
                
                for (Vacancy vacancy : vacancies) {
                    if (!vacancyRepository.existsByUrl(vacancy.getUrl())) {
                        vacancyRepository.save(vacancy);
                        
                        message.append("📌 ").append(vacancy.getTitle()).append("\n");
                        message.append("🏢 ").append(vacancy.getCompany()).append("\n");
                        message.append("🔗 ").append(vacancy.getUrl()).append("\n");
                        message.append("📍 ").append(vacancy.getSource()).append("\n\n");
                        
                        sendMessage(message.toString(), chatId);
                        message.setLength(0);
                    }
                }
            } catch (Exception e) {
                System.err.println("Error during scraping: " + e.getMessage());
            }
        }
    }

    private void sendMessage(String text, Long chatId) {
        SendMessage message = new SendMessage();
        message.setChatId(chatId.toString());
        message.setText(text);
        
        try {
            execute(message);
        } catch (TelegramApiException e) {
            System.err.println("Error sending message: " + e.getMessage());
        }
    }

    @Override
    public String getBotUsername() {
        return botUsername;
    }

    @Override
    public String getBotToken() {
        return botToken;
    }
}
