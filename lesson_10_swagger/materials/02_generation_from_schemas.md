# Как по схемам генерятся методы и модели

## Процесс генерации кода из OpenAPI схемы

### Общая схема работы
```
OpenAPI Schema (YAML/JSON)
         ↓
   OpenAPI Generator
         ↓
    Java Code (DTO + API Client)
         ↓
   Автотесты
```

## Что именно генерируется?

### **Модели данных (DTO)**

Из схемы:
```yaml
components:
  schemas:
    User:
      type: object
      properties:
        id:
          type: integer
          format: int64
        name:
          type: string
        email:
          type: string
      required:
        - id
        - name
```

Генерируется класс:
```java
public class User {
    @JsonProperty("id")
    private Long id;

    @JsonProperty("name")
    private String name;

    @JsonProperty("email")
    private String email;

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
```

### 2. **API Client (классы для работы с API)**

Из схемы:
```yaml
paths:
  /users/{id}:
    get:
      operationId: getUserById
      parameters:
        - name: id
          in: path
          required: true
          schema:
            type: integer
      responses:
        '200':
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/User'
```

Генерируется API класс:
```java
public class UsersApi {
    private ApiClient apiClient;

    public UsersApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public User getUserById(Long id) throws ApiException {
        // HTTP запрос к /users/{id}
        // Десериализация ответа в User
        // Обработка ошибок
    }
}
```

**Важно:** Генерируем DTO модели и API клиент. API клиент можно использовать напрямую или через Rest-Assured.

## Форматы спецификаций

OpenAPI спецификация может быть в двух форматах:

### YAML (рекомендуется)
```yaml
openapi: 3.0.0
info:
  title: Petstore API
  version: 1.0.0
paths:
  /pets:
    get:
      operationId: getPets
      responses:
        '200':
          description: OK
```

**Преимущества YAML:**
- ✅ Читаемость — легче воспринимается человеком
- ✅ Компактность — меньше кода
- ✅ Комментарии — поддерживаются
- ✅ Популярность — чаще используется в документации

### JSON
```json
{
  "openapi": "3.0.0",
  "info": {
    "title": "Petstore API",
    "version": "1.0.0"
  },
  "paths": {
    "/pets": {
      "get": {
        "operationId": "getPets",
        "responses": {
          "200": {
            "description": "OK"
          }
        }
      }
    }
  }
}
```

**Преимущества JSON:**
- ✅ Стандартизация — проще парсить программно
- ✅ Валидация — встроена в многие инструменты
- ✅ Совместимость — работает везде

### Какой формат выбрать?

| Критерий | YAML | JSON |
|----------|------|------|
| Читаемость | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ |
| Компактность | ⭐⭐⭐⭐ | ⭐⭐⭐ |
| Валидация | ⭐⭐⭐ | ⭐⭐⭐⭐⭐ |
| Популярность | ⭐⭐⭐⭐⭐ | ⭐⭐⭐ |

**Рекомендация:** Используйте YAML для написания вручную, JSON — если спецификация генерируется автоматически.

OpenAPI Generator работает с обоими форматами — просто укажите путь к файлу:

```kotlin
openApiGenerate {
    inputSpec.set("$rootDir/src/test/resources/openapi.yaml")  // или openapi.json
}
```

## OpenAPI Generator + Gradle

### Что такое OpenAPI Generator?
Инструмент для генерации Java классов (DTO) из OpenAPI спецификации. Интегрируется в Gradle.

### Gradle конфигурация

