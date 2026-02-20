# @Step — Декомпозиция тестов на шаги

## 📋 Описание

`@Step` позволяет разбить тест на логические шаги для лучшей читаемости отчёта. Шаги формируют иерархическую структуру, показывающую последовательность действий в тесте.

## 🎯 Зачем нужен @Step

- **Читаемость**: Понятная структура теста в отчёте
- **Дебаггинг**: Быстрое определение места падения теста
- **Документация**: Автоматическое описание шагов теста
- **Иерархия**: Вложенные шаги для сложных сценариев

## 🎯 Именование шагов в стиле Gherkin

Для наименования шагов используем ключевые слова Gherkin на русском языке. Важный принцип: разделяем действия пользователя и результаты, происходящие без его участия.

| Gherkin | Перевод | Когда использовать | Пример |
|----------|---------|------------------|--------|
| **Given** | Дано | Начальное состояние, подготовка данных | "Дано пользователь авторизован в системе" |
| **When** | Когда | Выполняемое действие пользователя | "Когда я нажимаю кнопку входа" |
| **Then** | Тогда | Проверка результата | "Тогда я вижу страницу профиля" |
| **And** | И | Дополнительное действие или условие | "И я ввожу email", "И система возвращает код 200" |
| **But** | Но | Альтернативный сценарий | "Но форма не валидна" |

### Принципы именования

1. **Действия пользователя** (When, And):
   - "Когда я нажимаю кнопку" - активное действие
   - "И я перехожу на страницу" - навигация
   - "И я ввожу данные" - ввод информации

2. **Результаты без участия пользователя** (Then, And):
   - "Тогда система возвращает код 200" - системный ответ
   - "И отображается сообщение об успехе" - автоматический результат
   - "И происходит редирект на dashboard" - системное поведение

## 💡 Три способа создания шагов

### 1. Аннотированные шаги (Annotated step)

Метод с аннотацией `@Step`:

```java
@Test
void testLogin() {
    givenUserExists();
    whenUserRequestsProfile();
    thenProfileIsReturned();
}

@Step("Дано пользователь авторизован в системе")
void givenUserExists() {
    // Предпосылка: создаём пользователя
}

@Step("Когда я запрашиваю профиль пользователя")
void whenUserRequestsProfile() {
    // Действие: запрос профиля
}

@Step("Тогда система возвращает профиль пользователя")
void thenProfileIsReturned() {
    // Проверка: профиль возвращён
}
```

### 2. Lambda-шаги (Lambda step)

Шаги через `Allure.step()`:

```java
@Test
void testLogin() {
    Allure.step("Дано приложение открыто", stepContext -> {
        // Предпосылка
        assertTrue(true);
    });

    Allure.step("Когда я выполняю действие", stepContext -> {
        // Действие
        assertTrue(true);
    });

    Allure.step("Тогда я вижу результат", stepContext -> {
        // Проверка
        assertTrue(true);
    });
}
```

![Lambda-шаги в отчёте Allure](screenshots/09_step/02-lambda-steps.png)

### 3. No-op шаги

Просто имя шага без действий:

```java
@Test
void testLogin() {
    Allure.step("Дано открыта страница авторизации");

    // Подготовка

    Allure.step("Когда я ввожу учётные данные");

    // Действие

    Allure.step("Тогда система выполняет переход на dashboard");

    // Проверка
}
```

## 🔤 Параметры в шагах

### Использование плейсхолдеров

```java
@Step("Когда я создаю пользователя с именем {0} и email {1}")
void createUser(String name, String email) {
    // {0} заменится на name
    // {1} заменится на email
}

@Step("Тогда система возвращает код ответа {0}")
void verifyResponseCode(int code) {
    // Проверка кода ответа
}
```

> 💡 **Примечание**: Также можно использовать именованные параметры `{name}`, `{email}` вместо `{0}`, `{1}`.

![Шаги с параметрами в отчёте Allure](screenshots/09_step/03-steps-with-parameters.png)

### Параметры через StepContext

