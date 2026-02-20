package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Tags;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 5: @Tag - Теги для группировки тестов
 *
 * @Tag — это стандартная аннотация JUnit 5 для группировки тестов.
 * Теги интегрируются с Allure и отображаются в отчёте.
 *
 * Использование:
 * - Группировка тестов по функциональности
 * - Запуск подмножества тестов по тегам
 * - Фильтрация в отчёте Allure
 * - Пометка типов тестов: smoke, regression, api, ui
 *
 * Запуск тестов по тегам в Gradle:
 * ./gradlew test --tests "*SmokeTest"
 * ./gradlew test --tests "*ApiTest"
 * Или через JUnit Platform configuration:
 * test { useJUnitPlatform { includeTags "smoke", "api" } }
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#tag">Allure JUnit 5 - Tag</a>
 * @see <a href="https://junit.org/junit5/docs/current/user-guide/#running-tests-tag-expressions">JUnit 5 - Tag Expressions</a>
 */
@DisplayName("Урок 5: Аннотация @Tag")
// @Tag("lessons")  // Закомментировано, чтобы не попадал во все скриншоты
public class TagAnnotationTest {

    @Test
    @DisplayName("Одиночный тег")
    @Tag("smoke")
    void singleTag() {
        // Базовый пример с одним тегом
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько тегов через @Tags")
    @Tags({
        @Tag("api"),
        @Tag("regression"),
        @Tag("critical")
    })
    void multipleTags() {
        // Несколько тегов через аннотацию @Tags
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько тегов - альтернативный способ")
    @Tag("api")
    @Tag("rest")
    @Tag("posts")
    void multipleTagsAlternative() {
        // Можно просто указать несколько @Tag над методом
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег smoke")
    @Tag("smoke")
    void smokeTag() {
        // Smoke тесты - базовая проверка критической функциональности
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег regression")
    @Tag("regression")
    void regressionTag() {
        // Regression тесты - проверка исправлений багов
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег api")
    @Tag("api")
    void apiTag() {
        // Тесты API
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег ui")
    @Tag("ui")
    void uiTag() {
        // Тесты UI
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег integration")
    @Tag("integration")
    void integrationTag() {
        // Интеграционные тесты
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег по окружению")
    @Tag("production")
    void environmentTag() {
        // Теги для окружений: dev, staging, production
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег по фиче")
    @Tag("auth")
    void featureTag() {
        // Теги по функциональности: auth, users, payments, catalog
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег по приоритету")
    @Tag("high-priority")
    void priorityTag() {
        // Теги по приоритету: high-priority, low-priority
        assertTrue(true);
    }

    @Test
    @DisplayName("Комбинированные теги")
    @Tag("api")
    @Tag("smoke")
    @Tag("auth")
    void combinedTags() {
        // Тест может иметь несколько тегов одновременно
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамические теги")
    void dynamicTags() {
        // Теги можно добавлять динамически
        Allure.label("tag", "dynamic-tag");
        Allure.label("tag", "runtime-tag");
        assertTrue(true);
    }

    @Test
    @DisplayName("Теги для сортировки")
    @Tag("lesson-5")
    @Tag("annotations")
    @Tag("basic")
    void sortingTags() {
        // Теги помогают сортировать и фильтровать тесты в отчёте
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег по команде")
    @Tag("backend")
    void teamTag() {
        // Теги по командам: backend, frontend, mobile, qa
        assertTrue(true);
    }

    @Test
    @DisplayName("Тег по типу браузера")
    @Tag("chrome")
    void browserTag() {
        // Теги для browser testing: chrome, firefox, safari
        assertTrue(true);
    }

    @Test
    @DisplayName("Пользовательские теги")
    @Tag("custom-tag")
    void customTag() {
        // Можно создавать любые кастомные теги
        assertTrue(true);
    }
}
