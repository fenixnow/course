# @Attachment — Вложения в отчёт

## 📋 Описание

`@Attachment` позволяет прикреплять файлы к тесту в отчёте Allure. Это полезно для сохранения скриншотов, логов, JSON-ответов и других артефактов тестирования.

## 🎯 Зачем нужен @Attachment

- **Скриншоты**: Автоматическое сохранение при падении UI тестов
- **Логи**: Прикрепление логов приложения
- **API ответы**: Сохранение JSON/XML ответов
- **Документы**: Генерация HTML отчетов
- **Дебаггинг**: Сохранение промежуточных данных

## 💡 Два способа создания вложений

### 1. Аннотированные вложения (Annotated attachment)

Метод с аннотацией `@Attachment`, возвращающий данные:

```java
@Test
void testWithAttachment() {
    attachTextLog();
    attachJsonResponse();
}

@Attachment(value = "Лог выполнения", type = "text/plain", fileExtension = ".txt")
private String attachTextLog() {
    return "Это содержимое лога\nВторая строка";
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
```

### 2. Вложения через Runtime API

```java
@Test
void testWithRuntimeAttachment() {
    // Текстовое вложение с указанием типа
    Allure.addAttachment("log.txt", "text/plain", "Содержимое лога");

    // JSON с указанием типа
    String jsonData = "{\"status\": \"ok\"}";
    Allure.addAttachment("response.json", "application/json", jsonData);

    // Из InputStream
    byte[] imageBytes = getScreenshot();
    try (InputStream is = new ByteArrayInputStream(imageBytes)) {
        Allure.addAttachment("screenshot.png", "image/png", is, ".png");
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}
```

## 📝 Типы вложений

### Текстовые файлы

```java
// Простой текст
@Attachment(value = "log", type = "text/plain", fileExtension = ".txt")
String attachText() {
    return "Содержимое текстового файла";
}

// JSON
@Attachment(value = "data", type = "application/json", fileExtension = ".json")
String attachJson() {
    return "{\"key\": \"value\"}";
}

// XML
@Attachment(value = "xml", type = "application/xml", fileExtension = ".xml")
String attachXml() {
    return "<root><item>value</item></root>";
}

// HTML
@Attachment(value = "report", type = "text/html", fileExtension = ".html")
String attachHtml() {
    return "<html><body><h1>Report</h1></body></html>";
}

// CSV
@Attachment(value = "data", type = "text/csv", fileExtension = ".csv")
String attachCsv() {
    return "Name,Age\nJohn,30";
}
```

![Текстовое вложение в отчёте](screenshots/10_attachment/01-text-attachment.png)

![JSON вложение в отчёте](screenshots/10_attachment/02-json-attachment.png)

![HTML вложение в отчёте](screenshots/10_attachment/03-html-attachment.png)

### Изображения

```java
// PNG скриншот
@Attachment(value = "screenshot", type = "image/png", fileExtension = ".png")
byte[] attachPngScreenshot() throws IOException {
    return Files.readAllBytes(Paths.get("/path/to/screenshot.png"));
}

// JPEG изображение
@Attachment(value = "photo", type = "image/jpeg", fileExtension = ".jpg")
byte[] attachJpegImage() {
    return new byte[]{/* JPEG данные */};
}
```

### Бинарные данные

```java
// Произвольные бинарные данные
@Attachment(value = "binary", type = "application/octet-stream", fileExtension = ".bin")
byte[] attachBinaryData() {
    return new byte[]{0x01, 0x02, 0x03};
}
```

## 🔧 Методы Runtime API

### `Allure.addAttachment(String, String, String)`

```java
// С указанием типа контента
Allure.addAttachment("response.json", "application/json", jsonData);
```

### `Allure.addAttachment(String, String, InputStream, String)`

```java
// Из потока с указанием расширения
try (InputStream is = new ByteArrayInputStream(bytes)) {
    Allure.addAttachment("data.bin", "application/octet-stream", is, ".bin");
}
```

