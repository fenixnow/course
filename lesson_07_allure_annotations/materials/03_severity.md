# @Severity — Уровень критичности теста

## ⚠️ Важное примечание

> **В нашей компании эта аннотация не используется.**
>
> **При публикации результатов в Allure TestOps аннотация @Severity по умолчанию не работает и не отображается в отчётах.**
>
> Этот материал предоставляется для ознакомления с возможностями Allure, но не применяется в наших проектах.

## 📋 Описание

`@Severity` указывает на важность теста и влияет на его отображение и сортировку в отчёте Allure. Это помогает приоритизировать тесты при анализе результатов.

## 🎯 Зачем нужен @Severity

- **Приоритизация**: Сортировка тестов по критичности (важные первыми)
- **Фильтрация**: Отображение только критичных тестов в отчёте
- **Анализ**: Быстрый поиск проблем в важных функциях
- **Планирование**: Запуск в первую очередь критичных тестов

## 📊 Уровни критичности

По убыванию важности:

| Уровень | Описание | Когда использовать |
|---------|----------|-------------------|
| `BLOCKER` | Критическая ошибка, блокирующая систему | Потеря данных, невозможность входа, полный отказ сервиса |
| `CRITICAL` | Критическая функциональность не работает | Основные функции не работают, значительное ухудшение |
| `NORMAL` | Обычная функциональность (по умолчанию) | Стандартные тесты, основные пользовательские сценарии |
| `MINOR` | Незначительная проблема | Некритичный UI дефект, обход возможен |
| `TRIVIAL` | Тривиальная проблема | Опечатки, косметические дефекты |

## 💡 Базовое использование

### Пример отчета Allure

![Allure Report - Обзор тестов с @Severity](screenshots/03_severity/01-overview.png)

### Блокирующий тест

```java
@Test
@Severity(SeverityLevel.BLOCKER)
void paymentSystemTest() {
    // Если платёжи не работают — бизнес теряет деньги
}
```

![BLOCKER - Критическая ошибка](screenshots/03_severity/02-blocker.png)

### Критический тест

```java
@Test
@Severity(SeverityLevel.CRITICAL)
void userAuthenticationTest() {
    // Основная функциональность не работает
}
```

![CRITICAL - Критическая функциональность](screenshots/03_severity/03-critical.png)

### Обычный тест

```java
@Test
@Severity(SeverityLevel.NORMAL)
void userProfileUpdateTest() {
    // Стандартная функциональность
    // Это значение по умолчанию, если @Severity не указан
}
```

![NORMAL - Обычная функциональность](screenshots/03_severity/04-normal.png)

### Незначительный тест

```java
@Test
@Severity(SeverityLevel.MINOR)
void uiFontColorTest() {
    // Цвет шрифта не совсем соответствует дизайну
    // Функциональность работает, но есть косметический дефект
}
```

![MINOR - Незначительная проблема](screenshots/03_severity/05-minor.png)

### Тривиальный тест

```java
@Test
@Severity(SeverityLevel.TRIVIAL)
void copyrightYearTest() {
    // Проверка года в копирайте
    // Не влияет на функциональность
}
```

![TRIVIAL - Тривиальная проблема](screenshots/03_severity/06-trivial.png)

## 🔧 Динамическое назначение критичности

Уровень критичности можно назначить программно:

```java
@Test
void dynamicSeverity() {
    boolean isProduction = true;

    if (isProduction) {
        Allure.label("severity", "critical");
    } else {
        Allure.label("severity", "normal");
    }
}
```

![Динамическое назначение критичности](screenshots/03_severity/07-dynamic-severity.png)

### На основе условий теста

```java
@Test
void severityBasedOnFeature() {
    String feature = "payments";

    // Критичность зависит от тестируемой функции
    if ("payments".equals(feature) || "auth".equals(feature)) {
        Allure.label("severity", SeverityLevel.BLOCKER.value());
    } else {
        Allure.label("severity", SeverityLevel.NORMAL.value());
    }
}
```

![Динамическая критичность на основе условий](screenshots/03_severity/08-dynamic-conditional.png)

## 📌 Рекомендации по использованию

### Правила назначения критичности

1. **BLOCKER** — когда:
   - Потеря данных
   - Невозможность входа в систему
   - Полный отказ сервиса
   - Уязвимости безопасности

2. **CRITICAL** — когда:
   - Основной функционал не работает
   - Важный пользовательский сценарий невозможен
   - Значительное ухудшение производительности

