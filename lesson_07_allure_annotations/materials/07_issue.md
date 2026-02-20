# @Issue — Ссылки на баг-трекер

## 📋 Описание

`@Issue` — это специальная форма `@Link` для интеграции с баг-трекерами. Позволяет связывать тесты с дефектами и отслеживать их статус в отчёте Allure.

## 🎯 Зачем нужен @Issue

- **Трассируемость**: Связывание тестов с дефектами
- **Отчётность**: Отображение связанных багов
- **Анализ**: Понимание влияния багов на тесты
- **Фильтрация**: Просмотр тестов по статусу issue

## 💡 Базовое использование

### Простое использование

```java
@Test
@Issue("BUG-123")
void testWithIssue() {
    // URL формируется на основе pattern в allure.properties
}
```

![Базовое использование @Issue с одним дефектом BUG-123](screenshots/07_issue/02-basic-issue.png)

### Несколько issue

```java
@Test
@Issues({
    @Issue("BUG-123"),
    @Issue("BUG-456"),
    @Issue("BUG-789")
})
void testWithMultipleIssues() {
    // Тест связан с несколькими дефектами
}
```

![Несколько issue в одном тесте](screenshots/07_issue/03-multiple-issues.png)

### Альтернативный способ

```java
@Test
@Issue("PROJ-100")
@Issue("PROJ-200")
@Issue("PROJ-300")
void multipleIssuesAlternative() {
    // Несколько аннотаций @Issue
}
```

## 🔗 Настройка patterns

Для автоматического формирования URL настройте паттерн в `allure.properties`:

### Яндекс Трекер

```properties
# В src/test/resources/allure.properties
allure.issue.pattern=https://tracker.yandex.ru/{}
```

```java
@Issue("PROJECT-123")
void testYandexTrackerIssue() {
    // URL: https://tracker.yandex.ru/PROJECT-123
}
```

**Примечание:** В Яндекс Трекере Issue ID — это номер задачи (например, `PROJECT-123`). Pattern автоматически подставляет его в URL.

## 🔧 Динамические issue

Issue можно добавить программно:

```java
@Test
void dynamicIssue() {
    String bugId = "BUG-" + System.currentTimeMillis();
    Allure.issue(bugId, "https://jira.example.com/browse/" + bugId);
}
```

![Динамическое добавление issue](screenshots/07_issue/04-dynamic-issue.png)

### На основе условий

```java
@Test
void conditionalIssue() {
    boolean isBugFound = false;

    if (isBugFound) {
        Allure.issue("KNOWN-BUG-123", "https://jira.example.com/browse/KNOWN-BUG-123");
    }
}
```

## 📌 Использование для разных сценариев

### Регрессионный тест

```java
@Test
@Issue("REGRESSION-123")
@DisplayName("Проверка исправления бага с авторизацией")
void bugFixVerification() {
    // Тест проверяет исправление конкретного бага
}
```

### Известная проблема

```java
@Test
@Flaky
@Issue("KNOWN-ISSUE-1")
@DisplayName("Тест с известным багом")
void knownIssueTest() {
    // Пометка теста как связанного с известной проблемой
}
```

![Тест с известной проблемой](screenshots/07_issue/05-known-issue.png)

### Несколько багов

```java
@Test
@Issues({
    @Issue("PROJ-100"),
    @Issue("PROJ-200")
})
@DisplayName("Сложный сценарий с несколькими багами")
void multipleBugsTest() {
    // Тест может быть связан с несколькими багами
}
```

## 🔗 Комбинирование с другими аннотациями

### С @Flaky

```java
@Test
@Flaky
@Issue("FLAKY-123")
void flakyTestWithIssue() {
    // Нестабильный тест с ссылкой на баг
}
```

### С @Severity

```java
@Test
@Severity(SeverityLevel.CRITICAL)
@Issue("CRITICAL-456")
void criticalIssueTest() {
    // Критический тест с критическим багом
}
```

### С @TmsLink

```java
@Test
@Issue("BUG-123")
@TmsLink("TC-456")
void testWithIssueAndTms() {
    // Ссылка на баг и тесткейс
}
```

## 🎯 Рекомендации по использованию

### Когда использовать @Issue

#### ✅ Используйте для

```java
// Связь с реальным багом в баг-трекере
@Issue("PROJ-123")

// Регрессионные тесты
@Issue("REGRESSION-456")

// Известные проблемы
@Issue("KNOWN-ISSUE-789")
```

#### ❌ Не используйте для

```java
// Не используйте @Issue для простых ссылок
@Issue(url = "https://example.com")
// Используйте @Link вместо этого

// Не создавайте issue только для ссылки
// Если бага нет в трекере, используйте @Link
```

### Для кастомных URL

Если вам нужен полный URL без pattern:

```java
// ❌ Неправильно
@Issue(url = "https://custom-bugtracker.com/bugs/123")

// ✅ Правильно
@Link(name = "BUG-123", url = "https://custom-bugtracker.com/bugs/123", type = "issue")
```

## 🎨 Практические примеры

### Проверка исправления бага

```java
@Test
@Issue("AUTH-123")
@DisplayName("Проверка исправления бага с авторизацией")
@Description("""
    Регрессионный тест для бага AUTH-123.

    Проблема: Пользователи не могли войти с валидными данными.
    Исправление: Обновлена логика валидации токена.
    """)
void verifyBugFix() {
    // Проверка, что баг исправлен
}
```

### Несколько багов в одном тесте

```java
@Test
@Issues({
    @Issue("UI-100"),  // Проблема с отображением кнопки
    @Issue("UI-200")   // Проблема с валидацией формы
})
@DisplayName("Тест формы регистрации с несколькими известными проблемами")
void testWithMultipleBugs() {
    // Тест проверяет сложный сценарий с несколькими багами
}
```

### Тест с известной проблемой

```java
@Test
@Flaky
@Issue("PERF-500")
@DisplayName("Тест производительности с известным узким местом")
void performanceTest() {
    // Известная проблема с производительностью
}
```

## 📊 Отображение в отчёте Allure

### В карточке теста

- Ссылки на issue отображаются как отдельные иконки
- Можно кликнуть для перехода к багу
- Если issue закрыт, это может быть отражено в отчёте

### Фильтрация

- Фильтрация тестов по наличию issue
- Показ тестов с открытыми issue
- Анализ тестов, связанных с конкретными багами

## 🔍 Интеграция с Яндекс Трекер

```java
@Issue("PROJECT-123")  // Автоматически: https://tracker.yandex.ru/PROJECT-123
void yandexTrackerIssue() {
    // Интеграция с Яндекс Трекер
}
```

### Для других баг-трекеров

Для нестандартных систем используйте `@Link` с type="issue":

```java
@Link(name = "BUG-123", url = "https://custom-tracker.com/bugs/123", type = "issue")
void customBugTracker() {
    // Для систем без pattern используйте @Link
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/IssueAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Issue](https://allurereport.org/docs/junit5-reference/#issue)
- [Яндекс Трекер Documentation](https://tracker.yandex.net/docs)
