# Параметризованные тесты

## 📋 Описание

Параметризованные тесты позволяют запускать один тест с разными наборами данных. Allure предоставляет специальные средства для отображения параметров в отчёте.

## 🎯 Зачем нужны параметры

- **Повторное использование**: Один тест для множества сценариев
- **Отображение**: Понятные имена в отчёте для каждого набора данных
- **Отслеживание**: История запусков для каждого набора параметров
- **Маскирование**: Скрытие чувствительных данных (пароли, токены)

## 💡 @ParameterizedTest с @ValueSource

### Базовый пример

```java
@ParameterizedTest
@ValueSource(strings = {"user1", "user2", "user3"})
void testWithDifferentUsers(String username) {
    // Тест запустится 3 раза с разными username
}
```

### С именем в отчёте

```java
@ParameterizedTest(name = "Проверка пользователя: {0}")
@ValueSource(strings = {"user1", "user2", "user3"})
void testWithName(String username) {
    // В отчёте будет:
    // "Проверка пользователя: user1"
    // "Проверка пользователя: user2"
    // "Проверка пользователя: user3"
}
```

![Параметризованный тест с именованными параметрами в отчёте](screenshots/11_parameters/03-parameterized-test.png)

### С несколькими параметрами

```java
@ParameterizedTest(name = "{index}: {0} - {1}")
@CsvSource({
    "user1, pass1",
    "user2, pass2",
    "user3, pass3"
})
void testWithCredentials(String username, String password) {
    // В отчёте:
    // "1: user1 - pass1"
    // "2: user2 - pass2"
    // "3: user3 - pass3"
}
```

## 🔧 Параметры через Allure

### Статические параметры

```java
@Test
void staticParameters() {
    // Параметр отображается в таблице
    Allure.parameter("username", "testuser");
    Allure.parameter("email", "[email protected]");
    Allure.parameter("role", "admin");
}
```

### Динамические параметры

```java
@Test
void dynamicParameters() {
    String environment = System.getProperty("env", "dev");
    int userId = 12345;

    Allure.parameter("environment", environment);
    Allure.parameter("userId", String.valueOf(userId));
    Allure.parameter("timestamp", String.valueOf(System.currentTimeMillis()));
}
```

![Динамические параметры через Allure.parameter() в отчёте](screenshots/11_parameters/01-dynamic-parameters.png)

## 📝 Режимы отображения параметров

### DEFAULT — обычное отображение

```java
Allure.parameter("username", "testuser", Parameter.Mode.DEFAULT);
// В отчёте: username = "testuser"
```

### MASKED — скрытие значения

```java
Allure.parameter("password", "secret123", Parameter.Mode.MASKED);
// В отчёте: password = "********"
```

![Комбинированные режимы параметров (DEFAULT и MASKED) в отчёте](screenshots/11_parameters/02-masked-parameters.png)

### HIDDEN — скрытие параметра

```java
Allure.parameter("sessionId", "abc-123", Parameter.Mode.HIDDEN);
// Параметр не отображается в отчёте
```

### EXCLUDED — исключение из истории

```java
Allure.parameter("requestId", UUID.randomUUID().toString(), true);
// Параметр исключается из сравнения при анализе истории
```

## 🎨 Практические примеры

### API тесты с параметрами

```java
@ParameterizedTest(name = "GET /users/{id} - ID={0}")
@ValueSource(ints = {1, 2, 3, 100, 404})
void getUserById(int userId) {
    // Тестируем получение разных пользователей
    Allure.parameter("endpoint", "/api/users/" + userId);
    Allure.parameter("method", "GET");

    // Выполнение запроса
    // ...
}
```

### Тесты с окружениями

```java
@ParameterizedTest(name = "Тест в окружении: {0}")
@ValueSource(strings = {"dev", "staging", "production"})
void testInEnvironment(String environment) {
    Allure.parameter("environment", environment);
    Allure.parameter("baseUrl", getBaseUrl(environment));

    // Тест для каждого окружения
}
```

### Скрытие чувствительных данных

```java
@Test
void testWithSensitiveData() {
    // Открытые параметры
    Allure.parameter("username", "testuser", Parameter.Mode.DEFAULT);

    // Скрытые параметры
    Allure.parameter("password", "Secret123!", Parameter.Mode.MASKED);
    Allure.parameter("apiToken", "tok_abc123xyz", Parameter.Mode.MASKED);
    Allure.parameter("sessionId", "sess-xyz", Parameter.Mode.HIDDEN);
}
```

### Исключение уникальных значений

```java
@Test
void testWithUniqueId() {
    // Эти параметры меняются каждый раз
    Allure.parameter("timestamp", String.valueOf(System.currentTimeMillis()), true);
    Allure.parameter("uuid", UUID.randomUUID().toString(), true);
    Allure.parameter("requestId", "req-" + System.nanoTime(), true);

    // Они не влияют на определение "уникальности" теста в истории
}
```

