# Курсовой проект по модулю «Автоматизация тестирования»

## Описание проекта

Проект автоматизации тестирования веб-сервиса покупки тура `aqa-shop`.

Приложение предоставляет возможность:

* оплаты тура банковской картой;
* оформления кредита по данным банковской карты.

Автотесты реализованы с использованием Selenide и JUnit 5. Для хранения данных используется PostgreSQL, запущенная в Docker-контейнере.

## Используемые технологии

* Java 11
* Gradle
* JUnit 5
* Selenide
* PostgreSQL 15
* Docker
* Allure Report

## Предварительные требования

Перед запуском проекта должны быть установлены:

* Java 11
* Git
* Docker Desktop
* Google Chrome

## Клонирование репозитория

```bash
git clone https://github.com/PavelRyabikin/aqa-diplom
cd aqa-diplom
```

## Запуск PostgreSQL

Запустить контейнер базы данных:

```bash
docker-compose up -d
```

Проверить запуск контейнера:

```bash
docker ps
```

В списке контейнеров должен присутствовать контейнер:

```text
postgres-aqa
```

## Настройка приложения

Файл `application.properties` должен содержать следующие настройки:

```properties
spring.credit-gate.url=http://185.119.57.197:9999/credit
spring.payment-gate.url=http://185.119.57.197:9999/payment

spring.datasource.url=jdbc:postgresql://localhost:5432/app
spring.datasource.username=app
spring.datasource.password=pass
```

## Запуск тестируемого приложения

Запустить приложение командой:

```bash
java -jar ./artifacts/aqa-shop.jar
```

После запуска приложение будет доступно по адресу:

```text
http://localhost:8080
```

## Запуск автотестов

В новом окне терминала выполнить:

```bash
./gradlew clean test
```

## Просмотр отчётов

### Gradle Report

После выполнения тестов открыть файл:

```text
build/reports/tests/test/index.html
```

### Allure Report

Сформировать отчёт:

```bash
./gradlew allureReport
```

Запустить просмотр отчёта:

```bash
./gradlew allureServe
```

## Проверка базы данных

Подключение к PostgreSQL:

```bash
docker exec -it postgres-aqa psql -U app -d app
```

Пример просмотра последних записей по кредитам:

```sql
SELECT *
FROM credit_request_entity
ORDER BY created DESC
LIMIT 5;
```

Пример просмотра последних записей по оплате:

```sql
SELECT *
FROM payment_entity
ORDER BY created DESC
LIMIT 5;
```

## Особенности проекта

Автотесты выполняют проверки:

* пользовательского интерфейса;
* сохранения данных в PostgreSQL;
* сценариев оплаты по карте;
* сценариев покупки в кредит.

В ходе тестирования были обнаружены дефекты, оформленные в GitHub Issues.