```java
Allure.step("Когда я создаю нового пользователя", stepContext -> {
    String name = "Ivan";
    String email = "[email protected]";

    stepContext.parameter("name", name);
    stepContext.parameter("email", email);
    stepContext.parameter("role", "admin");
});

Allure.step("Тогда система возвращает статус создания", stepContext -> {
    stepContext.parameter("statusCode", 201);
    stepContext.parameter("userId", 12345);
});
```

## 📊 Иерархия шагов

### Вложенные шаги

```java
@Test
void complexTest() {
    // Уровень 1
    completeAuthentication();
}

@Step("Авторизация в системе")
void completeAuthentication() {
    // Уровень 2
    openLoginPage();
    enterCredentials();
    submitForm();
}

@Step("Когда я открываю страницу входа")
void openLoginPage() {
    // Открытие страницы
}

@Step("И я ввожу учётные данные")
void enterCredentials() {
    // Уровень 3 - вложенные шаги
    enterUsername();
    enterPassword();
}

@Step("И я ввожу логин")
void enterUsername() {
    // Ввод логина
}

@Step("И я ввожу пароль")
void enterPassword() {
    // Ввод пароля
}

@Step("И я нажимаю кнопку войти")
void submitForm() {
    // Отправка формы
}
```

### Структура в отчёте

```
Авторизация в системе
├── Когда я открываю страницу входа
├── И я ввожу учётные данные
│   ├── И я ввожу логин
│   └── И я ввожу пароль
└── И я нажимаю кнопку войти
```

![Иерархия вложенных шагов в отчёте Allure](screenshots/09_step/01-nested-steps.png)

## 🎨 Типы шагов

### Действия пользователя

```java
@Step("Когда я нажимаю на кнопку {0}")
void clickButton(String buttonName) {
    // Действие пользователя
}

@Step("И я ввожу текст {0} в поле {1}")
void enterText(String text, String fieldName) {
    // Ввод данных
}
```

### Проверки

```java
@Step("Тогда я вижу текст {0} на странице")
void verifyTextVisible(String text) {
    // Проверка видимости текста
}

@Step("И система отображает сообщение об ошибке")
void verifyErrorMessage() {
    // Проверка ошибки
}
```

### Получение данных

```java
@Step("Когда я получаю данные пользователя с ID {0}")
User getUserData(int userId) {
    // Получение данных
    return user;
}
```

### Навигация

```java
@Step("Когда я перехожу на страницу {0}")
void openPage(String pageName) {
    // Навигация
}

@Step("И система выполняет редирект на {0}")
void verifyRedirect(String url) {
    // Проверка редиректа
}
```

## 🔧 Продвинутые возможности

### Динамическое имя шага

```java
Allure.step("Когда я выполняю действие", stepContext -> {
    String status = "успешно";
    stepContext.name("Когда я выполняю действие " + status);
});
```

### Шаги с параметрами разного режима

```java
Allure.step("Авторизация", stepContext -> {
    stepContext.parameter("username", "testuser", Parameter.Mode.DEFAULT);
    stepContext.parameter("password", "secret", Parameter.Mode.MASKED);
    stepContext.parameter("sessionId", "abc-123", Parameter.Mode.HIDDEN);
    stepContext.parameter("timestamp", System.currentTimeMillis(), true);
});
```

### Условные шаги

```java
Allure.step("Когда я авторизуюсь через " + (useOAuth ? "OAuth" : "пароль"), stepContext -> {
    if (useOAuth) {
        loginWithOAuth();
    } else {
        loginWithPassword();
    }
});
```

### Возврат значения из шага

Lambda-шаг может возвращать значение, которое можно использовать в тесте:

#### Без параметров (простой вариант)

```java
@Test
void testWithReturnValue() {
    String userId = Allure.step("Когда я создаю нового пользователя", () -> {
        // Создаём пользователя и возвращаем ID
        return createUserApi("Ivan", "[email protected]");
    });

    // Используем возвращённое значение
    Allure.step("Тогда я получаю данные пользователя", () -> {
        User user = getUserApi(userId);
        // Проверки...
    });
}
```

#### С параметрами

