# Что такое Swagger и схемы

## OpenAPI и Swagger — основные понятия

### OpenAPI Specification (OAS)
- **Стандарт описания REST API** в формате JSON/YAML
- Позволяет описать все endpoints, параметры, модели данных
- Языконезависимый стандарт
- Актуальная версия: **OpenAPI 3.x**

### Swagger — это инструменты
- **Swagger Editor** — онлайн-редактор для написания спецификаций
- **Swagger UI** — визуализация документации API
- **Swagger Codegen** — генерация кода по спецификации

## Схема (Schema) — что это?

### Определение
Схема = **контракт** описания структуры данных

### Что описывает схема для API:
```
□ Endpoint — URL, метод (GET/POST/PUT/DELETE)
□ Request — параметры, тело запроса
□ Response — коды статусов, тело ответа
□ Models — структура объектов (поля, типы, обязательность)
```

### Пример схемы в формате OpenAPI (YAML):
```yaml
openapi: 3.0.0
info:
  title: User API
  version: 1.0.0

paths:
  /users:
    get:
      summary: Get all users
      responses:
        '200':
          description: Successful response
          content:
            application/json:
              schema:
                type: array
                items:
                  $ref: '#/components/schemas/User'

components:
  schemas:
    User:
      type: object
      properties:
        id:
          type: integer
        name:
          type: string
        email:
          type: string
      required:
        - id
        - name
```

## Зачем нужны схемы?

### 1. **Документация**
- Автоматически генерируемая документация
- Всегда актуальная (если схема в sync с кодом)

### 2. **Генерация кода**
- Клиентские SDK (Java, Python, JS, etc.)
- Server stubs (заготовки кода сервера)
- Модели данных (POJO/DTO)

### 3. **Валидация**
- Проверка запросов/ответов по схеме
- Mock-серверы для тестирования

### 4. **Коммуникация**
- Единый язык для команды
- Frontend и Backend понимают контракт
- Тестировщики видят структуру API

## Важные понятия

### Schema vs Model
- **Schema** — описание в YAML/JSON (контракт)
- **Model** — класс в коде (POJO/DTO)

### Контракт-first подход
1. Сначала пишем схему API
2. Генерируем код по схеме
3. Реализуем бизнес-логику

### Code-first подход
1. Пишем код с аннотациями
2. Генерируем схему из кода
3. Публикуем документацию

## Полезные ссылки
- [OpenAPI Specification](https://swagger.io/specification/)
- [Swagger Editor онлайн](https://editor.swagger.io/)
