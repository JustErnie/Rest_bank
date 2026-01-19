# Rest Bank API

[![Java](https://img.shields.io/badge/Java-19+-red?logo=openjdk)](https://openjdk.java.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen?logo=springboot)](https://spring.io/projects/spring-boot)

RESTful API для управления банковскими картами с аутентификацией пользователей. CRUD операции с картами и пользователями.

## Содержание
- [Технологии](#технологии)
- [Функциональность](#функциональность)
- [Архитектура и модель данных](#архитектура-и-модель-данных)
- [Запуск проекта](#запуск-проекта)
    - [Предварительные требования](#предварительные-требования)
    - [Сборка и запуск через Maven](#сборка-и-запуск-через-maven)
    - [Запуск через Docker](#запуск-через-docker)
- [Документация API](#документация-api)
- [Структура проекта](#структура-проекта)

## Технологии
Обязательно укажите ключевые технологии и их версии.
* **Backend:** Java 19, Spring Boot 3.x
* **СУБД:** PostgreSQL 15
* **ORM:** Spring Data JPA, Hibernate
* **Безопасность:** Spring Security, JWT (JSON Web Token)
* **Документация API:** OpenAPI (Swagger UI)
* **Миграции БД:** Liquibase
* **Сборка:** Maven
* **Контейнеризация:** Docker

## Функциональность
* **Управление пользователями:** Регистрация, аутентификация, обновление профиля, выдача ролей.
* **Управление картами (CRUD):**
    * Создание, просмотр, обновление, удаление карт.
    * Пагинация списка карт.
    * Переводы средств между своими картами.
* **Безопасность:** 
  * Ролевая модель (USER, ADMIN).
  * JWT-токены для доступа к защищенным эндпоинтам. 
  * Bcrypt хеширование паролей.
  * AES-256 шифрование номеров карт.
  * Маскирование номеров карт при выводе

## Архитектура и модель данных
Слоистая архитектура (Controller -> Service -> Repository), использование DTO для изоляции API от модели данных.


### Основные сущности
* **User:** `id`, `username`, `password`, `roles`
* **Card:** `id`, `fullNumber`, `maskedNumber`, `user`, `expiryDate`, `cardStatus`(ACTIVE, BLOCKED, EXPIRED), `balance`

## Запуск проекта
### Предварительные требования:
* JDK 19 или выше
* Maven 3.8+
* Docker & Docker Compose
* PostgreSQL (если запускаете локально без Docker)

### Сборка и запуск через Maven
Клонируйте репозиторий:

```git clone https://github.com/JustErnie/Rest_bank```

Настройте базу данных:

Создайте БД в PostgreSQL (например, bank_db).

Отредактируйте файл application.yml:

```
properties
spring.datasource.url=jdbc:postgresql://localhost:5432/bank_db
spring.datasource.username=your_user
spring.datasource.password=your_password
```

И запускайте: ```mvn spring-boot:run```

### Запуск через Docker
В корне проекта есть docker-compose.yml, который поднимет и БД, и приложение.

Соберите и запустите: ```docker-compose up --build```
* Приложение будет доступно по адресу: http://localhost:8080
* База данных PostgreSQL будет доступна на localhost:5432.

### Вход с правами админа
```
username: Ernie
password: admin
```
Остальные админы создаются путём повышения обычных USER до ADMIN.

Важно: Для защищенных эндпоинтов в заголовок Authorization необходимо добавить Bearer <ваш_jwt_токен>.
# Документация API
После запуска приложения документация доступна в интерактивном виде:
Swagger UI: ```http://localhost:8080/swagger-ui.html```

# Структура проекта
```text
src/main/java/com/example/taskmanager/
├── config/           # Конфигурационные классы (Security, OpenAPI)
├── controller/       # REST контроллеры
├── dto/              # Data Transfer Objects (запрос/ответ)
├── entity/           # Основные JPA сущности (Card, User, Role)
├── exception/        # Кастомные исключения и глобальный обработчик
├── repository/       # Интерфейсы Spring Data JPA
├── security/         # Классы для JWT и Spring Security
├── service/          # Бизнес-логика (интерфейсы и имплементации)
├── util/             # Дополнительные утилиты (Шифрование, мапперы и т.д.)
└── BankRestMain.java
```