```java
@Test
void testWithReturnValue() {
    String userId = Allure.step("Когда я создаю нового пользователя", stepContext -> {
        String name = "Ivan";
        String email = "[email protected]";

        stepContext.parameter("name", name);
        stepContext.parameter("email", email);

        // Создаём пользователя и возвращаем ID
        String createdUserId = createUserApi(name, email);
        return createdUserId; // Шаг возвращает значение
    });

    // Используем возвращённое значение
    Allure.step("Тогда я получаю данные пользователя", stepContext -> {
        stepContext.parameter("userId", userId);
        User user = getUserApi(userId);
        // Проверки...
    });
}
```

#### Возврат объектов

```java
@Test
void testWithObjectReturn() {
    User user = Allure.step("Когда я регистрирую пользователя", () -> {
        // Регистрируем и возвращаем объект User
        return registerUser("[email protected]", "pass123");
    });

    Allure.step("Тогда пользователь авторизован", () -> {
        assertTrue(user.isActive());
    });
}
```

#### Возврат коллекций

```java
@Test
void testWithCollectionReturn() {
    List<User> users = Allure.step("Когда я получаю список пользователей", () -> {
        return userService.getAllUsers();
    });

    Allure.step("Тогда список не пуст", () -> {
        assertFalse(users.isEmpty());
    });
}
```

#### Возврат Optional

```java
@Test
void testWithOptionalReturn() {
    Optional<User> maybeUser = Allure.step("Когда я ищу пользователя по email", () -> {
        return userRepository.findByEmail("[email protected]");
    });

    Allure.step("Тогда пользователь найден", () -> {
        assertTrue(maybeUser.isPresent());
        User user = maybeUser.get();
        // Проверки...
    });
}
```

## 📌 Рекомендации по использованию

### ✅ Хорошая практика

```java
// Использование ключевых слов Gherkin
@Step("Дано пользователь авторизован в системе")
void givenUserAuthenticated() { }

@Step("Когда я открываю страницу профиля")
void openProfilePage() { }

@Step("Тогда я вижу данные профиля")
void verifyProfileData() { }

z// Параметры в имени шага
@Step("Когда я создаю пользователя с именем {0}")
void createUser(String name) { }

@Step("Когда я создаю пользователя с именем {0} и email {1}")
void createUser(String name, String email) { }

// И разделение действий и результатов
@Step("И я нажимаю кнопку сохранения")
void clickSaveButton() { }

@Step("И система сохраняет изменения")
void verifyChangesSaved() { }

// Иерархия шагов
@Step("Авторизация пользователя")
void login() {
    openLoginPage();
    enterCredentials();
}
```

### ❌ Плохая практика

```java
// Слишком длинные имена
@Step("Открыть страницу авторизации в системе когда пользователь хочет залогиниться")
// Лучше: @Step("Дано открыта страница авторизации")

// Без параметров - непонятно, какие данные
@Step("Создать пользователя")
void createUser(String name, String email) {
    // Непонятно, какого пользователя
}
// Лучше: @Step("Когда я создаю пользователя с именем {0} и email {1}")

// Слишком детальные шаги
@Step("Когда я нажимаю левой кнопкой мыши по элементу")
// Лучше: @Step("Когда я нажимаю на элемент")

// Нет ключевых слов Gherkin
@Step("Открыть страницу")
// Лучше: @Step("Когда я открываю страницу")

// Не разделены действия и результаты
@Step("Открыть страницу и проверить данные")
// Лучше разбить на два шага:
// @Step("Когда я открываю страницу")
// @Step("Тогда я вижу данные")
```

## 🎨 Практические примеры

### API тест

```java
@Test
void apiTest() {
    Allure.step("Дано API готов к обработке запросов", step -> {
        step.parameter("endpoint", "/api/users");
        step.parameter("method", "POST");
    });

    Allure.step("Когда я создаю пользователя через API", step -> {
        String response = createUserApi();
        step.parameter("response", response);
    });

    Allure.step("Тогда система возвращает статус код 201", step -> {
        step.parameter("expectedCode", "201");
        verifyStatusCode(response, 201);
    });
}
```

### UI тест