## 📌 Использование @Param

### Статический параметр

```java
@Test
@Param(value = "environment", mode = Parameter.Mode.DEFAULT)
void testWithAnnotation() {
    // Также можно использовать аннотацию @Param
    // (если доступна в вашей версии Allure)
}
```

## 🎯 Рекомендации по использованию

### ✅ Хорошая практика

```java
// Понятные имена параметров
Allure.parameter("username", "testuser");
Allure.parameter("userId", "12345");

// Скрывать чувствительные данные
Allure.parameter("password", "secret", Parameter.Mode.MASKED);
Allure.parameter("token", "xxx", Parameter.Mode.MASKED);

// Исключать уникальные значения
Allure.parameter("requestId", UUID.randomUUID().toString(), true);
```

### ❌ Плохая практика

```java
// Забыть скрыть пароль
Allure.parameter("password", "MySecret123!");
// Лучше: Allure.parameter("password", "secret", Parameter.Mode.MASKED)

// Не использовать исключение для уникальных значений
Allure.parameter("timestamp", System.currentTimeMillis());
// Каждый запуск будет "новым тестом" в истории
// Лучше: Allure.parameter("timestamp", value, true)

// Слишком много параметров
for (int i = 0; i < 100; i++) {
    Allure.parameter("param" + i, value);
}
// Перегружает отчёт. Используйте вложение.
```

## 🔗 Комбинирование параметров

### Параметризованный тест с Allure параметрами

```java
@ParameterizedTest(name = "Авторизация: {0}")
@ValueSource(strings = {"standard", "oauth", "saml"})
void testAuthTypes(String authType) {
    // Параметр из @ValueSource
    // Дополнительные параметры через Allure
    Allure.parameter("authType", authType);
    Allure.parameter("environment", "production");
    Allure.parameter("maxRetries", "3");
}
```

### Параметры из метода

```java
@ParameterizedTest
@MethodSource("provideUsers")
void testWithMethodSource(User user) {
    // Параметры из метода-источника
    Allure.parameter("userId", String.valueOf(user.getId()));
    Allure.parameter("username", user.getUsername());
    Allure.parameter("role", user.getRole());

    // Дополнительные параметры
    Allure.parameter("testEnvironment", "staging");
}

private static Stream<Arguments> provideUsers() {
    return Stream.of(
        Arguments.of(new User(1, "admin", "ADMIN")),
        Arguments.of(new User(2, "user", "USER"))
    );
}
```

## 📊 Отображение в отчёте Allure

### В карточке теста

Параметры отображаются в разделе "Parameters":
```
Parameters:
  username: testuser
  password: ********
  userId: 12345
  environment: production
```

### В истории запусков

- Параметры с `excluded=false` влияют на уникальность теста
- Параметры с `excluded=true` игнорируются при сравнении запусков
- Параметры с `mode=HIDDEN` не отображаются

### В таблице параметризованных тестов

```
Test Case 1: user1
  Parameters:
    username: user1
    role: admin

Test Case 2: user2
  Parameters:
    username: user2
    role: user
```

## 🔗 Практические сценарии

### Сценарий 1: API тест с разными статус-кодами

```java
@ParameterizedTest(name = "GET /users/{id} - expected status {0}")
@ValueSource(ints = {200, 404, 500})
void getUserWithDifferentStatuses(int expectedStatus) {
    int userId = 1;
    String endpoint = "/api/users/" + userId;

    Allure.parameter("endpoint", endpoint);
    Allure.parameter("method", "GET");
    Allure.parameter("expectedStatus", String.valueOf(expectedStatus));

    // Выполнение запроса и проверка
    // ...
}
```

### Сценарий 2: UI тест с разными данными

```java
@ParameterizedTest(name = "Регистрация с email: {0}")
@ValueSource(strings = {
    "[email protected]",
    "[email protected]",
    "invalid-email"
})
void testRegistration(String email) {
    Allure.parameter("email", email);
    Allure.parameter("testType", "validation");

    // Тест регистрации
    // ...
}
```

### Сценарий 3: Тесты с конфигурациями

```java
@ParameterizedTest(name = "{index}: {0} - память={1}GB, CPU={2} cores")
@CsvSource({
    "small, 2, 2",
    "medium, 4, 4",
    "large, 8, 8"
})
void testWithConfig(String size, int memory, int cpu) {
    Allure.parameter("config", size);
    Allure.parameter("memoryGB", String.valueOf(memory));
    Allure.parameter("cpuCores", String.valueOf(cpu));

    // Тест с конфигурацией
    // ...
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/ParameterizedTestAnnotation.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Parameters](https://allurereport.org/docs/junit5-reference/#parametrized-tests)
- [JUnit 5 Parameterized Tests](https://junit.org/junit5/docs/current/user-guide/#writing-tests-parameterized-tests)
- [Allure Parameterization Guide](https://allurereport.org/docs/guides/junit5-parametrization/)