```kotlin
plugins {
    java
    id("org.openapi.generator") version "7.9.0"
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

// Добавляем сгенерированный код в sourceSets
sourceSets {
    test {
        java {
            srcDir("$buildDir/generated/src/main/java")
        }
    }
}

dependencies {
    // Rest-Assured для HTTP запросов
    testImplementation("io.rest-assured:rest-assured:5.5.0")
    testImplementation("io.rest-assured:json-schema-validator:5.5.0")

    // Jackson для работы с JSON
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
    implementation("com.fasterxml.jackson.core:jackson-core:2.15.2")
    implementation("com.fasterxml.jackson.core:jackson-annotations:2.15.2")

    // Тестовый фреймворк
    testImplementation(platform("org.junit:junit-bom:5.14.2"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // AssertJ для утверждений
    testImplementation("org.assertj:assertj-core:3.25.0")

    // SLF4J для логирования
    testImplementation("org.slf4j:slf4j-simple:2.0.9")
}

// Конфигурация OpenAPI Generator
openApiGenerate {
    generatorName.set("java")
    inputSpec.set("$rootDir/src/test/resources/openapi.yaml")
    outputDir.set("$buildDir/generated")
    modelPackage.set("com.example.model")
    apiPackage.set("com.example.api")
    library.set("rest-assured")  // Генерируем API клиент для Rest-Assured
    additionalProperties.set(mapOf(
        "dateLibrary" to "java17",
        "serializationLibrary" to "jackson",
        "useJakartaEe" to "true",
    ))

    // Генерируем модели и API
    generateApiTests.set(false)
    generateModelTests.set(false)
    generateModelDocumentation.set(true)

    // Игнорируем лишние файлы при генерации
    ignoreFileOverride.set(".openapi-generator-java-sources.ignore")
}

tasks.test {
    useJUnitPlatform()
}

tasks.compileJava {
    dependsOn("openApiGenerate")
}
```

**Основные параметры:**
- `generatorName.set("java")` — генератор Java кода
- `library.set("rest-assured")` — генерирует API клиент для работы с Rest-Assured
- `modelPackage.set("com.example.model")` — пакет для сгенерированных DTO
- `apiPackage.set("com.example.api")` — пакет для сгенерированных API клиентов
- `serializationLibrary` to "jackson" — использует Jackson для JSON сериализации
- `useJakartaEe` to "true" — использует Jakarta EE вместо javax
- `ignoreFileOverride` — фильтрует лишние файлы при генерации

**SourceSets настройка:**
- Сгенерированный код добавляется в `test` sourceSet
- Генерация запускается автоматически перед компиляцией

## Разделение ответственности

### Кто что делает в процессе генерации?

#### 🛠️ DevOps / Build Engineer / Архитектор

Эти специалисты настраивают инфраструктуру генерации:

```
□ Установка плагина OpenAPI Generator в Gradle
□ Настройка Gradle таски (openApiGenerate)
□ Подключение зависимостей (Jackson, OkHttp, Gson)
□ Конфигурация sourceSets
□ Настройка CI/CD для автоматической генерации
□ Управление версиями плагинов
```

**Итог:** Готовая Gradle конфигурация с таской `./gradlew openApiGenerate`

#### 👨‍💻 Backend Developer

Разработчики API обеспечивают спецификацию:

```
□ Разработка OpenAPI спецификации (YAML/JSON)
□ Публикация спецификации в репозитории
□ Обновление спецификации при изменениях API
□ Версионирование API
```

**Итог:** Валидная OpenAPI спецификация в репозитории

#### 🧪 QA Engineer / Автотестировщик

Тестировщики используют результат генерации:

```
□ Запуск генерации: ./gradlew openApiGenerate
□ Использование DTO моделей в тестах
□ Использование API клиента в тестах
□ Написание тестов с сгенерированным кодом
□ Обновление тестов при изменении API
```

**Итог:** Автотесты с типизированными DTO и API клиентом

### Что НЕ делает тестировщик?

- ❌ **Не настраивает Gradle плагины** — это работа DevOps/Build Engineer
- ❌ **Не управляет зависимостями** — это работа архитектора/DevOps
- ❌ **Не пишет OpenAPI спецификацию** — это работа Backend Developer
- ❌ **Не настраивает CI/CD пайплайны** — это работа DevOps

### Рабочий процесс тестировщика

