# @Tag — Теги для группировки тестов

## 📋 Описание

`@Tag` — это стандартная аннотация JUnit 5 для группировки тестов. Теги интегрируются с Allure и отображаются в отчёте, позволяя фильтровать и запускать тесты группами.

## 🎯 Зачем нужен @Tag

- **Группировка**: Объединение тестов по функциональности
- **Фильтрация**: Запуск подмножества тестов
- **Организация**: Структурирование большого набора тестов
- **Интеграция**: Работа с JUnit 5 и Allure

## 💡 Базовое использование

> **Важно:** `@Tag` можно применять как к отдельным тестовым методам, так и ко всему тестовому классу. При применении к классу, тег наследуется всеми методами класса.

### Применение к классу

```java
@Tag("api")
@Tag("integration")
class UserApiTests {

    @Test
    void getUser() {
        // Наследует теги api и integration
    }

    @Test
    @Tag("critical")
    void createUser() {
        // Теги: api, integration, critical
    }
}
```

### Один тег

```java
@Test
@Tag("smoke")
void smokeTest() {
    // Дымовой тест
}
```

![Одиночный тег smoke](screenshots/05_tag/02-single-tag.png)

### Несколько тегов через @Tags

```java
@Test
@Tags({
    @Tag("api"),
    @Tag("regression"),
    @Tag("critical")
})
void multipleTagsTest() {
    // Тест с несколькими тегами
}
```

![Несколько тегов через @Tags](screenshots/05_tag/03-multiple-tags.png)

### Несколько тегов — альтернативный способ

```java
@Test
@Tag("api")
@Tag("rest")
@Tag("posts")
void multipleTagsAlternative() {
    // Просто несколько аннотаций @Tag над методом
}
```

![Несколько тегов - альтернативный способ](screenshots/05_tag/04-alternative-multiple.png)

## 🏷️ Распространённые теги

### По типу тестов

```java
@Tag("smoke")        // Дымовые тесты (быстрая проверка критичных функций)
@Tag("regression")   // Регрессионные тесты (проверка исправлений)
@Tag("api")          // Тесты API
@Tag("ui")           // Тесты пользовательского интерфейса
@Tag("integration")  // Интеграционные тесты
@Tag("unit")         // Unit тесты
@Tag("e2e")          // End-to-end тесты
```

![Тег smoke](screenshots/05_tag/06-tag-smoke.png)

### По функциональности

```java
@Tag("auth")         // Авторизация
@Tag("users")        // Пользователи
@Tag("payments")     // Платежи
@Tag("catalog")      // Каталог товаров
@Tag("orders")       // Заказы
@Tag("profile")      // Профиль пользователя
```

### По окружению

```java
@Tag("production")   // Продакшен
@Tag("staging")      // Промежуточное окружение
@Tag("dev")          // Разработочное окружение
```

### По приоритету

```java
@Tag("high-priority")    // Высокий приоритет
@Tag("low-priority")     // Низкий приоритет
```

### Пользовательские теги

Вы можете создавать свои собственные теги для любых нужд:

```java
@Tag("custom-tag")       // Пользовательский тег
@Test
void customTagTest() {
    // Любая пользовательская метка
}
```

![Пользовательские теги](screenshots/05_tag/12-custom-tag.png)

## 🚀 Запуск тестов по тегам в Gradle

### Запуск тестов с определённым тегом

```bash
# Запуск только smoke тестов
./gradlew test --tests "*SmokeTest"

# Запуск тестов по шаблону имени
./gradlew test --tests "*ApiTest"
```

### Конфигурация в build.gradle.kts

Для более гибкой фильтрации по тегам в JUnit 5:

```kotlin
tasks.withType<Test> {
    useJUnitPlatform {
        // Включить только тесты с указанными тегами
        includeTags("smoke", "api")

        // Исключить тесты с указанными тегами
        excludeTags("slow", "flaky")
    }
}
```

### Запуск с разными конфигурациями

```bash
# Smoke тесты
./gradlew test -x test --tests "*smoke*"

# Только API тесты
./gradlew test -x test --tests "*api*"

# Исключить медленные тесты
./gradlew test -x test --exclude-tag "slow"
```

## 🔧 Динамические теги

Теги можно добавлять динамически через Runtime API:

