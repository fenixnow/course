package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Attachment;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 10: @Attachment - Вложения в отчёт
 *
 * @Attachment позволяет прикреплять файлы к тесту в отчёте Allure.
 *
 * Типы вложений:
 * - Текстовые файлы (.txt, .json, .xml, .csv)
 * - Изображения (.png, .jpg, .gif)
 * - HTML (.html)
 * - Логи (.log)
 * - Любые другие бинарные данные
 *
 * Два способа создания вложений:
 * 1. **Annotated attachment** — метод с @Attachment, возвращающий данные
 * 2. **Runtime attachment** — вызов Allure.attachment() или addAttachment()
 *
 * Важные параметры:
 * - value — имя вложения
 * - type — MIME тип (application/json, text/plain, image/png и т.д.)
 * - fileExtension — расширение файла (.json, .png, .txt)
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#attachments">Allure JUnit 5 - Attachments</a>
 */
@DisplayName("Урок 10: Аннотация @Attachment")
public class AttachmentAnnotationTest {

    @Test
    @DisplayName("Простое текстовое вложение")
    void simpleTextAttachment() {
        // Метод с @Attachment автоматически прикрепит возвращаемое значение
        attachTextLog();
        assertTrue(true);
    }

    @Attachment(value = "Лог выполнения", type = "text/plain", fileExtension = ".txt")
    private String attachTextLog() {
        return "Это содержимое лога\nВторая строка";
    }

    @Test
    @DisplayName("JSON вложение")
    void jsonAttachment() {
        attachJsonResponse();
        assertTrue(true);
    }

    @Attachment(value = "API Response", type = "application/json", fileExtension = ".json")
    private String attachJsonResponse() {
        return """
            {
                "status": "success",
                "code": 200,
                "data": { "id": 1 }
            }
            """;
    }

    @Test
    @DisplayName("HTML вложение")
    void htmlAttachment() {
        attachHtmlReport();
        assertTrue(true);
    }

    @Attachment(value = "HTML Report", type = "text/html", fileExtension = ".html")
    private String attachHtmlReport() {
        return """
            <!DOCTYPE html>
            <html>
            <head><title>Report</title></head>
            <body>
                <h1>Test Report</h1>
                <p>Status: <strong>PASSED</strong></p>
            </body>
            </html>
            """;
    }

    @Test
    @DisplayName("CSV вложение")
    void csvAttachment() {
        attachCsvData();
        assertTrue(true);
    }

    @Attachment(value = "Test Data", type = "text/csv", fileExtension = ".csv")
    private String attachCsvData() {
        return """
            Name,Email,Age
            John Doe,[email protected],30
            Jane Smith,[email protected],25
            Bob Johnson,[email protected],35
            """;
    }

    @Test
    @DisplayName("Вложение через Runtime API (текст)")
    void runtimeTextAttachment() {
        Allure.addAttachment("log.txt", "text/plain", "Содержимое лога");
        assertTrue(true);
    }

    @Test
    @DisplayName("Вложение через Runtime API (JSON)")
    void runtimeJsonAttachment() {
        String jsonData = "{\"status\": \"success\", \"code\": 200}";
        Allure.addAttachment("response.json", "application/json", jsonData);
        assertTrue(true);
    }

    @Test
    @DisplayName("Вложение через Runtime API (InputStream)")
    void runtimeStreamAttachment() {
        String content = "Данные из InputStream";
        InputStream stream = new ByteArrayInputStream(content.getBytes(StandardCharsets.UTF_8));

        try (stream) {
            Allure.addAttachment("data.txt", "text/plain", stream, ".txt");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        assertTrue(true);
    }

    @Test
    @DisplayName("Множественные вложения")
    void multipleAttachments() {
        attachJsonResponse();
        attachTextLog();
        attachCsvData();
        assertTrue(true);
    }

    @Test
    @DisplayName("Вложение с изображением (имитация)")
    void imageAttachment() {
        // В реальном тесте здесь был бы скриншот
        attachScreenshot("screenshot.png");
        assertTrue(true);
    }

    @Attachment(value = "Screenshot", type = "image/png", fileExtension = ".png")
    private byte[] attachScreenshot(String filename) {
        // В реальном проекте здесь был бы скриншот
        // Для примера возвращаем пустой массив
        return new byte[]{};
    }

    @Test
    @DisplayName("Вложение с бинарными данными")
    void binaryAttachment() {
        attachBinaryData();
        assertTrue(true);
    }

    @Attachment(value = "Binary Data", type = "application/octet-stream", fileExtension = ".bin")
    private byte[] attachBinaryData() {
        return new byte[]{0x01, 0x02, 0x03, 0x04, 0x05};
    }

    @Test
    @DisplayName("Динамическое содержимое вложения")
    void dynamicAttachment() {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String content = "Время создания вложения: " + timestamp;
        Allure.attachment("dynamic-log.txt", content);
        assertTrue(true);
    }

    @Test
    @DisplayName("Практический пример: API тест с вложениями")
    void practicalApiTest() {
        // Шаг 1: Запрос
        String requestJson = """
            {
                "username": "testuser",
                "password": "testpass"
            }
            """;
        Allure.addAttachment("request.json", "application/json", requestJson);

        // Шаг 2: Ответ
        String responseJson = """
            {
                "status": "success",
                "code": 200,
                "data": { "id": 1 }
            }
            """;
        Allure.addAttachment("response.json", "application/json", responseJson);

        assertTrue(true);
    }

    @Test
    @DisplayName("Практический пример: Логирование")
    void practicalLoggingTest() {
        // Логирование шагов теста
        Allure.attachment("test-log.txt", """
            [INFO] Тест начат
            [INFO] Подключение к базе данных
            [INFO] Выполнение запроса
            [INFO] Проверка результатов
            [INFO] Тест завершён успешно
            """);
        assertTrue(true);
    }

    @Test
    @DisplayName("Вложение с ошибкой (пример)")
    void attachmentWithError() {
        Allure.attachment("error-details.txt", """
            ОШИБКА: Элемент не найден
            Локатор: #submit-button
            Timeout: 10000ms
            Страница: https://example.com/form
            """);

        // В реальном тесте здесь было бы исключение
        assertTrue(true);
    }

    @Test
    @DisplayName("XML вложение")
    void xmlAttachment() {
        attachXmlData();
        assertTrue(true);
    }

    @Attachment(value = "XML Data", type = "application/xml", fileExtension = ".xml")
    private String attachXmlData() {
        return """
            <?xml version="1.0" encoding="UTF-8"?>
            <user>
                <id>1</id>
                <name>Test User</name>
                <email>[email protected]</email>
            </user>
            """;
    }

    @Test
    @DisplayName("Markdown вложение")
    void markdownAttachment() {
        Allure.addAttachment("README.md", "text/markdown", """
            # Тестовый отчёт

            ## Результаты
            - Тестов пройдено: **10**
            - Тестов упало: **0**
            - Процент успеха: **100%**

            ## Детали
            Все тесты выполнены успешно!
            """);
        assertTrue(true);
    }
}
