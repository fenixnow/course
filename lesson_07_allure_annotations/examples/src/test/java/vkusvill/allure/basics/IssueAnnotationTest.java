package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Issue;
import io.qameta.allure.Issues;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 7: @Issue - Ссылки на баг-трекер
 *
 * @Issue — это специальная форма @Link для интеграции с баг-трекерами.
 *
 * Использование:
 * - Связывание тестов с дефектами
 * - Отображение связанных багов в отчёте
 * - Фильтрация тестов по статусу issue
 * - Трассируемость дефектов
 *
 * Настройка patterns в allure.properties:
 * # Для Jira
 * allure.issue.pattern=https://jira.example.com/browse/{}
 * # Для YouTrack
 * allure.issue.pattern=https://youtrack.example.com/issue/{}
 * Для GitHub Issues
 * allure.issue.pattern=https://github.com/org/repo/issues/{}
 *
 * После настройки можно использовать:
 * @Issue("PROJ-123")
 * @Issue("PROJ-456")
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#issue">Allure JUnit 5 - Issue</a>
 */
@DisplayName("Урок 7: Аннотация @Issue")
public class IssueAnnotationTest {

    @Test
    @DisplayName("Базовое использование @Issue")
    @Issue("BUG-123")
    void basicIssue() {
        // Связывает тест с дефектом BUG-123
        // URL будет сформирован на основе pattern в allure.properties
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько issue через @Issues")
    @Issues({
        @Issue("BUG-123"),
        @Issue("BUG-456"),
        @Issue("BUG-789")
    })
    void multipleIssues() {
        // Связывает тест с несколькими дефектами
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько issue - альтернативный способ")
    @Issue("PROJ-100")
    @Issue("PROJ-200")
    @Issue("PROJ-300")
    void multipleIssuesAlternative() {
        // Можно просто указать несколько @Issue над методом
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue для Jira")
    @Issue("JIRA-1234")
    void jiraIssue() {
        // Пример для Jira
        // В allure.properties: allure.issue.pattern=https://jira.example.com/browse/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue для YouTrack")
    @Issue("PROJ-123")
    void youtrackIssue() {
        // Пример для YouTrack
        // В allure.properties: allure.issue.pattern=https://youtrack.example.com/issue/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue для GitHub")
    @Issue("42")
    void githubIssue() {
        // Пример для GitHub Issues
        // В allure.properties: allure.issue.pattern=https://github.com/org/repo/issues/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue с полным URL (через @Link)")
    // Для полного URL используйте @Link с type="issue"
    // @Link(name = "BUG-123", url = "https://custom-bugtracker.com/bugs/123", type = "issue")
    void issueWithFullUrl() {
        // Примечание: @Issue использует patterns из allure.properties
        // Для кастомных URL лучше использовать @Link(type = "issue", ...)
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамический issue")
    void dynamicIssue() {
        // Issue можно добавить динамически
        String bugId = "BUG-" + System.currentTimeMillis();
        Allure.issue(bugId, "https://jira.example.com/browse/" + bugId);
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue на основе условия")
    void conditionalIssue() {
        // Можно добавить issue на основе условий в тесте
        boolean isBugFound = false; // Например, проверяем known issue

        if (isBugFound) {
            Allure.issue("KNOWN-BUG-123", "https://jira.example.com/browse/KNOWN-BUG-123");
        }

        assertTrue(true);
    }

    @Test
    @DisplayName("Тест помечает известную проблему")
    @Issue("KNOWN-ISSUE-1")
    void knownIssue() {
        // Пометка теста как связанного с известной проблемой
        // Такие тесты могут быть помечены как @Flaky
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue для regression теста")
    @Issue("REGRESSION-123")
    void regressionIssue() {
        // Пример: regression тест для проверенного бага
        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Проверка исправления бага")
    @Issue("PROJ-1234")
    void bugFixVerification() {
        // Реальный пример: тест проверяет исправление конкретного бага
        // Номер бага указан в @Issue для трассируемости
        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Несколько багов влияющих на тест")
    @Issues({
        @Issue("PROJ-100"),
        @Issue("PROJ-200")
    })
    void multipleBugsAffectingTest() {
        // Тест может быть связан с несколькими багами
        // Например, если тест проверяет сложный сценарий,
        // который затрагивает несколько известных проблем
        assertTrue(true);
    }

    @Test
    @DisplayName("Issue без pattern (для custom систем)")
    // Для custom систем используйте @Link с type="issue"
    // @Link(name = "Custom Bug #123", url = "https://custom-tracker.com/bugs/123", type = "issue")
    void customBugTracker() {
        // Примечание: @Issue использует patterns из allure.properties
        // Для кастомных URL лучше использовать @Link(type = "issue", ...)
        assertTrue(true);
    }

    @Test
    @DisplayName("Интеграция с разными системами")
    @Issues({
        @Issue("JIRA-100"),
        @Issue("YT-200")
    })
    void mixedBugTrackers() {
        // Примечание: URL формируется на основе patterns в allure.properties
        // Для разных систем настройте соответствующие patterns
        assertTrue(true);
    }
}
