package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 12: Организация тестов (Suite-based hierarchy)
 *
 * Suite-based иерархия в Allure позволяет группировать тесты по наборам (suites).
 *
 * Использование:
 * - Группировка тестов по функциональным модулям
 * - Организация тестов по слоям (API, Service, UI)
 * - Разделение по типам тестов (smoke, regression, e2e)
 *
 * Наиболее предпочтительный подход: @DisplayName с вложенными классами (@Nested)
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#suite-based-hierarchy">Allure JUnit 5 - Suite-based hierarchy</a>
 */
@DisplayName("Урок 12: Suite-based иерархия")
public class SuiteHierarchyTest {

    // ========== Базовое использование ==========

    @Test
    @DisplayName("Базовый suite")
    void basicSuite() {
        // Указание названия набора тестов
        Allure.suite("Авторизация");

        assertTrue(true);
    }

    // ========== Наиболее предпочтительный подход: @DisplayName с @Nested ==========

    @Nested
    @DisplayName("Пользовательский модуль")
    class UserModuleTests {

        @Test
        @DisplayName("Авторизация")
        void authTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Пользовательский модуль -> Авторизация
            assertTrue(true);
        }

        @Test
        @DisplayName("Профиль пользователя")
        void profileTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Пользовательский модуль -> Профиль пользователя
            assertTrue(true);
        }

        @Test
        @DisplayName("Настройки")
        void settingsTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Пользовательский модуль -> Настройки
            assertTrue(true);
        }
    }

    @Nested
    @DisplayName("Smoke")
    class SmokeTests {

        @Test
        @DisplayName("Критическая функциональность")
        void criticalFunctionalityTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Smoke -> Критическая функциональность
            assertTrue(true);
        }
    }

    @Nested
    @DisplayName("Исправленные баги")
    class BugFixTests {

        @Test
        @DisplayName("Покупка товара")
        void purchaseFlowTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Исправленные баги -> Покупка товара
            assertTrue(true);
        }
    }

    @Nested
    @DisplayName("Full Regression")
    class RegressionTests {

        @Test
        @DisplayName("Регистрация нового пользователя")
        void userRegistrationTest() {
            // Иерархия: Урок 12: Suite-based иерархия -> Full Regression -> Регистрация нового пользователя
            assertTrue(true);
        }
    }
}
