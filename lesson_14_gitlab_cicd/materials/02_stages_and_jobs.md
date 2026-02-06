# Stages и Jobs

## Основные строительные блоки

**Pipeline состоит из:**
- **Stages** (стадии) — этапы выполнения
- **Jobs** (задачи) — конкретные действия

## Иерархия

```
Pipeline
└── Stage 1
    ├── Job 1
    └── Job 2
└── Stage 2
    └── Job 3
```

**Правила:**
- Jobs в одной stage — **параллельно**
- Stages — **последовательно**

## Stages (Стадии)

**Stage** — это логический этап выполнения pipeline.

**Обычные stages:**
```yaml
stages:
  - build    # сборка
  - test     # тестирование
  - report   # отчёты
  - deploy   # деплой (опционально)
```

**Как выполняется:**
```
Stage 1: build  ────────→ Stage 2: test  ────────→ Stage 3: report
  ↓                        ↓                          ↓
выполняются параллельно  выполняются параллельно  выполняются параллельно
```

**Важно:** Если **хотя бы один** job упал в stage — stage считается неудачным, и **следующие stages не выполняются**.

## Jobs (Задачи)

**Job** — это конкретное действие, что нужно выполнить.

### Простой job

```yaml
test:
  stage: test
  script:
    - ./gradlew test
```

**Разбор:**
- `test` — название job
- `stage: test` — в какой stage выполнять
- `script` — команды для выполнения

### Job с artifacts

```yaml
test:
  stage: test
  script:
    - ./gradlew test
  artifacts:
    when: always
    paths:
      - build/allure-results/
      - build/test-results/
```

**Artifacts** — результаты, которые сохраняются после выполнения job.

**Параметры:**
- `when: always` — сохранять всегда, даже если job упал
- `when: on_success` — только при успехе (по умолчанию)
- `paths` — какие файлы сохранять

### Job с переменными окружения

```yaml
test:
  stage: test
  variables:
    TEST_ENV: "production"
    DATABASE_URL: "jdbc:postgresql://localhost:5432/test"
  script:
    - ./gradlew test
```

### Job с условиями выполнения

```yaml
test:
  stage: test
  only:
    - main
    - develop
  script:
    - ./gradlew test
```

**Параметры:**
- `only` — в каких ветках запускать
- `except` — в каких ветках НЕ запускать

## Полный пример pipeline

```yaml
# .gitlab-ci.yml

stages:
  - build
  - test
  - report

# Job 1: Сборка проекта
build:
  stage: build
  script:
    - ./gradlew clean assemble
  artifacts:
    paths:
      - build/libs/*.jar
    expire_in: 1 hour

# Job 2: Запуск тестов
test:
  stage: test
  script:
    - ./gradlew test
  artifacts:
    when: always
    paths:
      - build/allure-results/
      - build/test-results/
    expire_in: 1 week

# Job 3: Отчёт Allure
allure_report:
  stage: report
  script:
    - allure generate build/allure-results --clean -o allure-report
  artifacts:
    paths:
      - allure-report/
    expire_in: 30 days
  only:
    - main
```

**Что происходит:**

```
1. Push в main
   ↓
2. Стадия build
   └─ Job: build (собрать jar)
   ↓
3. Стадия test
   └─ Job: test (запустить тесты)
   ↓
4. Стадия report
   └─ Job: allure_report (сгенерировать отчёт)
```

## Параллельное выполнение jobs

**Пример: несколько тестовых job параллельно**

```yaml
stages:
  - test

unit_tests:
  stage: test
  script:
    - ./gradlew test --tests "*UnitTest*"

integration_tests:
  stage: test
  script:
    - ./gradlew test --tests "*IntegrationTest*"

e2e_tests:
  stage: test
  script:
    - ./gradlew test --tests "*E2ETest*"
```

**Что происходит:**

```
Stage: test
├─ unit_tests ────┐
├─ integration_tests ────┤  (параллельно!)
└─ e2e_tests ────┘
```

Все три job выполняются **одновременно** на разных runners.

## Зависимости между jobs

**По умолчанию** — jobs в следующей stage ждут завершения предыдущей.

**Явные зависимости:**

```yaml
job1:
  stage: build
  script:
    - ./gradlew build

job2:
  stage: test
  needs:
    - job1
  script:
    - ./gradlew test
```

**`needs`** — запустить этот job сразу после завершения указанных jobs (не дожидаясь всей stage).

## Условия выполнения

### Only/Except

```yaml
test:
  stage: test
  only:
    - main
    - /^feature\/.*$/  # ветки, начинающиеся с feature/
  except:
    - skeleton
  script:
    - ./gradlew test
```

