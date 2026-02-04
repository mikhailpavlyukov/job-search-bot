package com.telegram.bot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class JuniorJavaBotApplication {
    public static void main(String[] args) {
        SpringApplication.run(JuniorJavaBotApplication.class, args);
    }
}