3. **NORMAL** — когда:
   - Стандартная функциональность
   - Регрессионные тесты
   - Основные пользовательские сценарии

4. **MINOR** — когда:
   - Некритичный UI дефект
   - Несущественная потеря функциональности
   - Работа вокруг возможна

5. **TRIVIAL** — когда:
   - Опечатки в тексте
   - Косметические дефекты
   - Не влияет на функциональность

### ✅ Примеры хорошего использования

```java
// Блокирующая проблема
@Severity(SeverityLevel.BLOCKER)
@Test
@DisplayName("Платёжная система недоступна")
void paymentSystemDown() {
    // Бизнес теряет деньги каждую минуту
}
```

![Пример: Проверка критической функции оплаты (BLOCKER)](screenshots/03_severity/10-example-payment.png)

```java
// Критическая проблема
@Severity(SeverityLevel.CRITICAL)
@Test
@DisplayName("Невозможно зарегистрироваться")
void registrationFails() {
    // Новые пользователи не могут создать аккаунт
}

// Обычный тест
@Severity(SeverityLevel.NORMAL)
@Test
@DisplayName("Просмотр каталога товаров")
void viewCatalog() {
    // Стандартная функциональность
}

// Незначительная проблема
@Severity(SeverityLevel.MINOR)
@Test
@DisplayName("Проверка вспомогательной функции")
void auxiliaryFeatureCheck() {
    // Второстепенная функциональность
}
```

![Пример: Проверка вспомогательной функции (MINOR)](screenshots/03_severity/11-example-auxiliary.png)

### ❌ Ошибки при назначении

```java
// ❌ Не используйте BLOCKER для мелких проблем
@Severity(SeverityLevel.BLOCKER)
@Test
@DisplayName("Цвет кнопки не соответствует дизайну")
void buttonColorTest() {
    // Это TRIVIAL или MINOR, не BLOCKER!
}

// ❌ Не забывайте про @Severity для важных тестов
@Test
@DisplayName("Авторизация пользователя")
void loginTest() {
    // Должен быть CRITICAL или BLOCKER!
}
```

### Тест без @Severity

Если аннотация @Severity не указана, тест по умолчанию получает уровень NORMAL:

```java
@Test
@DisplayName("Тест без указания @Severity")
void defaultSeverity() {
    // По умолчанию будет NORMAL
}
```

![Тест без @Severity (по умолчанию NORMAL)](screenshots/03_severity/09-default-severity.png)

## 🎨 Примеры для разных типов тестов

### API тесты

```java
@Severity(SeverityLevel.CRITICAL)
@Test
@DisplayName("POST /api/auth/login")
void loginApiTest() {
    // Критично для работы приложения
}

@Severity(SeverityLevel.NORMAL)
@Test
@DisplayName("GET /api/users")
void getUsersApiTest() {
    // Важная, но не критичная функция
}
```

### UI тесты

```java
@Severity(SeverityLevel.BLOCKER)
@Test
@DisplayName("Проверка формы входа")
void loginFormTest() {
    // Без входа пользователи не могут использовать приложение
}

@Severity(SeverityLevel.MINOR)
@Test
@DisplayName("Проверка отображения подсказки")
void tooltipTest() {
    // Незначительный UI элемент
}
```

### Smoke тесты

```java
@Severity(SeverityLevel.BLOCKER)
@Test
@DisplayName("[SMOKE] Проверка критических функций")
void smokeTest() {
    // Smoke тесты всегда BLOCKER или CRITICAL
}
```

### Регрессионные тесты

```java
@Severity(SeverityLevel.CRITICAL)
@Test
@DisplayName("Регрессия: баг #PROJ-123")
void regressionTest() {
    // Проверка исправления критического бага
}
```

## 📊 Влияние на отчёт Allure

### Сортировка тестов

В отчёте Allure тесты с более высоким уровнем критичности отображаются первыми:
1. BLOCKER (красный индикатор)
2. CRITICAL (оранжевый индикатор)
3. NORMAL (синий индикатор)
4. MINOR (зелёный индикатор)
5. TRIVIAL (серый индикатор)

### Фильтрация

В отчёте можно отфильтровать тесты по критичности:
- Показать только BLOCKER и CRITICAL
- Скрыть TRIVIAL тесты
- Анализировать только упавшие тесты определённой критичности

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/SeverityAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Severity](https://allurereport.org/docs/junit5-reference/#severity)
- [Severity Best Practices](https://qameta.io/docs/allure/2.terminology/)