## 🎨 Практические примеры

### API тесты — сохранение запроса и ответа

```java
@Test
void apiTest() {
    // Сохранить запрос
    String requestJson = """
        {
            "username": "testuser",
            "password": "testpass"
        }
        """;
    Allure.addAttachment("request.json", "application/json", requestJson);

    // Выполнить запрос
    String responseJson = performRequest();

    // Сохранить ответ
    Allure.addAttachment("response.json", "application/json", responseJson);
}
```

![API тест с вложениями запроса и ответа](screenshots/10_attachment/05-api-test-attachments.png)

### UI тесты — скриншоты при падении

```java
@Test
void uiTest() {
    try {
        // Шаги теста
        login();
        verifyDashboard();
    } catch (Exception e) {
        // При ошибке сохранить скриншот
        attachScreenshot("error-screenshot.png");
        throw e;
    }
}

@Attachment(value = "Скриншот ошибки", type = "image/png", fileExtension = ".png")
private byte[] attachScreenshot(String filename) {
    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
}
```

### Логирование теста

```java
@Test
void testWithLogging() {
    StringBuilder log = new StringBuilder();

    log.append("[INFO] Тест начат\n");
    // ... действия ...
    log.append("[INFO] Выполнен шаг 1\n");
    // ... действия ...
    log.append("[INFO] Выполнен шаг 2\n");
    log.append("[SUCCESS] Тест завершён\n");

    Allure.addAttachment("test-log.txt", "text/plain", log.toString());
}
```

![Множественные вложения в одном тесте](screenshots/10_attachment/04-multiple-attachments.png)

### Генерация HTML отчёта

```java
@Attachment(value = "HTML Report", type = "text/html", fileExtension = ".html")
private String generateHtmlReport() {
    return """
        <!DOCTYPE html>
        <html>
        <head><title>Test Report</title></head>
        <body>
            <h1>Тестовый отчёт</h1>
            <p>Статус: <strong>PASSED</strong></p>
        </body>
        </html>
        """;
}
```

### Сохранение больших файлов

```java
@Test
void testWithLargeFile() {
    // Для больших файлов используйте InputStream
    Path largeFile = Paths.get("/path/to/large/file.log");

    try (InputStream is = Files.newInputStream(largeFile)) {
        Allure.addAttachment("large-file.log", "text/plain", is, ".log");
    } catch (IOException e) {
        throw new RuntimeException(e);
    }
}
```

## 📌 Рекомендации по использованию

### MIME типы

#### Общие типы

```java
"text/plain"              // Текст
"application/json"        // JSON
"application/xml"         // XML
"text/html"               // HTML
"text/csv"                // CSV
"image/png"               // PNG изображения
"image/jpeg"              // JPEG изображения
"application/pdf"         // PDF
```

#### Для API тестов

```java
"application/json"        // JSON запросы/ответы
"application/xml"         // XML запросы/ответы
"text/plain"              // Логи
"application/octet-stream" // Бинарные данные
```

#### Для UI тестов

```java
"image/png"               // Скриншоты (предпочтительно)
"image/jpeg"              // Скриншоты (меньший размер)
"text/html"               // HTML страницы
"text/plain"              // Логи браузера
```

### ✅ Хорошая практика

```java
// Понятные имена вложений
@Attachment(value = "API Response", type = "application/json", fileExtension = ".json")

// Указание типа контента
Allure.addAttachment("data.json", "application/json", jsonData);

// Скриншоты при падении
if (testFailed) {
    attachScreenshot("failure.png");
}
```

### ❌ Плохая практика

```java
// Без указания типа
@Attachment("data")
// Лучше указать type и fileExtension

// Слишком большие вложения по умолчанию
@Attachment(value = "huge-log", type = "text/plain")
String attachHugeLog() {
    return Files.readAllBytes(Paths.get("1GB.log")); // Плохо!
}

// Слишком много вложений в цикле
@Test
void badExample() {
    for (int i = 0; i < 1000; i++) {
        Allure.addAttachment("log" + i, "text/plain", "content"); // Перегрузит отчёт
    }
}
```