### When (когда выполнять)

```yaml
test:
  stage: test
  script:
    - ./gradlew test
  when:
    - on_success  # по умолчанию
    # или
    - on_failure  # только если предыдущие упали
    # или
    - always      # всегда
    # или
    - manual      # вручную (кнопка)
```

## Важные параметры jobs

### Image (образ Docker)

```yaml
test:
  stage: test
  image: openjdk:17-jdk
  script:
    - ./gradlew test
```

**`image`** — какой Docker образ использовать для выполнения job.

### Before_script / After_script

```yaml
test:
  stage: test
  before_script:
    - echo "Начинаем тесты"
    - chmod +x gradlew
  script:
    - ./gradlew test
  after_script:
    - echo "Тесты завершены"
    - ls -la build/test-results/
```

**`before_script`** — выполнить перед script
**`after_script`** — выполнить после (даже при ошибке)

### Cache (кеширование)

```yaml
test:
  stage: test
  cache:
    paths:
      - .gradle/
      - build/
  script:
    - ./gradlew test
```

**`cache`** — кешировать директории между запусками для ускорения.

### Retry (повтор)

```yaml
test:
  stage: test
  script:
    - ./gradlew test
  retry:
    max: 2
    when:
      - runner_system_failure
```

**`retry`** — перезапустить job при ошибках (например, упал runner).

### Timeout

```yaml
test:
  stage: test
  script:
    - ./gradlew test
  timeout: 30m
```

**`timeout`** — максимальное время выполнения job.

## Practical примеры

### Пример 1: Простой pipeline для тестов

```yaml
stages:
  - test

test:
  stage: test
  image: openjdk:17-jdk
  script:
    - chmod +x gradlew
    - ./gradlew test
  artifacts:
    when: always
    paths:
      - build/allure-results/
    expire_in: 7 days
```

### Пример 2: Несколько типов тестов

```yaml
stages:
  - test

unit:
  stage: test
  script:
    - ./gradlew test --tests "*UnitTest*"
  artifacts:
    when: always
    paths:
      - build/test-results/

integration:
  stage: test
  script:
    - ./gradlew test --tests "*IntegrationTest*"
  artifacts:
    when: always
    paths:
      - build/test-results/
```

### Пример 3: Отчёт только на main

```yaml
stages:
  - test
  - report

test:
  stage: test
  script:
    - ./gradlew test
  artifacts:
    when: always
    paths:
      - build/allure-results/

allure:
  stage: report
  script:
    - allure generate build/allure-results --clean -o allure-report
  artifacts:
    paths:
      - allure-report/
  only:
    - main
```

## Лучшие практики

### ✅ Делать jobs независимыми

```yaml
# Хорошо
unit_tests:
  stage: test
  script:
    - ./gradlew test --tests "*Unit*"

integration_tests:
  stage: test
  script:
    - ./gradlew test --tests "*Integration*"
```

### ❌ Не усложнять без необходимости

```yaml
# Плохо (слишком много условий)
test:
  stage: test
  only:
    - main
  except:
    - skeleton
  when: manual
  retry:
    max: 2
  timeout: 1h
  script:
    - ./gradlew test
```

### ✅ Использовать artifacts разумно

```yaml
# Хорошо - только нужное
artifacts:
  paths:
    - build/allure-results/
  expire_in: 7 days

# Плохо - слишком много
artifacts:
  paths:
    - build/  # вся папка build!
  when: always
  expire_in: 365 days
```

## Полезные команды

### Запуск pipeline вручную

**GitLab:**
1. Проект → CI/CD → Pipelines
2. Кнопка "Run pipeline"

### Просмотр логов job

**GitLab:**
1. Проект → CI/CD → Pipelines
2. Нажать на job
3. Видеть логи выполнения

### Retry упавшего job

**GitLab:**
1. Проект → CI/CD → Pipelines
2. Нажать на упавший job
3. Кнопка "Retry"

## Резюме

| Понятие | Описание |
|---------|----------|
| **Stage** | Этап выполнения (build, test, report) |
| **Job** | Конкретная задача в stage |
| **Script** | Команды для выполнения в job |
| **Artifacts** | Результаты выполнения job |
| **Image** | Docker образ для выполнения |
| **Cache** | Кеширование для ускорения |

**Запомнить:**
- Jobs в stage — параллельно
- Stages — последовательно
- Используйте artifacts для сохранения результатов
- `only`/`except` для условий запуска
- `before_script`/`after_script` для подготовки/очистки
- `cache` для ускорения pipeline

---

**Конец урока 14!**