```java
@Test
void uiTest() {
    // Given: открыта страница авторизации
    Allure.step("Дано открыта страница авторизации", () -> {
        driver.get("/login");
        verifyTitle("Вход в систему");
    });

    // When: ввод данных
    Allure.step("Когда я ввожу учётные данные", step -> {
        step.parameter("username", "[email protected]");
        step.parameter("password", "***", Parameter.Mode.MASKED);

        sendKeys(usernameField, "[email protected]");
        sendKeys(passwordField, "secret");
    });

    // Then: проверка
    Allure.step("Тогда система выполняет редирект на dashboard", () -> {
        verifyUrl("/dashboard");
    });
}
```

### Комплексный сценарий

```java
@Test
@DisplayName("Полный цикл покупки товара")
void purchaseFlow() {
    // Given: пользователь авторизован
    Allure.step("Дано пользователь авторизован в системе", () -> {
        login();
    });

    // When: поиск товара
    Allure.step("Когда я ищу товар iPhone 15", step -> {
        step.parameter("product", "iPhone 15");
        searchProduct("iPhone 15");
    });

    // When: добавление в корзину
    Allure.step("И я добавляю товар в корзину", () -> {
        addToCart();
    });

    // When: оформление
    Allure.step("И я перехожу к оформлению заказа", () -> {
        checkout();
    });

    // When: оплата
    Allure.step("И я оплачиваю заказ банковской картой", () -> {
        makePayment();
    });

    // Then: проверка
    Allure.step("Тогда система отображает подтверждение заказа", () -> {
        verifyOrderConfirmation();
    });
}

@Step("Дано пользователь авторизован в системе")
private void login() {
    openLoginPage();
    enterCredentials();
    submitForm();
}

@Step("Когда я ищу товар {0}")
private void searchProduct(String productName) {
    // ...
}

@Step("И я добавляю товар в корзину")
private void addToCart() {
    // ...
}

@Step("И я перехожу к оформлению заказа")
private void checkout() {
    // ...
}

@Step("И я оплачиваю заказ банковской картой")
private void makePayment() {
    // ...
}

@Step("Тогда система отображает подтверждение заказа")
private void verifyOrderConfirmation() {
    // ...
}
```

## 🔗 Комбинирование аннотированных и lambda шагов

```java
@Test
void mixedSteps() {
    // Аннотированный шаг
    annotatedMethodStep();

    // Lambda шаг
    Allure.step("Когда я выполняю действие", () -> {
        // Код
    });

    // No-op шаг
    Allure.step("И система возвращает результат");
}

@Step("Когда я выполняю аннотированный метод")
private void annotatedMethodStep() {
    // Код
}
```

## 📊 Отображение в отчёте Allure

### Структура шагов

```
Тест: Полный цикл покупки
├── Дано пользователь авторизован в системе
│   ├── Когда я открываю страницу входа
│   ├── И я ввожу учётные данные
│   │   ├── И я ввожу логин
│   │   └── И я ввожу пароль
│   └── И я нажимаю кнопку войти
├── Когда я ищу товар iPhone 15
├── И я добавляю товар в корзину
├── И я перехожу к оформлению заказа
├── И я оплачиваю заказ
└── Тогда система отображает подтверждение заказа
```

### Индикация статусов

- <span style="color: green">Зеленый</span> — шаг прошёл успешно
- <span style="color: red">Красный</span> — шаг упал с ошибкой
- <span style="color: blue">Синий</span> — шаг в процессе выполнения
- <span style="color: gray">Серый</span> — шаг пропущен

## 🔍 Дебаггинг с шагами

Шаги помогают быстро найти место падения теста:

```java
@Test
void complexTest() {
    Allure.step("Дано подготовлены данные для теста", () -> {
        // Если упадёт здесь, сразу видно в отчёте
    });

    Allure.step("Когда я выполняю основной сценарий", () -> {
        // Если упадёт здесь, отчёт покажет конкретный шаг
    });

    Allure.step("Тогда я проверяю результаты", () -> {
        // Если упадёт здесь, проблема в проверках
    });
}
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/StepAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Steps](https://allurereport.org/docs/junit5-reference/#test-steps)
- [Allure Best Practices - Steps](https://qameta.io/docs/allure/2.terminology/)