## 🔗 Комбинирование с @Step

```java
@Step("Выполнить API запрос")
void performApiRequest() {
    // Шаг: прикрепить запрос
    String request = "{...}";
    Allure.addAttachment("request.json", "application/json", request);

    // Выполнить запрос
    String response = executeRequest();

    // Шаг: прикрепить ответ
    Allure.addAttachment("response.json", "application/json", response);
}
```

## 🔗 Автовложения при падении

### Использование Listener

```java
public class ScreenshotListener {
    @Override
    public void testFailure(ExtensionContext context) {
        // Автоматически сохранять скриншот при падении
        byte[] screenshot = ((TakesScreenshot) driver)
            .getScreenshotAs(OutputType.BYTES);

        Allure.addAttachment(
            "failure-screenshot.png",
            "image/png",
            new ByteArrayInputStream(screenshot),
            ".png"
        );
    }
}
```

### Регистрация Listener

```java
@ExtendWith(ScreenshotListener.class)
class MyTests {
    // Скриншоты будут автоматически сохраняться при падении
}
```

## 📊 Отображение в отчёте Allure

### В карточке теста

- Вложения отображаются как ссылки/иконки
- Можно кликнуть для просмотра
- Поддерживается просмотр внутри браузера для текстовых форматов

### Категории вложений

- 📄 Текстовые файлы — просмотр в браузере
- 🖼️ Изображения — просмотр в модальном окне
- 📊 JSON/XML — форматированное отображение
- 📦 Бинарные файлы — скачивание

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/AttachmentAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Attachments](https://allurereport.org/docs/junit5-reference/#attachments)
- [MIME Types Reference](https://www.iana.org/assignments/media-types/media-types.xhtml)
- [Allure & Selenium Screenshots](https://allurereport.org/docs/junit5-selenium/)

## 🎯 Атомарные сценарии

### Сценарий 1: Скриншоты в UI тестах

```java
@Test
void uiTestWithScreenshots() {
    // Скриншот в начале
    attachScreenshot("01-before-test.png");

    // Действия
    navigateToPage();
    attachScreenshot("02-after-navigation.png");

    // Взаимодействие
    clickButton();
    attachScreenshot("03-after-click.png");
}

@Attachment(value = "Скриншот: {0}", type = "image/png", fileExtension = ".png")
private byte[] attachScreenshot(String name) {
    return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
}
```

### Сценарий 2: Логирование в API тестах

```java
@Test
void apiTestWithFullLogging() {
    // Логирование запроса
    HttpRequest request = buildRequest();
    Allure.addAttachment("request.json", "application/json", request.getBody());

    // Логирование времени выполнения
    long startTime = System.currentTimeMillis();
    HttpResponse response = executeRequest(request);
    long duration = System.currentTimeMillis() - startTime;

    // Логирование ответа
    Allure.addAttachment("response.json", "application/json", response.getBody());
    Allure.addAttachment("metrics.txt", "text/plain",
        "Duration: " + duration + "ms\n" +
        "Status: " + response.getStatusCode()
    );
}
```

### Сценарий 3: Дебаг-информация

```java
@Test
void testWithDebugInfo() {
    StringBuilder debugInfo = new StringBuilder();

    debugInfo.append("Environment:\n");
    debugInfo.append("  URL: ").append(baseUrl).append("\n");
    debugInfo.append("  Browser: ").append(browserName).append("\n");

    debugInfo.append("\nTest Data:\n");
    debugInfo.append("  Username: ").append(username).append("\n");
    debugInfo.append("  Password: ").append("*****").append("\n");

    Allure.addAttachment("debug-info.txt", "text/plain", debugInfo.toString());

    // Выполнение теста
    executeTest();
}
```
