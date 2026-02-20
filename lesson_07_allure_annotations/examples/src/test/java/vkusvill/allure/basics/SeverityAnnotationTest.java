package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static io.qameta.allure.SeverityLevel.*;

/**
 * Урок 3: @Severity - Уровень критичности теста
 *
 * @Severity указывает на важность теста и влияет на его отображение в отчёте.
 *
 * Уровни критичности (по убыванию важности):
 * - BLOCKER  - Критическая ошибка, блокирующая整个 систему
 * - CRITICAL - Критическая ошибка, но система частично работоспособна
 * - NORMAL   - Обычная функциональность (по умолчанию)
 * - MINOR    - Незначительная проблема
 * - TRIVIAL  - Тривиальная проблема, косметический дефект
 *
 * Использование:
 * - Фильтрация тестов в отчёте по уровню критичности
 * - Сортировка тестов (более критичные отображаются первыми)
 * - Приоритизация при исправлении багов
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#severity">Allure JUnit 5 - Severity</a>
 */
@DisplayName("Урок 3: Аннотация @Severity")
public class SeverityAnnotationTest {

    @Test
    @DisplayName("BLOCKER - Критическая ошибка")
    @Severity(SeverityLevel.BLOCKER)
    void blockerSeverity() {
        // Примеры BLOCKER:
        // - Потеря данных
        // - Невозможность входа в систему
        // - Полный отказ сервиса
        // - Уязвимость безопасности
        assertTrue(true);
    }

    @Test
    @DisplayName("CRITICAL - Критическая функциональность")
    @Severity(CRITICAL)
    void criticalSeverity() {
        // Примеры CRITICAL:
        // - Основной функционал не работает
        // - Важный пользовательский сценарий невозможен
        // - Значительное ухудшение производительности
        assertTrue(true);
    }

    @Test
    @DisplayName("NORMAL - Обычная функциональность")
    @Severity(NORMAL)
    void normalSeverity() {
        // Примеры NORMAL:
        // - Стандартная функциональность
        // - Регрессионные тесты
        // - Основные пользовательские сценарии
        assertTrue(true);
    }

    @Test
    @DisplayName("MINOR - Незначительная проблема")
    @Severity(MINOR)
    void minorSeverity() {
        // Примеры MINOR:
        // - Некритичный UI дефект
        // - Несущественная потеря функциональности
        // - Работа вокруг возможна
        assertTrue(true);
    }

    @Test
    @DisplayName("TRIVIAL - Тривиальная проблема")
    @Severity(TRIVIAL)
    void trivialSeverity() {
        // Примеры TRIVIAL:
        // - Опечатки в тексте
        // - Косметические дефекты
        // - Не влияет на функциональность
        assertTrue(true);
    }

    @Test
    @DisplayName("Тест без @Severity (по умолчанию NORMAL)")
    void defaultSeverity() {
        // Если @Severity не указан, тест считается NORMAL
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическое назначение критичности")
    void dynamicSeverity() {
        // Критичность можно назначить динамически через Runtime API
        boolean isProduction = true;

        if (isProduction) {
            Allure.label("severity", "critical");
        } else {
            Allure.label("severity", "normal");
        }

        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическая критичность на основе условий")
    void dynamicSeverityWithLogic() {
        // Можно назначить критичность на основе условий теста
        Allure.label("severity", "blocker");

        // Или использовать enum
        // Allure.label("severity", SeverityLevel.CRITICAL.value());

        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Проверка критической функции оплаты")
    @Severity(BLOCKER)
    void paymentSystemCheck() {
        // Реальный пример: проверка системы оплаты
        // Если платежи не работают, бизнес теряет деньги → BLOCKER
        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Проверка вспомогательной функции")
    @Severity(MINOR)
    void auxiliaryFeatureCheck() {
        // Реальный пример: проверка вспомогательной функции
        // Если не работает, пользователи могут использовать обходной путь → MINOR
        assertTrue(true);
    }
}