```
1. Получает готовый проект с настроенной генерацией
   ↓
2. Запускает: ./gradlew openApiGenerate
   ↓
3. Видит сгенерированные DTO и API клиент
   ↓
4. Пишет тесты, используя сгенерированный код
   ↓
5. При изменениях API:
   - DevOps обновляет спецификацию
   - Тестировщик запускает генерацию
   - Обновляет тесты, если изменилась структура
```

### Важные моменты

- **Генерация — это одноразовая настройка** инфраструктуры, которую делают специалисты
- **Тестировщик фокусируется на тестах**, а не на конфигурации build tools
- **CI/CD автоматически генерирует код** при сборке проекта
- **Спецификация хранится локально** — отдельная Gradle таска получает её в проект

## Практический пример

### Шаг 1: Есть спецификация API

Спецификация может быть в формате YAML или JSON. Пример для YAML:

Файл `src/test/resources/openapi.yaml`:
```yaml
openapi: 3.0.0
info:
  title: Petstore API
  version: 1.0.0
paths:
  /pets:
    get:
      operationId: getPets
      responses:
        '200':
          content:
            application/json:
              schema:
                type: array
                items:
                  $ref: '#/components/schemas/Pet'
  /pets/{id}:
    get:
      operationId: getPetById
      parameters:
        - name: id
          in: path
          required: true
          schema:
            type: integer
      responses:
        '200':
          content:
            application/json:
              schema:
                $ref: '#/components/schemas/Pet'
components:
  schemas:
    Pet:
      type: object
      properties:
        id:
          type: integer
          format: int64
        name:
          type: string
        tag:
          type: string
      required:
        - id
        - name
```

### Шаг 2: Запускаем генерацию

```bash
./gradlew openApiGenerate
```

### Шаг 3: Структура сгенерированного кода

```
build/generated/src/main/java/
├── com/example/
│   ├── ApiClient.java           # Базовый HTTP клиент
│   ├── JacksonObjectMapper.java # ObjectMapper для JSON
│   └── ... (вспомогательные классы)
├── com/example/api/
│   ├── DefaultApi.java          # Основной API клиент с методами
│   └── Oper.java                # Интерфейс для операций
└── com/example/model/
    └── Pet.java                 # Сгенерированный DTO
```

### Шаг 4: Используем сгенерированный код

#### Вариант 1: Использование API клиента напрямую

```java
import com.example.ApiClient;
import com.example.api.DefaultApi;
import com.example.model.Pet;
import io.restassured.builder.RequestSpecBuilder;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class PetTestWithApiClient {

    private DefaultApi petsApi;

    @BeforeEach
    void setUp() {
        // Инициализация API клиента
        petsApi = ApiClient.api(
                ApiClient.Config.apiConfig().reqSpecSupplier(() ->
                        new RequestSpecBuilder()
                                .setBaseUri("https://petstore.example.com/v1"))
        )._default();
    }

    @Test
    void testGetPetById() {
        // Вызов метода через API клиент
        // idPath принимает Object, но передаём Long (1L)
        Pet pet = petsApi.getPetById()
                .idPath(1L);

        // Проверки
        assertThat(pet).isNotNull();
        assertThat(pet.getId()).isEqualTo(1L);
        assertThat(pet.getName()).isNotBlank();
    }

    @Test
    void testCreatePet() {
        // Создаём DTO для запроса
        Pet newPet = new Pet();
        newPet.setId(999L);
        newPet.setName("Buddy");
        newPet.setTag("dog");

        // Создаём через API клиент
        Pet createdPet = petsApi.createPet()
                .body(newPet);

        // Проверки
        assertThat(createdPet).isNotNull();
        assertThat(createdPet.getId()).isEqualTo(999L);
        assertThat(createdPet.getName()).isEqualTo("Buddy");
        assertThat(createdPet.getTag()).isEqualTo("dog");
    }
}
```

**Важно:** Параметры типа `Object` (например, `idPath(Object id)`) принимают любые числовые типы:
- `.idPath(1L)` — передаём Long
- `.idPath(123)` — передаём Integer (тоже сработает)

