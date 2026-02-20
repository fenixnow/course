package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Description;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 2: @Description - Подробное описание теста
 *
 * @Description позволяет добавить подробное описание к тесту,
 * которое будет отображаться в отчёте Allure.
 *
 * Особенности:
 * - Поддержка Markdown-форматирования
 * - Многострочные описания
 * - Использование JavaDoc (requires annotation processor)
 * - Динамическое описание через Runtime API
 *
 * Для использования JavaDoc необходимо добавить в build.gradle.kts:
 * testAnnotationProcessor("io.qameta.allure:allure-descriptions-javadoc:$allureVersion")
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#description">Allure JUnit 5 - Description</a>
 */
@DisplayName("Урок 2: Аннотация @Description")
public class DescriptionAnnotationTest {

    @Test
    @DisplayName("Статическое описание")
    @Description("Это простое однострочное описание теста.")
    void staticDescriptionSimple() {
        assertTrue(true);
    }

    @Test
    @DisplayName("Многострочное описание с Markdown")
    @Description("""
            ## Цель теста

            Проверить базовую функциональность системы.

            **Шаги:**
            1. Открыть главную страницу
            2. Проверить заголовок
            3. Убедиться, что страница загрузилась

            *Ожидаемый результат:* Все элементы отображаются корректно.
            """)
    void staticDescriptionWithMarkdown() {
        // Поддерживается Markdown форматирование:
        // - Заголовки ##
        // - Жирный **текст**
        // - Курсив *текст*
        // - Списки с цифрами или точками
        assertTrue(true);
    }

    @Test
    @DisplayName("Описание с деталями теста")
    @Description("""
            Проверка авторизации пользователя в системе.

            **Предусловия:**
            - Пользователь зарегистрирован в системе
            - Учётные данные валидны

            **Тестовые данные:**
            - Логин: test@example.com
            - Пароль: ******** (скрыт)

            **Ожидаемый результат:**
            Успешный вход в систему, редирект на dashboard.

            **Примечания:**
            - Тест не проверяет 2FA
            - Тест не проверяет OAuth
            """)
    void detailedTestDescription() {
        // Хороший пример структурированного описания теста
        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическое описание")
    void dynamicDescription() {
        // Описание можно задать динамически во время выполнения теста
        String username = "testUser";
        String environment = "production";

        Allure.description(String.format(
            "Тест проверяет авторизацию пользователя '%s' в окружении '%s'.\\n\\n" +
            "Описание сформировано динамически во время выполнения теста.",
            username, environment
        ));

        assertTrue(true);
    }

    @Test
    @DisplayName("Динамическое обновление описания")
    @Description("Это начальное описание, которое будет обновлено.")
    void updateDescriptionDynamically() {
        // Можно обновить описание, даже если оно было задано через аннотацию
        assertTrue(true);

        // Обновляем описание после выполнения каких-то действий
        Allure.description("Описание обновлено в конце теста с учётом результатов выполнения.");
    }

    /**
     * Пример использования JavaDoc как описания.
     * Для этого нужно:
     * 1. Добавить annotation processor в build.gradle.kts
     * 2. Использовать useJavaDoc = true в @Description
     *
     * Этот JavaDoc-комментарий станет описанием теста в отчёте.
     *
     * @see #testWithJavaDoc()
     */
    @Test
    @DisplayName("Описание из JavaDoc")
    // @Description(useJavaDoc = true) // Раскомментировать после добавления annotation processor
    void testWithJavaDoc() {
        // ВНИМАНИЕ: Для работы этой функции необходимо добавить в build.gradle.kts:
        // testAnnotationProcessor("io.qameta.allure:allure-descriptions-javadoc:$allureVersion")
        assertTrue(true);
    }
}
