# Организация тестов (Suite-based hierarchy)

## 📋 Описание

Suite-based иерархия в Allure позволяет создавать структурированное дерево тестов. В JUnit 5 для этого используются аннотации `@DisplayName` и `@Nested`.

## ⭐ Важное примечание

> **Использование `@DisplayName` и `@Nested` является основным способом организации suite-based иерархии в JUnit 5.**
>
> **`Allure.suite()` используется только в специфических случаях, когда нужна динамическая организация.**

### Почему @DisplayName + @Nested — это основной подход

1. **Нативная поддержка JUnit 5**: Стандартный механизм фреймворка
2. **Структура в коде**: Иерархия видна непосредственно в исходниках
3. **Автоматическая интеграция**: Allure автоматически подхватывает эту структуру
4. **Читаемость**: Код сам документирует свою организацию
5. **Переиспользование setup**: `@BeforeEach` и `@AfterEach` работают на разных уровнях вложенности

## 🎯 Зачем нужна организация тестов

- **Группировка**: Логическая организация тестов по модулям и функциям
- **Иерархия**: Древовидная структура для навигации
- **Навигация**: Быстрый поиск нужных тестов в отчёте
- **Организация**: Разделение по типам (smoke, regression, e2e)

## 💡 Как формируется иерархия

```
@DisplayName на классе (корневой suite)
    └── @Nested класс (вложенный suite)
            └── @DisplayName на методе (конкретный тест)
```

## 🏗️ Базовое использование

### @DisplayName на тестовом классе

```java
@DisplayName("REST API Тесты")
class RestApiTests {

    @Test
    @DisplayName("Получить список пользователей")
    void getUsers() {
        // Иерархия: REST API Тесты -> Получить список пользователей
    }
}
```

### @DisplayName + @Nested для иерархии

```java
@DisplayName("REST API Тесты")
class RestApiTests {

    @Nested
    @DisplayName("Пользователи")
    class UsersTests {

        @Test
        @DisplayName("Получить список пользователей")
        void getUsers() {
            // Иерархия: REST API Тесты -> Пользователи -> Получить список пользователей
        }

        @Test
        @DisplayName("Создать нового пользователя")
        void createUser() {
            // Иерархия: REST API Тесты -> Пользователи -> Создать нового пользователя
        }
    }

    @Nested
    @DisplayName("Товары")
    class ProductsTests {
        // Тесты товаров
    }
}
```

### Вложенность любого уровня

```java
@DisplayName("Stack Test Suite")
class StackTest {

    @Nested
    @DisplayName("when new")
    class WhenNew {

        @Test
        @DisplayName("is empty")
        void isEmpty() {
            // Stack Test Suite -> when new -> is empty
        }

        @Nested
        @DisplayName("after pushing an element")
        class AfterPushing {

            @Test
            @DisplayName("is not empty")
            void isNotEmpty() {
                // Stack Test Suite -> when new -> after pushing an element -> is not empty
            }
        }
    }
}
```

## 🎨 Практические примеры из кода

### Пример из SuiteHierarchyTest.java

```java
@DisplayName("Урок 12: Suite-based иерархия")
public class SuiteHierarchyTest {

    @Nested
    @DisplayName("Пользовательский модуль")
    class UserModuleTests {

        @Test
        @DisplayName("Авторизация")
        void authTest() {
            // Урок 12 -> Пользовательский модуль -> Авторизация
        }

        @Test
        @DisplayName("Профиль пользователя")
        void profileTest() {
            // Урок 12 -> Пользовательский модуль -> Профиль пользователя
        }
    }

    @Nested
    @DisplayName("Smoke")
    class SmokeTests {

        @Test
        @DisplayName("Критическая функциональность")
        void criticalFunctionalityTest() {
            // Урок 12 -> Smoke -> Критическая функциональность
        }
    }
}
```

![Пример иерархии из SuiteHierarchyTest](screenshots/12_hierarchy/01-suite-hierarchy-displayname.png)

## 📊 Организация по типам тестов