#### Вариант 2: Использование с Rest-Assured

```java
import com.example.model.Pet;
import io.restassured.RestAssured;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;

public class PetTestWithRestAssured {

    @Test
    void testGetAllPets() {
        // Rest-Assured запрос с десериализацией в DTO
        Pet[] pets = given()
            .baseUri("https://petstore.example.com")
            .basePath("/v1")
            .when()
            .get("/pets")
            .then()
            .statusCode(200)
            .extract()
            .as(Pet[].class);  // Десериализация JSON в массив DTO

        // Проверки
        assertThat(pets)
            .isNotNull()
            .isNotEmpty();

        assertThat(pets[0].getId())
            .isPositive();

        assertThat(pets[0].getName())
            .isNotBlank();
    }

    @Test
    void testGetPetById() {
        Long petId = 1L;

        Pet pet = given()
            .baseUri("https://petstore.example.com")
            .basePath("/v1")
            .pathParam("id", petId)
            .when()
            .get("/pets/{id}")
            .then()
            .statusCode(200)
            .extract()
            .as(Pet.class);

        assertThat(pet.getId()).isEqualTo(petId);
        assertThat(pet.getName()).isNotBlank();
    }

    @Test
    void testCreatePet() {
        // Создаём DTO для запроса
        Pet newPet = new Pet();
        newPet.setId(999L);
        newPet.setName("Buddy");
        newPet.setTag("dog");

        // Отправляем DTO как JSON в теле запроса
        Pet createdPet = given()
            .baseUri("https://petstore.example.com")
            .basePath("/v1")
            .contentType("application/json")
            .body(newPet)  // Rest-Assured сериализует DTO в JSON
            .when()
            .post("/pets")
            .then()
            .statusCode(201)
            .extract()
            .as(Pet.class);

        assertThat(createdPet.getId()).isEqualTo(999L);
        assertThat(createdPet.getName()).isEqualTo("Buddy");
    }
}
```

## Выбор подхода: API клиент vs Rest-Assured

### 🎯 Основной подход: API клиент (ОБЯЗАТЕЛЬНЫЙ)

**API клиент — это ПРЕДПОЧТИТЕЛЬНЫЙ и ОБЯЗАТЕЛЬНЫЙ подход в командах.**

- ✅ **Меньше кода** — не нужно писать лишний код при тестировании методов
- ✅ **Отслеживание изменений** — оперативное отслеживание изменений в спецификации API
- ✅ **Следование параметрам** — четкое следование параметрам из спецификации
- ✅ **Типизация** — все параметры типизированы (DTO, Long, String)
- ✅ **Переопределение** — можно использовать `@Override` для сложных сценариев
- ✅ **Проверки Rest-Assured** — типовые подходы Rest-Assured для проверок тел ответов

```java
// Fluent API с типизацией
Pet pet = petsApi.getPetById()
    .idPath(1L);  // Long — типизированный параметр
```

### 🔧 Расширение через @Override

Для сложных случаев можно переопределять методы API клиента:

```java
public class ExtendedDefaultApi extends DefaultApi {

    // Переопределяем метод для добавления авторизации
    @Override
    public GetPetByIdOper getPetById() {
        GetPetByIdOper oper = super.getPetById();
        oper.reqSpec(spec -> spec.addHeader("Authorization", "Bearer token"));
        return oper;
    }
}
```

### 📋 Использование Rest-Assured для проверок

API клиент позволяет использовать все возможности Rest-Assured для проверок:

```java
// API клиент + проверки Rest-Assured
petsApi.getPetById()
    .idPath(1L)
    .execute(response -> {
        // Типовые проверки Rest-Assured
        response.then()
            .statusCode(200)
            .header("Content-Type", containsString("application/json"));

        // Десериализация в DTO
        return response.as(Pet.class);
    });
```

### ⚠️ Проблемы прямого использования Rest-Assured

