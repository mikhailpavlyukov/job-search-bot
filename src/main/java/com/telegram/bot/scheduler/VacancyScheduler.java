package com.telegram.bot.scheduler;

import com.telegram.bot.service.TelegramBotService;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class VacancyScheduler {

    private final TelegramBotService botService;

    public VacancyScheduler(TelegramBotService botService) {
        this.botService = botService;
    }

    @Scheduled(fixedRate = 21600000)
    public void searchVacanciesDaily() {
        System.out.println("Starting vacancy search (every 6 hours)...");
        botService.searchAndSendVacancies();
        System.out.println("Vacancy search completed.");
    }
}
