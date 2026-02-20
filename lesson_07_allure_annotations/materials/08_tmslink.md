# @TmsLink — Ссылки на Test Management System

## 📋 Описание

`@TmsLink` — это специальная форма `@Link` для интеграции с Test Management Systems (TMS). Позволяет связывать автоматические тесты с тест-кейсами в системе управления тестированием.

## 🎯 Зачем нужен @TmsLink

- **Трассируемость**: Связывание авто-тестов с ручными тест-кейсами
- **Покрытие**: Отслеживание покрытия требований тестами
- **Отчётность**: Отображение статуса тест-кейсов в TMS
- **Управление**: Централизованное управление тест-кейсами

## 💡 Базовое использование

### Простое использование

```java
@Test
@TmsLink("TC-1234")
void testWithTmsLink() {
    // URL формируется на основе pattern в allure.properties
}
```

![Базовое использование @TmsLink с одним тест-кейсом TC-1234](screenshots/08_tmslink/01-basic-tmslink.png)

### Несколько TMS ссылок

```java
@Test
@TmsLinks({
    @TmsLink("TC-100"),
    @TmsLink("TC-200"),
    @TmsLink("TC-300")
})
void testWithMultipleTmsLinks() {
    // Тест покрывает несколько тест-кейсов
}
```

![Несколько TMS ссылок в одном тесте](screenshots/08_tmslink/02-multiple-tmslinks.png)

### Альтернативный способ

```java
@Test
@TmsLink("TC-50")
@TmsLink("TC-60")
@TmsLink("TC-70")
void multipleTmsLinksAlternative() {
    // Несколько аннотаций @TmsLink
}
```

## 🔗 Настройка patterns

Для автоматического формирования URL настройте паттерн в `allure.properties`:

### Allure TestOps

```properties
# В src/test/resources/allure.properties
allure.testManagement.pattern=https://demo.testops.ru/project/1/test/{}
```

```java
@TmsLink("1234")
void allureTestOpsLink() {
    // URL: https://demo.testops.ru/project/1/test/1234
}
```

**Примечание:** В Allure TestOps ID тест-кейса — это номер (например, `1234`). Pattern автоматически подставляет его в URL.

## 🔧 Динамические TMS ссылки

Ссылку можно добавить программно:

```java
@Test
void dynamicTmsLink() {
    String testCaseId = "TC-" + System.currentTimeMillis();
    Allure.tms(testCaseId, "https://testrail.example.com/index.php?/cases/view/" + testCaseId);
}
```

![Динамическое добавление TMS ссылки](screenshots/08_tmslink/03-dynamic-tmslink.png)

### На основе тестовых данных

```java
@Test
void dynamicTmsLinkWithData() {
    String testCasePrefix = "API-USERS";
    int testCaseNumber = 100;

    Allure.tms(
        testCasePrefix + "-" + testCaseNumber,
        "https://tms.example.com/testcases/" + testCasePrefix + "-" + testCaseNumber
    );
}
```

## 📌 Использование для разных сценариев

### Покрытие одного тест-кейса

```java
@Test
@TmsLink("TC-AUTH-001")
@DisplayName("Проверка входа в систему")
void loginTest() {
    // Один автоматический тест покрывает один тест-кейс
}
```

### Покрытие нескольких тест-кейсов

```java
@Test
@TmsLinks({
    @TmsLink("UI-AUTH-001"),  // Проверка формы входа
    @TmsLink("UI-AUTH-002"),  // Проверка валидации
    @TmsLink("UI-AUTH-003")   // Проверка кнопки входа
})
@DisplayName("Комплексная проверка авторизации")
void coveringMultipleTestCases() {
    // Один автоматический тест покрывает несколько тест-кейсов
}
```

### Параметризованные тесты

```java
@ParameterizedTest
@ValueSource(strings = {"user1", "admin", "guest"})
@TmsLink("TC-AUTH-001")
void loginWithDifferentRoles(String role) {
    // Параметризованный тест связан с одним тест-кейсом
}
```

## 🔗 Трассируемость требований

### От требования к тесту

```java
/**
 * Трассируемость:
 * REQ-001 (Требование) -> TC-REQ-001 (Тест-кейс) -> @TmsLink("TC-REQ-001") (Авто-тест)
 */
@Test
@TmsLink("TC-REQ-001")
@DisplayName("Проверка требования REQ-001")
void requirementTraceability() {
    // Тестируем конкретное требование
}
```

### Покрытие функциональности

```java
@Test
@DisplayName("Проверка аватара пользователя")
@TmsLinks({
    @TmsLink("TC-PROFILE-001"),  // Загрузка аватара
    @TmsLink("TC-PROFILE-002"),  // Обновление аватара
    @TmsLink("TC-PROFILE-003")   // Удаление аватара
})
void avatarTests() {
    // Группа тестов покрывает все тест-кейсы функции аватара
}
```

## 🔗 Комбинирование с другими аннотациями

### С @Issue

```java
@Test
@TmsLink("TC-123")
@Issue("BUG-456")
void testWithTmsAndIssue() {
    // Ссылка на тест-кейс и связанный баг
}
```

### С @Description

