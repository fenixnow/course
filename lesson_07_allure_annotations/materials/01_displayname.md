# @DisplayName — Название теста в отчёте Allure

## 📋 Описание

`@DisplayName` — это стандартная аннотация JUnit 5 для задания названия теста. Это название отображается в отчёте Allure как основное имя теста.

## 🎯 Зачем нужен @DisplayName

- **Читаемость отчётов**: Понятные имена вместо `test1()`, `test2()`
- **Русский язык**: Поддержка Unicode для локализованных названий
- **Эмодзи**: Визуальное выделение важных тестов 🎉
- **Плейсхолдеры**: Динамические подстановки в параметризованных тестах

## 💡 Базовое использование

```java
@Test
@DisplayName("Проверка авторизации пользователя")
void testAuthentication() {
    // код теста
}
```

## 🔤 Поддержка Unicode

```java
@Test
@DisplayName("Проверка авторизации пользователя 🇷🇺")
void testWithUnicode() {
    // Поддерживаются любые Unicode символы
}
```

## 📝 Плейсхолдеры для параметризованных тестов

При использовании `@ParameterizedTest` можно использовать специальные плейсхолдеры в `@DisplayName`:

| Плейсхолдер | Описание |
|------------|----------|
| `{displayName}` | Значение из @DisplayName |
| `{index}` | Номер итерации (0, 1, 2, ...) |
| `{arguments}` | Все аргументы |
| `{0}`, `{1}` | Конкретный аргумент по индексу |

```java
@ParameterizedTest(name = "Тест с пользователем: {0}")
@ValueSource(strings = {"user1", "user2"})
void testWithUser(String username) {
    // В отчёте будет:
    // "Тест с пользователем: user1"
    // "Тест с пользователем: user2"
}
```

## 🔧 Динамическое изменение названия

Название можно изменить программно во время выполнения теста:

```java
@Test
void dynamicName() {
    Allure.getLifecycle().updateTestCase(result -> {
        result.setName("Динамическое название, заданное во время выполнения");
    });
}
```

## 📌 Рекомендации по использованию

### ✅ Хорошее название

```java
@DisplayName("Успешная авторизация с валидными данными")
@DisplayName("[API] GET /users возвращает список пользователей")
@DisplayName("Проверка критической функциональности")
```

### ❌ Плохое название

```java
@DisplayName("тест1")
@DisplayName("checkAuth")
@DisplayName("Тест проверки того, что пользователь может войти в систему когда он вводит правильный пароль")
```

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/DisplayNameAnnotationTest.java`

## 📸 Примеры из отчёта Allure

Ниже представлены примеры того, как различные варианты использования `@DisplayName` отображаются в отчёте Allure:

### Обзор всех тестов урока

![Обзор тестов](screenshots/01_displayname/01_overview.png)

На этой странице видны все тесты класса с их названиями в отчёте Allure.

### Параметризованный тест с плейсхолдерами

![Параметризованный тест](screenshots/01_displayname/02_parameterized_test_details.png)

Детальная страница параметризованного теста. Обратите внимание на подстановку параметра `{0}` в названии теста и секцию **Parameters**.

### Поддержка Unicode и эмодзи

![Unicode и эмодзи](screenshots/01_displayname/03_unicode_emoji.png)

Тест с названием на русском языке и эмодзи флага 🇷🇺 корректно отображается в отчёте.

### Динамическое изменение названия

![Динамическое название](screenshots/01_displayname/04_dynamic_name.png)

Название теста было изменено программно через `Allure.getLifecycle().updateTestCase()` во время выполнения.

## 📖 Полезные ссылки

- [JUnit 5 User Guide - @DisplayName](https://junit.org/junit5/docs/current/user-guide/#writing-tests-display-names)
- [Allure JUnit 5 - Title](https://allurereport.org/docs/junit5-reference/#title)
- [Unicode Characters in Test Names](https://junit.org/junit5/docs/current/user-guide/#writing-tests-display-names)
