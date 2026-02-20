package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 1: @DisplayName - Название теста в отчёте Allure
 *
 * @DisplayName — это стандартная аннотация JUnit 5 для задания названия теста.
 * Это название отображается в отчёте Allure как основное имя теста.
 *
 * Особенности:
 * - Поддержка Unicode (русский язык, эмодзи)
 * - Специальные плейсхолдеры для параметризованных тестов
 * - Можно изменить динамически через Runtime API
 *
 * Плейсхолдеры для @ParameterizedTest:
 * - {displayName} - значение из @DisplayName
 * - {index} - индекс текущей итерации
 * - {arguments} - все аргументы
 * - {0}, {1}, ... - конкретный аргумент по индексу
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#title">Allure JUnit 5 - Title</a>
 */
@DisplayName("Урок 1: Аннотация @DisplayName")
public class DisplayNameAnnotationTest {

    @Test
    @DisplayName("Базовое использование @DisplayName")
    void basicDisplayName() {
        // Это название будет отображаться в отчёте Allure
        assertTrue(true, "Простой тест с названием");
    }

    @Test
    @DisplayName("Тест с поддержкой русского языка 🇷🇺")
    void displayNameWithUnicode() {
        // @DisplayName поддерживает любые Unicode символы
        // включая эмодзи 🎉 🔥 ✅
        assertTrue(true);
    }

    @Test
    @DisplayName("Тест с использованием спецсимволов: !@#$%^&*()")
    void displayNameWithSpecialCharacters() {
        // Специальные символы также поддерживаются
        assertTrue(true);
    }

    @Test
    void dynamicDisplayName() {
        // Динамическое изменение названия через Runtime API
        Allure.getLifecycle().updateTestCase(result -> {
            result.setName("Динамическое название, заданное во время выполнения");
        });

        assertTrue(true);
    }

    @ParameterizedTest(name = "Проверка пользователя: {0}")
    @DisplayName("Параметризованный тест с плейсхолдерами")
    @ValueSource(strings = {"user1", "user2", "user3"})
    void displayNameWithPlaceholders(String username) {
        // В параметризованных тестах плейсхолдеры заменяются на значения:
        // - {0} заменяется на первый параметр (username)
        // - {displayName} - значение из @DisplayName
        // - {index} - номер итерации
        // - {arguments} - все аргументы через запятую

        // В отчёте будет отображаться:
        // "Параметризованный тест с плейсхолдерами - Проверка пользователя: user1"
        // "Параметризованный тест с плейсхолдерами - Проверка пользователя: user2"
        // "Параметризованный тест с плейсхолдерами - Проверка пользователя: user3"
        assertTrue(true);
    }
}
