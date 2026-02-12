# tg-bot

Telegram-бот для управления напоминаниями с поддержкой часовых поясов и повторяющихся событий.

## Стек

- **Язык**: Kotlin 2.0 / JVM 21
- **Фреймворк**: Spring Boot 3.x
- **Telegram SDK**: [java-telegram-bot-api](https://github.com/pengrad/java-telegram-bot-api)
- **БД**: PostgreSQL 16
- **Миграции**: Flyway
- **Сборка**: Gradle (Kotlin DSL)
- **Деплой**: Docker, Recreate-стратегия

## Архитектура

```
handler/       — обработчики команд и callback-запросов Telegram
service/       — бизнес-логика (напоминания, пользователи, доставка)
scheduler/     — scheduled-задачи (отправка напоминаний, очистка 90 дней)
repository/    — Spring Data JPA репозитории
model/         — JPA-сущности (User, Reminder, Delivery)
config/        — конфигурация бота, rate limiter, планировщик
bot/           — инициализация Telegram-бота и диспетчеризация
```

## Ключевые решения

| Решение | Выбор |
|---|---|
| Хранение TZ | IANA timezone на уровне пользователя |
| Повторяющиеся напоминания | `next_run_utc` + `recurrence` правило + TZ пользователя |
| Смена TZ | Автоматический пересчёт всех `next_run_utc` |
| Rate limit Telegram | 1 сообщение/сек на чат |
| 429 retry | Одна повторная попытка с `retry_after` |
| Очистка данных | COMPLETED-напоминания + deliveries старше 90 дней |
| Завершение при деплое | Немедленное (SIGTERM), без graceful drain |
| Выбор даты | Быстрые кнопки: Сегодня / Завтра / Послезавтра / день недели |
| Выбор TZ | 10–15 популярных зон + ручной ввод |

## Запуск

```bash
# Локально
./gradlew bootRun

# Docker
docker build -t tg-bot .
docker run --env-file .env tg-bot
```

## Переменные окружения

| Переменная | Описание |
|---|---|
| `TELEGRAM_BOT_TOKEN` | Токен Telegram-бота |
| `SPRING_DATASOURCE_URL` | JDBC URL PostgreSQL |
| `SPRING_DATASOURCE_USERNAME` | Имя пользователя БД |
| `SPRING_DATASOURCE_PASSWORD` | Пароль БД |
