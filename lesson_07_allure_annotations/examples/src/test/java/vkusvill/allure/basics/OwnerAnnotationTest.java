package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Owner;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 4: @Owner - Владелец теста
 *
 * @Owner указывает на ответственного лица за тест или группу тестов.
 *
 * Использование:
 * - Определение ответственности за поддержку тестов
 * - Фильтрация тестов по владельцу в отчёте
 * - Контактное лицо при возникновении проблем
 * - Распределение ответственности в команде
 *
 * Рекомендации:
 * - Используйте реальные имена или nicknames
 * - Можно указывать email или ID в системе
 * - Для автоматических тестов можно указать "auto"
 * - Для smoke-тестов можно указать ответственного за качество
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#owner">Allure JUnit 5 - Owner</a>
 */
@DisplayName("Урок 4: Аннотация @Owner")
public class OwnerAnnotationTest {

    @Test
    @DisplayName("Базовое использование @Owner")
    @Owner("Иван Иванов")
    void basicOwner() {
        // Простое указание владельца теста
        assertTrue(true);
    }

    @Test
    @DisplayName("Владелец с email")
    @Owner("john.doe@example.com")
    void ownerWithEmail() {
        // Можно указывать email как идентификатор
        assertTrue(true);
    }

    @Test
    @DisplayName("Владелец с Jira ID")
    @Owner("iivanov")
    void ownerWithJiraId() {
        // Использование corporate ID или nickname
        assertTrue(true);
    }

    @Test
    @DisplayName("Автоматические тесты")
    @Owner("auto-tests")
    void automaticTests() {
        // Для автоматически сгенерированных тестов
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическое назначение владельца")
    void dynamicOwner() {
        // Владелец может быть назначен динамически
        String environment = System.getProperty("env", "dev");

        if ("production".equals(environment)) {
            Allure.label("owner", "senior.qa");
        } else {
            Allure.label("owner", "junior.qa");
        }

        assertTrue(true);
    }

    @DisplayName("Пример: Определение владельца через @Owner на классе")
    @Owner("alex.smith")
    @Nested
    class OwnerOnClassLevel {
        // @Owner можно указать на уровне класса
        // Тогда все тесты в классе будут иметь одного владельца

        @Test
        @DisplayName("Тест 1 наследует владельца класса")
        void test1() {
            assertTrue(true);
        }

        @Test
        @DisplayName("Тест 2 наследует владельца класса")
        void test2() {
            assertTrue(true);
        }
    }

    @Test
    @DisplayName("Динамический владелец на основе окружения")
    void environmentBasedOwner() {
        // Пример: разные владельцы для разных окружений
        String env = System.getProperty("test.environment", "dev");
        String owner = switch (env) {
            case "prod" -> "senior.qa";
            case "staging" -> "middle.qa";
            default -> "junior.qa";
        };

        Allure.label("owner", owner);

        assertTrue(true);
    }

    @Test
    @DisplayName("Множественные владельцы через custom label")
    void multipleOwners() {
        // Allure не поддерживает множественных владельцев напрямую,
        // но можно использовать кастомные метки
        Allure.label("owner", "john.doe");
        Allure.label("reviewer", "jane.smith");

        assertTrue(true);
    }
}
