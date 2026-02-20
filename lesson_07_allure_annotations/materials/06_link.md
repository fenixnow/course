# @Link — Произвольные ссылки

## 📋 Описание

`@Link` позволяет добавлять любые ссылки к тесту в отчёте Allure. Это полезно для связи тестов с документацией, спецификациями и другими ресурсами.

## 🎯 Зачем нужен @Link

- **Документация**: Ссылки на техническую документацию
- **Спецификации**: Ссылки на API спецификации
- **Wiki**: Ссылки на внутреннюю базу знаний
- **Design docs**: Ссылки на дизайнерские макеты
- **Code review**: Ссылки на pull requests

## 💡 Базовое использование

### Простая ссылка с URL

```java
@Test
@Link(url = "https://example.com/docs")
void testWithLink() {
    // Ссылка на документацию
}
```

### Ссылка с именем

```java
@Test
@Link(name = "API Documentation", url = "https://api.example.com/docs")
void testWithNamedLink() {
    // Имя ссылки отображается вместо URL
}
```

### Ссылка с типом

```java
@Test
@Link(name = "API Spec", url = "https://api.example.com/users", type = "api")
void testWithType() {
    // type можно использовать для группировки ссылок
}
```

## 🔗 Несколько ссылок

### Через @Links

```java
@Test
@Links({
    @Link(name = "Documentation", url = "https://docs.example.com"),
    @Link(name = "API", url = "https://api.example.com"),
    @Link(name = "Wiki", url = "https://wiki.example.com")
})
void testWithMultipleLinks() {
    // Несколько ссылок через аннотацию @Links
}
```

### Альтернативный способ

```java
@Test
@Link(name = "Docs", url = "https://docs.example.com")
@Link(name = "API", url = "https://api.example.com")
@Link(name = "Wiki", url = "https://wiki.example.com")
void multipleLinksAlternative() {
    // Несколько аннотаций @Link
}
```

## 🔧 Динамические ссылки

Ссылку можно добавить программно:

```java
@Test
void dynamicLink() {
    String testCaseId = "TC-1234";
    Allure.link("Test Case", "https://tms.example.com/" + testCaseId);
}
```

### С типом

```java
@Test
void dynamicLinkWithType() {
    Allure.link("API Endpoint", "custom", "https://api.example.com/users");
}
```

### На основе условий

```java
@Test
void conditionalLink() {
    String environment = System.getProperty("env", "dev");
    String url = switch (environment) {
        case "prod" -> "https://docs.example.com/prod";
        case "staging" -> "https://docs.example.com/staging";
        default -> "https://docs.example.com/dev";
    };

    Allure.link("Environment Docs", url);
}
```

## 📝 Шаблоны ссылок (Patterns)

Для автоматического формирования URL можно использовать паттерны в `allure.properties`:

### Настройка patterns

```properties
# В src/test/resources/allure.properties

# Для документации API
allure.link.api.pattern=https://api.example.com/docs/{}

# Для wiki
allure.link.wiki.pattern=https://wiki.example.com/{}

# Для design docs
allure.link.design.pattern=https://design.example.com/docs/{}

# Для GitHub
allure.link.github.pattern=https://github.com/org/repo/blob/main/{}
```

### Использование patterns

```java
@Test
@Link(type = "api", value = "users")
void testWithPattern() {
    // URL будет сформирован автоматически:
    // https://api.example.com/docs/users
}

@Test
@Link(type = "wiki", value = "TestCases/Auth")
void wikiWithPattern() {
    // URL: https://wiki.example.com/TestCases/Auth
}
```

## 🎨 Типы ссылок

### Стандартные типы

```java
@Link(type = "issue", ...)     // Баг-трекер (лучше использовать @Issue)
@Link(type = "tms", ...)       // TMS (лучше использовать @TmsLink)
@Link(type = "ci", ...)        // CI/CD система
```

### Кастомные типы