Использование Rest-Assured напрямую (без API клиента) хотя и дает полную гибкость, но создаёт значительные проблемы:

**Проблемы прямого использования Rest-Assured:**

- ❌ **Большая нагрузка на память** — нужно запоминать все параметры методов API
- ❌ **Ручное построение DTO** — приходится вручную создавать модели запросов
- ❌ **Нет проверки соответствия спецификации** — можно отправить неверный запрос
- ❌ **Сложно отслеживать изменения** — при изменении API нужно искать все тесты
- ❌ **Дублирование кода** — одинаковые запросы повторяются в разных тестах

**Пример проблемного кода (прямое использование Rest-Assured):**

```java
// ❌ Плохо: нужно помнить структуру запроса и DTO
Pet pet = given()
    .baseUri("https://api.example.com")
    .basePath("/v1")
    .pathParam("id", 1L)          // Нужно помнить параметры
    .header("Content-Type", "application/json")
    .when()
    .get("/pets/{id}")            // Нужно помнить эндпоинт
    .then()
    .statusCode(200)
    .extract()
    .as(Pet.class);               // Нужно помнить структуру ответа
```

**Сравнение с API клиентом:**

```java
// ✅ Хорошо: всё типизировано и проверено
Pet pet = petsApi.getPetById()
    .idPath(1L);  // IDE подсказывает параметры, компилятор проверяет типы
```

## Работа с DTO через API клиент

### Создание DTO и отправка через API клиент

```java
// Создаём DTO
Pet newPet = new Pet();
newPet.setId(1L);
newPet.setName("Cat");

// API клиент автоматически сериализует DTO в JSON
Pet createdPet = petsApi.createPet()
    .body(newPet);  // DTO → JSON
```

### Получение DTO через API клиент

```java
// API клиент автоматически десериализует JSON в DTO
Pet pet = petsApi.getPetById()
    .idPath(1L);  // JSON → DTO
```

### Расширенные проверки с execute()

Для сложных проверок можно использовать метод `execute()`:

```java
// API клиент + расширенные проверки
Pet pet = petsApi.getPetById()
    .idPath(1L)
    .execute(response -> {
        // Проверки через Rest-Assured
        response.then()
            .statusCode(200)
            .header("Content-Type", containsString("application/json"));

        // Возвращаем десериализованный DTO
        return response.as(Pet.class);
    });
```

## Преимущества подхода

### ✅ Генерация DTO + API клиент (ОБЯЗАТЕЛЬНЫЙ подход):

- **Меньше кода** — не нужно писать HTTP запросы вручную
- **Отслеживание изменений** — оперативное отслеживание изменений в спецификации API
- **Следование спецификации** — четкое следование параметрам из OpenAPI схемы
- **Типизация** — строго типизированные DTO и методы вместо Map<String, Object>
- **Гибкость через @Override** — можно переопределять методы для сложных сценариев
- **Проверки Rest-Assured** — полноценный доступ к проверкам через execute()
- **Читаемость** — тесты читаются проще с бизнес-моделями
- **Поддержка** — при изменении API обновляем схему и регенерируем код

### ⚠️ Особенности:

- DTO генерируются в `build/generated` — не добавляем в git
- При изменении схемы — перегенерируем и исправим тесты
- Иногда нужны кастомные методы — используем @Override для расширения функциональности

## Workflow работы

```
1. Разработчик обновляет openapi.yaml
         ↓
2. Запускаем ./gradlew openApiGenerate
         ↓
3. Получаем обновлённые DTO
         ↓
4. Исправляем тесты (если изменилась структура)
         ↓
5. Запускаем тесты
```

## Полезные ссылки

- [OpenAPI Generator Gradle Plugin](https://github.com/OpenAPITools/openapi-generator/tree/master/modules/openapi-generator-gradle-plugin)
- [Rest-Assured Documentation](https://rest-assured.io/)
- [Jackson JSON](https://github.com/FasterXML/jackson)
