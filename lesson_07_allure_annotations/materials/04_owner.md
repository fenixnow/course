# @Owner — Владелец теста

## 📋 Описание

`@Owner` указывает на ответственное лицо за тест или группу тестов. Это помогает определить контактное лицо при возникновении проблем с тестом.

## 🎯 Зачем нужен @Owner

- **Ответственность**: Понятно, к кому обращаться при проблемах с тестом
- **Поддержка**: Определение владельца для поддержки тестов
- **Фильтрация**: Отображение тестов конкретного владельца в отчёте
- **Распределение**: Чёткое разделение ответственности в команде

## 💡 Базовое использование

### Указание владельца по имени

```java
@Test
@Owner("Иван Иванов")
void testLogin() {
    // Иван Иванов отвечает за этот тест
}
```

![Владелец по имени](screenshots/04_owner/01-basic-owner.png)

### Указание владельца по email

```java
@Test
@Owner("[email protected]")
void testRegistration() {
    // Можно указать email как идентификатор
}
```

![Владелец по email](screenshots/04_owner/02-email-owner.png)

### Указание владельца по ID в системе

```java
@Test
@Owner("iivanov")
void testProfile() {
    // Использование corporate ID или nickname
}
```

![Владелец по Jira ID](screenshots/04_owner/03-jira-id-owner.png)

## 🔧 Динамическое назначение владельца

Владелец может быть назначен динамически:

```java
@Test
void dynamicOwner() {
    String environment = System.getProperty("env", "dev");

    if ("production".equals(environment)) {
        Allure.label("owner", "senior.qa");
    } else {
        Allure.label("owner", "junior.qa");
    }
}
```

![Динамическое назначение владельца](screenshots/04_owner/04-dynamic-owner.png)

### На основе окружения

```java
@Test
void environmentBasedOwner() {
    String env = System.getProperty("test.environment", "dev");
    String owner = switch (env) {
        case "prod" -> "senior.qa";
        case "staging" -> "middle.qa";
        case "dev" -> "junior.qa";
        default -> "auto-tests";
    };

    Allure.label("owner", owner);
}
```

## 📌 Использование на уровне класса

`@Owner` можно указать на уровне класса, тогда все тесты в классе будут иметь одного владельца:

```java
@Owner("john.doe")
class UserTests {

    @Test
    @DisplayName("Тест 1 наследует владельца класса")
    void test1() {
        // Владелец: john.doe
    }

    @Test
    @DisplayName("Тест 2 наследует владельца класса")
    void test2() {
        // Владелец: john.doe
    }
}
```

![Владелец на уровне класса](screenshots/04_owner/05-class-level-owner.png)

## 🎯 Рекомендации по использованию

### Форматы указания владельца

#### ✅ Используйте понятные идентификаторы

```java
@Owner("john.doe")           // Corporate ID/nickname
@Owner("[email protected]")   // Email
@Owner("Иван Петров")         // Полное имя
```

#### ❌ Избегайте неясных идентификаторов

```java
@Owner("123")                 // Неясно, что это за ID
@Owner("user")                // Слишком общий
@Owner("он")                  // Неоднозначно
```

### Для автоматических тестов

```java
@Owner("auto-tests")          // Для автоматически сгенерированных тестов
@Owner("ci-cd")               // Для тестов в CI/CD
@Owner("test-framework")      // Для фреймворковых тестов
```

## 📊 Анализ по владельцам

В отчёте Allure можно:
- **Фильтровать** тесты по владельцу
- **Анализировать** качество тестов конкретного владельца
- **Находить** все тесты конкретного человека

## 🔗 Комбинирование с другими аннотациями

### С @Tag

```java
@Tag("api")
@Tag("payments")
@Owner("john.doe")
@Test
void paymentApiTest() {
    // API тест платёжей от john.doe
}
```

### С @Issue

```java
@Owner("john.doe")
@Issue("PROJ-123")
@Test
void bugVerification() {
    // Проверка бага, за которую отвечает john.doe
}
```

## 🎨 Практические примеры

### Для разных окружений

```java
// Production тесты
@Owner("john.doe")
@Test
@Tag("production")
void productionSmokeTest() { }

// Staging тесты
@Owner("jane.smith")
@Test
@Tag("staging")
void stagingRegressionTest() { }

// Development тесты
@Owner("bob.wilson")
@Test
@Tag("development")
void devUnitTest() { }
```

### Множественные владельцы

Allure не поддерживает множественных владельцев напрямую, но можно использовать кастомные метки:

```java
@Owner("john.doe")
@Test
void testWithMultipleOwners() {
    // Основной владелец
    Allure.label("owner", "john.doe");

    // Дополнительные ответственные
    Allure.label("reviewer", "jane.smith");
    Allure.label("maintainer", "bob.wilson");
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/OwnerAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Owner](https://allurereport.org/docs/junit5-reference/#owner)