### Smoke тесты

```java
@Nested
@DisplayName("Smoke")
class SmokeTests {

    @Test
    @DisplayName("Критическая функциональность")
    void criticalTest() {
        // Иерархия: Корень -> Smoke -> Критическая функциональность
    }
}
```

### Regression тесты

```java
@Nested
@DisplayName("Full Regression")
class RegressionTests {

    @Test
    @DisplayName("Регистрация нового пользователя")
    void userRegistrationTest() {
        // Иерархия: Корень -> Full Regression -> Регистрация нового пользователя
    }
}
```

### Bug fixes

```java
@Nested
@DisplayName("Исправленные баги")
class BugFixTests {

    @Test
    @DisplayName("Покупка товара")
    void purchaseFlowTest() {
        // Иерархия: Корень -> Исправленные баги -> Покупка товара
    }
}
```

![Группировка по типам тестов (Smoke, Regression, Bug fixes)](screenshots/12_hierarchy/03-grouping-by-test-types.png)

## 🎨 Группировка по модулям

### Пользовательский модуль

```java
@Nested
@DisplayName("Пользовательский модуль")
class UserModuleTests {

    @Test
    @DisplayName("Авторизация")
    void authTest() { }

    @Test
    @DisplayName("Профиль пользователя")
    void profileTest() { }

    @Test
    @DisplayName("Настройки")
    void settingsTest() { }
}
```

### Модуль каталога

```java
@Nested
@DisplayName("Каталог товаров")
class CatalogTests {

    @Test
    @DisplayName("Поиск товаров")
    void searchTest() { }

    @Test
    @DisplayName("Фильтрация")
    void filterTest() { }
}
```

### Иерархия в отчёте Allure

```
Урок 12: Suite-based иерархия
├── Пользовательский модуль
│   ├── Авторизация
│   ├── Профиль пользователя
│   └── Настройки
└── Каталог товаров
    ├── Поиск товаров
    └── Фильтрация
```

## 📌 Package-based иерархия

Дополнительно к @DisplayName, Allure автоматически создаёт иерархию на основе пакетов:

```
vkusvill (root package)
└── allure
    └── basics
        └── SuiteHierarchyTest
```

В отчёте Allure это комбинируется с suite-based иерархией от @DisplayName.

## 🔧 Альтернативный подход: Allure.suite()

`Allure.suite()` — это **программный способ** указать suite. Используется в специфических случаях.

### Когда использовать Allure.suite()

1. **Динамическая организация** — когда имя suite зависит от данных:

```java
@Test
void dynamicEnvironment() {
    String environment = System.getProperty("test.env", "dev");
    Allure.suite(environment.toUpperCase() + " Tests");
    // Создаст suite: DEV Tests, PROD Tests и т.д.
}
```

2. **Плоская структура** — когда нет вложенных классов:

```java
@Test
void simpleTest() {
    Allure.suite("Авторизация");
    // Для одного теста проще использовать, чем создавать @Nested класс
}
```

3. **Миграция legacy кода** — при переходе со старых тестов:

```java
// Старый подход без @Nested
@Test
void legacyTest() {
    Allure.suite("Legacy Tests");
}
```

### ❌ Избегайте Allure.suite(), когда можно использовать @DisplayName

```java
// ❌ Плохо - статическое имя можно вынести в @Nested
@Test
void testWithStaticSuite() {
    Allure.suite("Авторизация"); // Статическая строка
}

// ✅ Хорошо - структура видна в коде
@Nested
@DisplayName("Авторизация")
class AuthTests {
    @Test
    void loginTest() { }
}
```

## 🎯 Рекомендации по использованию

### ✅ Наиболее предпочтительный подход: @DisplayName + @Nested

```java
@DisplayName("REST API Тесты")
class RestApiTests {

    @Nested
    @DisplayName("Пользователи")
    class UsersTests {

        @Test
        @DisplayName("Получить список пользователей")
        void getUsers() { }
    }
}
```