```java
@Test
void dynamicTags() {
    // Тег можно добавить динамически
    Allure.label("tag", "dynamic-tag");
    Allure.label("tag", "runtime-tag");
}
```

![Динамические теги](screenshots/05_tag/05-dynamic-tags.png)

### На основе условий

```java
@Test
void conditionalTags() {
    String environment = System.getProperty("env", "dev");

    // Тег на основе окружения
    Allure.label("tag", environment);
}
```

![Тег по окружению](screenshots/05_tag/11-environment-tag.png)

## 📌 Использование на уровне класса

```java
@Tag("api")
@Tag("users")
class UserApiTests {

    @Test
    @DisplayName("Получить пользователя")
    void getUser() {
        // Наследует теги api и users
    }

    @Test
    @DisplayName("Создать пользователя")
    @Tag("critical")
    void createUser() {
        // Теги: api, users, critical
    }
}
```

## 🎯 Рекомендации по использованию

### Стратегия именования тегов

#### ✅ Хорошая практика

```java
@Tag("smoke")           // Нижний регистр
@Tag("api-users")       // С дефисом для иерархии
@Tag("regression")      // Понятные имена
@Tag("integration")     // Существительные
```

#### ❌ Плохая практика

```java
@Tag("SMOKE")           // Верхний регистр (лучше lower_case)
@Tag("test1")           // Нечаские имена
@Tag("t1")              // Сокращения
@Tag("checking")        // Глаголы (лучше существительные)
```

### Организация тегов

Создайте согласованный набор тегов для проекта:

```java
// По типу
@Tag("smoke")
@Tag("regression")
@Tag("api")

// По модулю
@Tag("auth")
@Tag("users")
@Tag("payments")

// По приоритету
@Tag("critical")
@Tag("high-priority")
@Tag("low-priority")

// По скорости выполнения
@Tag("fast")
@Tag("slow")
```

## 🔗 Комбинирование тегов

### Smoke тесты для API

```java
@Tag("smoke")
@Tag("api")
@Tag("auth")
@Test
void loginSmokeTest() {
    // Критичный API тест авторизации
}
```

![Комбинированные теги](screenshots/05_tag/10-combined-tags.png)

### Регрессия для UI

```java
@Tag("regression")
@Tag("ui")
@Tag("profile")
@Test
void profileRegressionTest() {
    // Регрессионный тест UI профиля
}
```

### Несколько измерений

```java
@Tag("api")          // Тип: API
@Tag("payments")     // Модуль: Платежи
@Tag("critical")     // Приоритет: Критичный
@Tag("regression")   // Тип: Регрессия
@Test
void paymentRegressionTest() {
    // Комбинированная классификация
}
```

![Комбинированные теги](screenshots/05_tag/10-combined-tags.png)

## 📊 Фильтрация в отчёте Allure

В отчёте Allure можно:
- **Фильтровать** тесты по тегам
- **Группировать** по тегам
- **Анализировать** покрытие по тегам
- **Сравнивать** результаты между группами

### Примеры запросов в отчёте

```
Показать только smoke тесты
Показать API тесты, которые упали
Показать regression тесты модуля payments
```

## 🎨 Практические примеры

### Комплексный набор тегов для проекта

```java
// Критичный smoke тест API
@Tag("smoke")
@Tag("api")
@Tag("critical")
@Test
void criticalApiSmoke() { }

// Регрессионный UI тест
@Tag("regression")
@Tag("ui")
@Tag("slow")
@Test
void uiRegression() { }

// Обычный интеграционный тест
@Tag("integration")
@Tag("users")
@Test
void userIntegration() { }
```

### Теги для CI/CD пайплайнов

```java
// Быстрые тесты для каждого коммита
@Tag("fast")
@Tag("smoke")
@Test
void quickTest() { }

// Полные тесты для ночной сборки
@Tag("slow")
@Tag("regression")
@Test
void fullTest() { }
```

### Теги для разных окружений

```java
@Tag("production")
@Tag("smoke")
@Test
void prodSmoke() { }

@Tag("staging")
@Tag("regression")
@Test
void stagingRegression() { }

@Tag("dev")
@Tag("integration")
@Test
void devIntegration() { }
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/TagAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Tag](https://allurereport.org/docs/junit5-reference/#tag)
- [JUnit 5 User Guide - Tagging and Filtering](https://junit.org/junit5/docs/current/user-guide/#writing-tests-tagging-and-filtering)
