# Примеры использования OpenAPI Generator

Этот проект демонстрирует генерацию Java кода из OpenAPI спецификации.

## Структура проекта

```
├── src/test/resources/
│   └── openapi.yaml              # OpenAPI спецификация
├── src/test/java/
│   ├── PetTestWithApiClient.java # Тесты с API клиентом
│   └── PetTestWithRestAssured.java # Тесты с Rest-Assured
└── build.gradle.kts              # Конфигурация Gradle
```

## Как запустить генерацию кода

```bash
./gradlew openApiGenerate
```

Сгенерированный код будет находиться в:
```
build/generated/src/main/java/
├── com/example/model/
│   └── Pet.java           # Сгенерированный DTO
├── com/example/api/
│   └── PetsApi.java       # Сгенерированный API клиент
└── org/openapitools/
    └── ApiClient.java     # Базовый HTTP клиент
```

## Запуск тестов

```bash
./gradlew test
```

## Примечание

Тесты написаны для демонстрации и используют фиктивный URL `https://petstore.example.com`.
В реальном проекте нужно:
1. Использовать mock-сервер (например, WireMock)
2. Или тестовое окружение
3. Или реальные тестовые данные

## Что демонстрируют примеры

### PetTestWithApiClient.java
- Использование сгенерированного API клиента
- Работу с DTO моделями
- Простоту написания тестов

### PetTestWithRestAssured.java
- Использование Rest-Assured с сгенерированными DTO
- Сериализацию DTO в JSON
- Десериализацию JSON в DTO
- Работа с заголовками и path параметрами