**Преимущества:**
- ✅ Структура видна в коде
- ✅ Нативная поддержка JUnit 5
- ✅ Автоматически интегрируется с Allure
- ✅ Возможность использовать `@BeforeEach`/`@AfterEach` на разных уровнях
- ✅ Легко поддерживать и расширять

### ⚠️ Allure.suite() — только при необходимости

Используйте только когда:
- Нужно динамически менять имя suite на основе данных
- Тест в плоской структуре без вложенных классов
- Мигрируете legacy код

### ✅ Хорошая практика

```java
// Понятные имена в @DisplayName
@DisplayName("Авторизация")
@DisplayName("REST API тесты")
@DisplayName("Smoke тесты")

// Логическая группировка через @Nested
@Nested
@DisplayName("Каталог")
class CatalogTests { }

// Последовательная иерархия
@Nested
@DisplayName("Пользователи")
class UsersTests { }
```

### ❌ Плохая практика

```java
// Неясные имена
@DisplayName("test1")
@DisplayName("tests")
// Непонятно, что тестируется

// ❌ Отказ от организации без @DisplayName
@Test
void someTestWithoutContext() {
    // Непонятно, к какому модулю относится тест
}

// ❌ Избыточное использование Allure.suite()
@Test
void testWithStaticSuite() {
    Allure.suite("Авторизация"); // Лучше вынести в @Nested
}
```

## 🔗 Комбинирование с другими аннотациями

### С @Tag

```java
@Nested
@DisplayName("API тесты")
@Tag("api")
class ApiTests {

    @Test
    @Tag("users")
    @DisplayName("Получить пользователей")
    void getUsers() { }
}
```

### С @Severity (Allure)

```java
@Nested
@DisplayName("Smoke тесты")
class SmokeTests {

    @Test
    @Severity(SeverityLevel.BLOCKER)
    @DisplayName("Критическая функциональность")
    void criticalTest() { }
}
```

## 📊 Отображение в отчёте Allure

### Дерево suites

В навигации отчёта:
```
📁 Урок 12: Suite-based иерархия
  📁 Пользовательский модуль
    ✅ Авторизация
    ✅ Профиль пользователя
  📁 Smoke
    ✅ Критическая функциональность
```

### Комбинированная иерархия

Allure комбинирует:
- **Package-based**: `vkusvill.allure.basics`
- **Suite-based**: из `@DisplayName` и `@Nested`

Результат:
```
vkusvill
└── allure
    └── basics
        └── Урок 12: Suite-based иерархия
            └── Пользовательский модуль
```

## 📚 Полный пример

Все примеры из этого урока находятся в файле:
`examples/src/test/java/vkusvill/allure/basics/SuiteHierarchyTest.java`

## 📖 Полезные ссылки

- [JUnit 5 User Guide - @Nested Tests](https://junit.org/junit5/docs/current/user-guide/#writing-tests-nested)
- [JUnit 5 User Guide - @DisplayName](https://junit.org/junit5/docs/current/user-guide/#writing-tests-display-names)
- [Allure JUnit 5 - Suite-based hierarchy](https://allurereport.org/docs/junit5-reference/#suite-based-hierarchy)

## 🎯 Сравнение подходов

### @DisplayName + @Nested (рекомендуется)

```java
@DisplayName("API тесты")
class ApiTests {
    @Nested
    @DisplayName("Пользователи")
    class UsersTests { }
}
```

### Allure.suite() (альтернатива)

```java
@Test
void test() {
    Allure.suite("API тесты");
}
```

### Package-based (автоматическая)

```java
// Пакет: vkusvill.allure.api.users
// Автоматически: vkusvill > allure > api > users
```

### Behavior-based (НЕ используется)

```java
@Epic("Users")
@Feature("Authentication")
@Story("Login")
// Эти аннотации мы НЕ используем
```

**Рекомендация:**
- ✅ **@DisplayName** + **@Nested** для suite-based иерархии
- ✅ **Package-based** работает автоматически
- ⚠️ **Allure.suite()** только для динамических случаев
- ❌ **Epic/Feature/Story** не используем