```java
@Test
@TmsLink("TC-AUTH-001")
@Description("""
    Тест-кейс проверяет авторизацию пользователя.

    Ссылка на TMS с подробными шагами:
    - Предусловия
    - Шаги теста
    - Ожидаемый результат
    """)
void testWithDescription() {
    // Описание в коде + ссылка на TMS
}
```

### С @Severity и @Owner

```java
@Test
@Severity(SeverityLevel.CRITICAL)
@Owner("qa-team")
@TmsLink("TC-PAY-001")
void criticalPaymentTest() {
    // Критичный тест от команды QA с ссылкой на TMS
}
```

## 🎯 Рекомендации по использованию

### Когда использовать @TmsLink

#### ✅ Используйте для

```java
// Связь с тест-кейсом в TMS
@TmsLink("TC-123")

// Покрытие требований
@TmsLink("TC-REQ-001")

// Трассируемость
@TmsLink("C1234")  // TestRail ID
```

#### ❌ Не используйте для

```java
// Не используйте @TmsLink без реального тест-кейса в TMS
@TmsLink("temp-test")  // Нет тест-кейса в системе

// Для простых ссылок используйте @Link
@TmsLink(url = "https://example.com")  // Неправильно
// Используйте: @Link(name = "Docs", url = "https://example.com")
```

### Форматирование ID тест-кейсов

```java
// ✅ Понятные ID
@TmsLink("TC-AUTH-001")     // С префиксом и номером
@TmsLink("C1234")            // Короткие ID из TestRail
@TmsLink("API-USERS-GET")    // Описательные ID

// ❌ Неясные ID
@TmsLink("1")                // Неясно, что это
@TmsLink("test")             // Слишком общий
@TmsLink("temp")             // Временный ID
```

## 🎨 Практические примеры

### API тесты

```java
@Test
@TmsLink("API-USERS-001")
@DisplayName("GET /api/users - получить список пользователей")
void getUsersTest() {
    // API тест связан с тест-кейсом в TMS
}

@ParameterizedTest
@ValueSource(ints = {200, 404, 500})
@TmsLink("API-USERS-002")
void getUsersWithDifferentStatusCodes(int statusCode) {
    // Параметризованный тест для разных сценариев
}
```

### UI тесты

```java
@Test
@TmsLinks({
    @TmsLink("UI-LOGIN-001"),  // Открытие формы
    @TmsLink("UI-LOGIN-002"),  // Ввод данных
    @TmsLink("UI-LOGIN-003")   // Подтверждение
})
@DisplayName("Полный сценарий авторизации")
void fullLoginScenario() {
    // UI сценарий покрывает несколько тест-кейсов
}
```

### Регрессионные тесты

```java
@Test
@TmsLink("REG-PROD-123")
@Issue("PROJ-456")
@DisplayName("Регрессия: исправление бага с корзиной")
void regressionTest() {
    // Регрессионный тест связан с тест-кейсом и багом
}
```

### Smoke тесты

```java
@Test
@Severity(SeverityLevel.BLOCKER)
@TmsLink("SMOKE-001")
@DisplayName("[SMOKE] Проверка критических функций")
void smokeTest() {
    // Критичный smoke тест с тест-кейсом
}
```

## 📊 Покрытие тест-кейсов автоматизацией

### Полное покрытие

```java
@TmsLink("TC-AUTH-001")
@Test
void manualTestCaseAutomated() {
    // Тест-кейс был ручным, теперь автоматизирован
}
```

### Частичное покрытие

```java
@TmsLinks({
    @TmsLink("TC-AUTH-001"),  // Основной сценарий
    @TmsLink("TC-AUTH-002")   // Альтернативный сценарий
})
@Test
void partialAutomation() {
    // Один авто-тест покрывает несколько тест-кейсов
}
```

### Параметризованное покрытие

```java
@ParameterizedTest(name = "Сценарий {index}: {0}")
@ValueSource(strings = {"valid", "invalid", "empty"})
@TmsLink("TC-VAL-001")
void validationScenarios(String scenario) {
    // Параметризованный тест покрывает один тест-кейс с несколькими сценариями
}
```

## 🔍 Интеграция с разными TMS

### TestRail

```java
@TmsLink("C12345")  // Автоматически: https://testrail.example.com/.../cases/view/12345
void testRailIntegration() { }
```

### qTest

```java
@TmsLink("TC-12345")  // Автоматически: https://qtest.example.com/testcase/12345
void qTestIntegration() { }
```

### Allure TestOps

```java
@TmsLink("1234")  // Автоматически: https://testops.example.com/project/1/test/1234
void testOpsIntegration() { }
```

### Custom system (через @Link)

```java
@Link(name = "TC-12345", url = "https://custom-tms.com/testcases/12345", type = "tms")
void customTms() {
    // Для нестандартных систем используйте @Link(type = "tms", ...)
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/TmsLinkAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - TmsLink](https://allurereport.org/docs/junit5-reference/#tmslink)
- [TestRail Documentation](https://www.gurock.com/testrail/documentation/)
- [qTest Documentation](https://docs.qasymphony.com/)
- [Allure TestOps Documentation](https://qameta.io/docs/allure-testops/)
