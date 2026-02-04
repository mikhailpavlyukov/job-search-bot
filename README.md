# Junior Java Vacancy Telegram Bot

Telegram бот для автоматичного пошуку та надсилання Junior Java вакансій з DOU.ua, Djinni.co, Work.ua та LinkedIn.

## Особливості

- Скрапінг 4 популярних сайтів з вакансіями
- Щоденна автоматична перевірка нових вакансій (об 9:00)
- Запобігання дублюванню вакансій через базу даних
- Команди `/start` та `/search` для ручного управління

## Вимоги

- Java 17+
- Maven
- Telegram Bot Token
- Chat ID

## Налаштування

### 1. Створення Telegram бота

1. Знайдіть @BotFather в Telegram
2. Надішліть `/newbot` та слідуйте інструкціям
3. Отримайте Bot Token та ім'я бота

### 2. Отримання Chat ID

1. Запустіть бота та надішліть `/start`
2. Перейдіть на `https://api.telegram.org/bot<TOKEN>/getUpdates`
3. Знайдіть `chat:id` у відповіді

### 3. Конфігурація

Відкрийте `src/main/resources/application.properties` та замініть:

```properties
telegram.bot.token=YOUR_BOT_TOKEN_HERE
telegram.bot.username=YOUR_BOT_USERNAME_HERE
telegram.chat.id=YOUR_CHAT_ID_HERE
```

## Запуск

```bash
cd junior-java-bot
mvn spring-boot:run
```

## Команди бота

- `/start` - Запуск бота
- `/search` - Ручний пошук нових вакансій

## Архітектура

- **Scraper сервіси**: DouScraper, DjinniScraper, WorkUaScraper, LinkedInScraper
- **TelegramBotService**: Управління ботом та надсилання повідомлень
- **VacancyScheduler**: Планувальник для щоденного запуску
- **VacancyRepository**: Робота з базою даних H2

## Примітки

- LinkedIn потребує авторизації, scraper може потребувати доопрацювання
- Сайти можуть змінювати HTML структуру, що потребує оновлення селекторів
- H2 база даних зберігається в пам'яті (для постійного зберігання використовуйте PostgreSQL/MySQL)