```java
@Link(type = "api", ...)       // API документация
@Link(type = "wiki", ...)      // Wiki/Confluence
@Link(type = "design", ...)    // Design docs
@Link(type = "spec", ...)      // Спецификации
@Link(type = "github", ...)    // GitHub репозиторий
@Link(type = "jira", ...)      // Jira (не баг, а задача)
```

## 📌 Использования для разных ресурсов

### API документация

```java
@Test
@Link(name = "OpenAPI Spec", url = "https://api.example.com/swagger.json", type = "spec")
void testApiEndpoint() {
    // Ссылка на OpenAPI спецификацию
}

@Test
@Link(name = "API Docs: POST /users", url = "https://api.example.com/docs#post-users", type = "api")
void createUserTest() {
    // Ссылка на конкретный endpoint
}
```

### Wiki/Confluence

```java
@Test
@Link(name = "Test Case", url = "https://confluence.example.com/pages/12345", type = "wiki")
void confluenceLink() {
    // Ссылка на страницу Confluence
}
```

### GitHub

```java
@Test
@Link(name = "Source Code", url = "https://github.com/org/repo/blob/main/test.java", type = "github")
void githubLink() {
    // Ссылка на исходный код в GitHub
}

@Test
@Link(name = "PR #123", url = "https://github.com/org/repo/pull/123", type = "github")
void pullRequestLink() {
    // Ссылка на pull request
}
```

### Design docs

```java
@Test
@Link(name = "Design Mockup", url = "https://figma.com/file/abc123", type = "design")
void designDoc() {
    // Ссылка на дизайнерский макет
}
```

## 🔗 Комбинирование с другими аннотациями

### С @Description

```java
@Test
@Description("Тест API для создания пользователя")
@Link(name = "API Docs", url = "https://api.example.com/docs#create-user", type = "api")
void testWithDescriptionAndLink() {
    // Описание + ссылка на документацию
}
```

### С @Issue и @TmsLink

```java
@Test
@Issue("PROJ-123")
@TmsLink("TC-456")
@Link(name = "API Spec", url = "https://api.example.com/docs", type = "api")
void testWithAllLinks() {
    // Ссылка на баг + тесткейс + документацию
}
```

## 🎯 Рекомендации по использованию

### ✅ Хорошая практика

```java
// Понятное имя ссылки
@Link(name = "OpenAPI Documentation", url = "...", type = "spec")

// Использование type для группировки
@Link(name = "Users API", url = "...", type = "api")

// Короткие, но ёмкие имена
@Link(name = "Auth Spec", url = "...", type = "spec")
```

### ❌ Плохая практика

```java
// Слишком длинное имя
@Link(name = "Документация по API для работы с пользователями системы", url = "...")

// Не используйте type, если ссылка одна
@Link(name = "Docs", url = "https://docs.example.com/very/long/url/that/could/be/shortened", type = "custom")
// Лучше настроить pattern

// Дублирование @Issue/@TmsLink
@Link(type = "issue", value = "PROJ-123")
// Лучше использовать @Issue("PROJ-123")
```

## 🎨 Практические примеры

### REST API тесты

```java
@Test
@Link(name = "GET /users", url = "https://api.example.com/docs#get-users", type = "api")
@Link(name = "JSON Schema", url = "https://schema.example.com/User.json", type = "spec")
void getUsersApiTest() {
    // Ссылки на документацию endpoint и JSON схему
}
```

### UI тесты с дизайнами

```java
@Test
@Link(name = "Figma Design", url = "https://figma.com/file/auth-page", type = "design")
@Link(name = "Zeplin Mockup", url = "https://zeplin.com/project/profile", type = "design")
void uiWithDesigns() {
    // Ссылки на дизайнерские макеты
}
```

### Интеграционные тесты

```java
@Test
@Link(name = "Architecture Diagram", url = "https://draw.io/abc123", type = "design")
@Link(name = "Integration Docs", url = "https://wiki.example.com/integration", type = "wiki")
void integrationTestWithDocs() {
    // Ссылки на архитектуру и документацию
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/LinkAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Link](https://allurereport.org/docs/junit5-reference/#link)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
