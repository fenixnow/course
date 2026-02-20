# allurectl — CLI инструмент для Allure TestOps

## Что такое allurectl

**allurectl** — это command-line инструмент, который является обёрткой над API Allure TestOps. Он позволяет взаимодействовать с Allure TestOps из командной строки.

### Основные возможности

```
□ Загрузка результатов тестов в Allure TestOps
□ Управление тестовыми запусками (launches)
□ Работа с тест-кейсами и проектами
□ Интеграция с CI/CD системами
```

## Два режима работы

### 1. Non-CI mode (локальный режим)

Запускается, когда allurectl НЕ обнаруживает переменные CI-системы.

**Используется:** редко, в основном для отладки или разовой загрузки результатов.

```bash
allurectl upload --endpoint https://testops.example.com \
    --token YOUR_TOKEN \
    --project-id 100 \
    --launch-name "Local tests" \
    path/to/allure-results
```

### 2. CI mode (режим CI/CD)

Запускается автоматически, когда allurectl обнаруживает переменные CI-системы (GitLab CI, GitHub Actions, Jenkins и др.).

**Используется:** постоянно в пайплайнах для автоматической загрузки результатов.

## Основные команды

### `watch` — рекомендуемый способ

Отправляет результаты тестов в **реальном времени**, пока тесты выполняются.

**Преимущества:**
- Не нужно ждать завершения всех тестов
- Результаты появляются в TestOps сразу по мере выполнения
- Меньшая нагрузка на сервер

**Пример для CI/CD:**

```bash
export ALLURE_ENDPOINT=https://testops.example.com
export ALLURE_TOKEN=your-token-here
export ALLURE_PROJECT_ID=100
export ALLURE_LAUNCH_NAME="Build #${CI_PIPELINE_ID}"
export ALLURE_RESULTS=path/to/allure-results

allurectl watch -- ./gradlew clean test
```

### `upload` — альтернативный способ

Отправляет результаты **после** завершения всех тестов.

**Когда используется:**
- Если `watch` по какой-то причине не подходит
- Для разовой загрузки уже готовых результатов
- В редких случаях специфичных тестовых фреймворков

```bash
allurectl upload --endpoint https://testops.example.com \
    --token YOUR_TOKEN \
    --project-id 100 \
    path/to/allure-results
```

## Основные переменные окружения

| Переменная | Описание |
|------------|----------|
| `ALLURE_ENDPOINT` | URL экземпляра Allure TestOps |
| `ALLURE_TOKEN` | API токен пользователя |
| `ALLURE_PROJECT_ID` | ID проекта в TestOps |
| `ALLURE_LAUNCH_NAME` | Название запуска тестов |
| `ALLURE_LAUNCH_TAGS` | Теги для запуска (через запятую) |
| `ALLURE_RESULTS` | Путь к папке с результатами |

## Установка

### Linux/Mac

```bash
# Скачать последнюю версию
wget https://github.com/allure-framework/allurectl/releases/latest/download/allurectl_linux_amd64 -O ./allurectl
chmod +x ./allurectl
```

### Windows

Скачать с [GitHub Releases](https://github.com/allure-framework/allurectl/releases)

### Получение API токена

1. Зайти в Allure TestOps
2. Открыть пользовательское меню
3. Раздел "API Tokens"
4. Создать новый токен

## Локальное использование

Хотя allurectl **можно** использовать локально, это обычно не требуется:

**Зачем может понадобиться:**
- Проверка подключения к TestOps
- Отладка интеграции
- Разовая загрузка результатов тестов

**Проверка подключения:**

```bash
export ALLURE_TOKEN=your-token
export ALLURE_ENDPOINT=https://testops.example.com

allurectl auth login
```

**Локальная загрузка результатов:**

```bash
export ALLURE_ENDPOINT=https://testops.example.com
export ALLURE_TOKEN=your-token
export ALLURE_PROJECT_ID=100

allurectl upload --launch-name "Local debug" path/to/allure-results
```

## Важные особенности

### Test Plan (тестовые планы)

allurectl поддерживает **селективный запуск тестов**:

- Allure TestOps создаёт `testplan.json` с тест-кейсами для запуска
- allurectl автоматически определяет и запускает только нужные тесты
- Полностью автоматизировано (с версии 2.10.0)

### Обработка больших файлов

- Все файлы более 2MB не обрабатываются TestOps
- Флаг `--skip-too-big` пропускает такие файлы при загрузке
- Экономит время и ресурсы

### Игнорирование аттачей успешных тестов

Флаг `--ignore-passed-test-attachments`:
- Не загружает аттачи для прошедших тестов
- Уменьшает объём хранилища
- Ускоряет обработку результатов

## Рекомендации

### ✅ Использовать в CI/CD

```bash
# Рекомендуемый способ для пайплайнов
allurectl watch -- ./gradlew clean test
```

### ❌ Не рекомендуется для локальной разработки

Локальное использование allurectl обычно избыточно:
- Локально можно просмотреть отчёт через `allure serve`
- Загрузка в TestOps нужна для командной работы и истории запусков
- Для локальной отладки достаточно локального Allure Report

### 💡 Best Practice

1. **В CI/CD:** всегда использовать `watch`
2. **Конфигурация через env vars:** чище и надёжнее
3. **Именование запусков:** использовать переменные CI для уникальности
4. **Теги:** добавлять теги для фильтрации в TestOps

## Резюме

| Аспект | Описание |
|--------|----------|
| **Назначение** | CLI-обёртка над API Allure TestOps |
| **Основное использование** | CI/CD пайплайны |
| **Локальное использование** | Редко, в основном для отладки |
| **Рекомендуемая команда** | `allurectl watch` |
| **Альтернатива** | `allurectl upload` (в редких случаях) |