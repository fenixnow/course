package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Link;
import io.qameta.allure.Links;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 6: @Link - Произвольные ссылки
 *
 * @Link позволяет добавлять любые ссылки к тесту в отчёте Allure.
 *
 * Использование:
 * - Ссылки на документацию
 * - Ссылки на спецификации API
 * - Ссылки на wiki/confluence
 * - Ссылки на design docs
 *
 * Настройка patterns в allure.properties:
 * # Для кастомных типов ссылок
 * allure.link.myapi.pattern=https://api.example.com/{}
 * allure.link.wiki.pattern=https://wiki.example.com/{}
 * allure.link.design.pattern=https://design.example.com/docs/{}
 *
 * Тогда можно использовать:
 * @Link(type = "myapi", value = "endpoint/123")
 * @Link(type = "wiki", value = "TestCases")
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#link">Allure JUnit 5 - Link</a>
 */
@DisplayName("Урок 6: Аннотация @Link")
public class LinkAnnotationTest {

    @Test
    @DisplayName("Базовая ссылка с URL")
    @Link(url = "https://example.com/docs")
    void basicLink() {
        // Простая ссылка с указанием URL
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка с именем")
    @Link(name = "API Documentation", url = "https://api.example.com/docs")
    void linkWithName() {
        // Ссылка с пользовательским именем
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка с типом")
    @Link(name = "API Spec", url = "https://api.example.com/users", type = "api")
    void linkWithType() {
        // Ссылка с указанием типа
        // type можно использовать для группировки ссылок
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько ссылок через @Links")
    @Links({
        @Link(name = "Documentation", url = "https://docs.example.com"),
        @Link(name = "API", url = "https://api.example.com"),
        @Link(name = "Wiki", url = "https://wiki.example.com")
    })
    void multipleLinks() {
        // Несколько ссылок через аннотацию @Links
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько ссылок - альтернативный способ")
    @Link(name = "Docs", url = "https://docs.example.com")
    @Link(name = "API", url = "https://api.example.com")
    @Link(name = "Wiki", url = "https://wiki.example.com")
    void multipleLinksAlternative() {
        // Можно просто указать несколько @Link над методом
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на спецификацию API")
    @Link(name = "OpenAPI Spec", url = "https://api.example.com/swagger.json", type = "spec")
    void apiSpecLink() {
        // Ссылка на OpenAPI/Swagger спецификацию
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на Confluence")
    @Link(name = "Test Case", url = "https://confluence.example.com/pages/12345", type = "confluence")
    void confluenceLink() {
        // Ссылка на страницу Confluence
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на GitHub")
    @Link(name = "Source Code", url = "https://github.com/org/repo/blob/main/test.java", type = "repo")
    void githubLink() {
        // Ссылка на исходный код в GitHub
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на Jira (без @Issue)")
    @Link(name = "Ticket", url = "https://jira.example.com/browse/PROJ-123", type = "jira")
    void jiraLink() {
        // Ссылка на задачу в Jira
        // Для багов лучше использовать @Issue
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическая ссылка")
    void dynamicLink() {
        // Ссылку можно добавить динамически
        String testCaseId = "TC-1234";
        Allure.link("Test Case", "https://tms.example.com/" + testCaseId);
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическая ссылка с типом")
    void dynamicLinkWithType() {
        // Динамическая ссылка с указанием типа
        Allure.link("API Endpoint", "custom", "https://api.example.com/users");
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на дизайн документ")
    @Link(name = "Design Doc", url = "https://docs.google.com/document/d/12345", type = "design")
    void designDocLink() {
        // Ссылка на дизайн-документацию
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на RFC")
    @Link(name = "RFC", url = "https://rfc.example.com/rfc1234", type = "rfc")
    void rfcLink() {
        // Ссылка на RFC (Request for Comments)
        assertTrue(true);
    }

    @Test
    @DisplayName("Ссылка на wiki")
    @Link(name = "Wiki", url = "https://wiki.example.com/TestCases", type = "wiki")
    void wikiLink() {
        // Ссылка на внутреннюю wiki
        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Ссылки на API документацию для REST тестов")
    @Links({
        @Link(name = "GET /users", url = "https://api.example.com/docs#get-users", type = "api"),
        @Link(name = "POST /users", url = "https://api.example.com/docs#post-users", type = "api"),
        @Link(name = "Swagger", url = "https://api.example.com/swagger", type = "spec")
    })
    void restApiLinks() {
        // Реальный пример: ссылки на API документацию для REST тестов
        assertTrue(true);
    }
}
