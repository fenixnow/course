package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.TmsLink;
import io.qameta.allure.TmsLinks;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 8: @TmsLink - Ссылки на Test Management System
 *
 * @TmsLink — это специальная форма @Link для интеграции с TMS.
 *
 * Использование:
 * - Связывание тестов с тест-кейсами в TMS
 * - Трассируемость требований
 * - Покрытие тест-кейсов автоматизацией
 * - Отчётность о статусе тест-кейсов
 *
 * Поддерживаемые TMS:
 * - TestRail
 * - qTest
 * - Allure TestOps
 * - Zephyr
 * - Xray
 * - Custom TMS
 *
 * Настройка patterns в allure.properties:
 * # Для TestRail
 * allure.testManagement.pattern=https://testrail.example.com/index.php?/cases/view/{}
 * # Для qTest
 * allure.testManagement.pattern=https://qtest.example.com/testcase/{}
 * # Для Allure TestOps
 * allure.testManagement.pattern=https://testops.example.com/project/1/test/{}
 *
 * После настройки можно использовать:
 * @TmsLink("TC-1234")
 * @TmsLink("C456")
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#tmslink">Allure JUnit 5 - TmsLink</a>
 */
@DisplayName("Урок 8: Аннотация @TmsLink")
public class TmsLinkAnnotationTest {

    @Test
    @DisplayName("Базовое использование @TmsLink")
    @TmsLink("TC-1234")
    void basicTmsLink() {
        // Связывает тест с тест-кейсом TC-1234 в TMS
        // URL будет сформирован на основе pattern в allure.properties
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько TMS ссылок через @TmsLinks")
    @TmsLinks({
        @TmsLink("TC-100"),
        @TmsLink("TC-200"),
        @TmsLink("TC-300")
    })
    void multipleTmsLinks() {
        // Связывает тест с несколькими тест-кейсами
        assertTrue(true);
    }

    @Test
    @DisplayName("Несколько TMS ссылок - альтернативный способ")
    @TmsLink("TC-50")
    @TmsLink("TC-60")
    @TmsLink("TC-70")
    void multipleTmsLinksAlternative() {
        // Можно просто указать несколько @TmsLink над методом
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для TestRail")
    @TmsLink("C12345")
    void testRailLink() {
        // Пример для TestRail
        // В allure.properties: allure.testManagement.pattern=https://testrail.example.com/index.php?/cases/view/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для qTest")
    @TmsLink("TC-12345")
    void qTestLink() {
        // Пример для qTest
        // В allure.properties: allure.testManagement.pattern=https://qtest.example.com/testcase/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для Allure TestOps")
    @TmsLink("1234")
    void allureTestOpsLink() {
        // Пример для Allure TestOps
        // В allure.properties: allure.testManagement.pattern=https://testops.example.com/project/1/test/{}
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для Zephyr")
    @TmsLink("PROJ-123")
    void zephyrLink() {
        // Пример для Zephyr for Jira
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для Xray")
    @TmsLink("PROJ-456")
    void xrayLink() {
        // Пример для Xray for Jira
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink с полным URL (через @Link)")
    // Для полного URL используйте @Link с type="tms"
    // @Link(name = "TC-12345", url = "https://custom-tms.com/testcases/12345", type = "tms")
    void tmsLinkWithFullUrl() {
        // Примечание: @TmsLink использует patterns из allure.properties
        // Для кастомных URL лучше использовать @Link(type = "tms", ...)
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамический TmsLink")
    void dynamicTmsLink() {
        // TmsLink можно добавить динамически
        String testCaseId = "TC-" + System.currentTimeMillis();
        Allure.tms(testCaseId, "https://testrail.example.com/index.php?/cases/view/" + testCaseId);
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамический TmsLink на основе данных")
    void dynamicTmsLinkWithData() {
        // Можно формировать TmsLink на основе тестовых данных
        String testCasePrefix = "API-USERS";
        int testCaseNumber = 100;

        Allure.tms(
            testCasePrefix + "-" + testCaseNumber,
            "https://tms.example.com/testcases/" + testCasePrefix + "-" + testCaseNumber
        );

        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: API тест с ссылкой на тест-кейс")
    @TmsLink("API-USERS-001")
    void apiTestWithTmsLink() {
        // Реальный пример: API тест связан с тест-кейсом в TMS
        assertTrue(true);
    }

    @Test
    @DisplayName("Пример: Покрытие множества тест-кейсов")
    @TmsLinks({
        @TmsLink("UI-AUTH-001"),
        @TmsLink("UI-AUTH-002"),
        @TmsLink("UI-AUTH-003")
    })
    void coveringMultipleTestCases() {
        // Один автоматический тест может покрывать несколько тест-кейсов
        // Например, комплексная проверка авторизации
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для smoke тестов")
    @TmsLink("SMOKE-001")
    void smokeTestWithTmsLink() {
        // Smoke тесты часто связаны с критичными тест-кейсами
        assertTrue(true);
    }

    @Test
    @DisplayName("TmsLink для regression тестов")
    @TmsLink("REG-1234")
    void regressionTestWithTmsLink() {
        // Regression тесты для проверки исправлений
        assertTrue(true);
    }

    @Test
    @DisplayName("Интеграция с несколькими TMS")
    @TmsLinks({
        @TmsLink("C123"),
        @TmsLink("TC-456")
    })
    void mixedTmsSystems() {
        // Примечание: URL формируется на основе patterns в allure.properties
        // Для разных систем настройте соответствующие patterns
        assertTrue(true);
    }

    @Test
    @DisplayName("Трассируемость от требований к тестам")
    @TmsLink("TC-REQ-001")
    void requirementsTraceability() {
        // TmsLink обеспечивает трассируемость от требований к автоматизации
        // REQ-001 -> TC-REQ-001 -> @TmsLink("TC-REQ-001")
        assertTrue(true);
    }
}
