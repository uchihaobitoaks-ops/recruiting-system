# Recruiting System

Микросервисная система управления процессом подбора персонала.

## Возможности

- Управление кандидатами.
- Управление собеседованиями.
- Отправка уведомлений.
- Единая точка входа через API Gateway.
- Хранение данных в PostgreSQL.
- Контейнеризация с Docker.

## Технологии

- Java 21
- Spring Boot
- Spring Cloud Gateway
- Maven
- PostgreSQL 16
- Docker и Docker Compose
- Git и GitHub
- GitHub Actions
- Trivy

## Структура проекта

```text
recruiting-system/
├── .github/workflows/
│   ├── ci.yml
│   └── security.yml
├── candidates-service/
├── interviews-service/
├── notify-service/
├── gateway/
├── .env.example
├── .gitignore
├── docker-compose.yml
└── README.md
```

## Запуск

1. Создать файл `.env`:

```bash
cp .env.example .env
```

2. Указать пароль базы данных в `.env`.

3. Запустить проект:

```bash
docker compose up --build -d
```

4. Проверить контейнеры:

```bash
docker compose ps
```

## API Gateway

Адрес: `http://localhost:8086`

Основные маршруты:

- `/api/candidates` — кандидаты.
- `/api/interviews` — собеседования.
- `/api/notify` — уведомления.
- `/api/notifications` — список уведомлений.

## Автоматизация

- GitHub Actions выполняет сборку и проверку проекта.
- Trivy используется для проверки безопасности.

## Остановка

```bash
docker compose down
```

## Автор

Лабазангаджиев Раджаб Шамилович
