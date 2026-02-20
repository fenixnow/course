# Зависимости в Gradle

## Что такое зависимости

**Зависимости** — это внешние библиотеки, которые использует ваш проект.

**Примеры зависимостей:**
- JUnit для тестов
- Selenium для автоматизации
- Jackson для JSON
- Lombok для генерации кода

> **Важно:** Установкой, обновлением и управлением версиями зависимостей занимаются DevOps инженеры или build engineers. Штатному тестировщику достаточно знать, какие зависимости используются в проекте, и уметь их использовать в коде.

## Где указываются зависимости

**Основной файл:**
```kotlin
// build.gradle.kts

dependencies {
    // здесь добавляются зависимости
}
```

## Конфигурации зависимостей

**Конфигурация** — это "сегмент" зависимостей с определённым назначением.

### Основные конфигурации

#### `implementation` — основная реализация

**Что означает:**
- Библиотека нужна для работы кода
- Не видна другим модулям (если это многомодульный проект)
- Компилируется, но не транзитивна для других

**Когда использовать:**
- Для всех библиотек в основном коде
- Для внутренних зависимостей модуля

```kotlin
dependencies {
    implementation("org.junit.jupiter:junit-jupiter:5.10.0")
    implementation("com.fasterxml.jackson.core:jackson-databind:2.15.2")
}
```

#### `testImplementation` — только для тестов

**Что означает:**
- Библиотека доступна только в тестах
- Не попадает в итоговый JAR
- Видна только в `src/test/`

**Когда использовать:**
- Для всех тестовых библиотек
- JUnit, AssertJ, TestContainers и т.д.

```kotlin
dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("org.assertj:assertj-core:3.24.2")
    testImplementation("io.rest-assured:rest-assured:5.3.0")
}
```

#### `compileOnly` — только для компиляции

**Что означает:**
- Нужна только при компиляции
- НЕ попадает в итоговый JAR
- Ожидается, что будет предоставлена средой выполнения

**Когда использовать:**
- Lombok (генерирует код на этапе компиляции)
- Аннотации, которые нужны только для компиляции
- Servlet API (предоставляется сервлет-контейнером)

```kotlin
dependencies {
    compileOnly("org.projectlombok:lombok:1.18.28")
    compileOnly("jakarta.servlet:jakarta.servlet-api:6.0.0")
}
```

#### `annotationProcessor` — процессоры аннотаций

**Что означает:**
- Библиотека обрабатывает аннотации при компиляции
- Генерирует дополнительный код

**Когда использовать:**
- Lombok (обязательно!)
- MapStruct
- AutoValue

```kotlin
dependencies {
    compileOnly("org.projectlombok:lombok:1.18.28")
    annotationProcessor("org.projectlombok:lombok:1.18.28")
}
```

#### `runtimeOnly` — только во время выполнения

**Что означает:**
- Не нужна для компиляции
- Нужна только при запуске приложения

**Когда использовать:**
- JDBC драйверы
- Логгеры (SLF4J bindings)
- Динамически подгружаемые библиотеки

```kotlin
dependencies {
    runtimeOnly("ch.qos.logback:logback-classic:1.4.11")
    runtimeOnly("org.postgresql:postgresql:42.6.0")
}
```

## Синтаксис добавления зависимостей

### Стандартный формат

```kotlin
dependencies {
    implementation("group:artifact:version")
}
```

**Пример:**
```kotlin
dependencies {
    implementation("org.junit.jupiter:junit-jupiter:5.10.0")
    //            ^^^^^^^^^^^^^^^^^  ^^^^^^^^^^^^^^^  ^^^^^^^^
    //            Group              Artifact          Version
}
```

### Альтернативный синтаксис (_named arguments_)

```kotlin
dependencies {
    implementation(group = "org.junit.jupiter", name = "junit-jupiter", version = "5.10.0")
}
```

### С использованием переменных

```kotlin
// В начале файла
val junitVersion = "5.10.0"
val jacksonVersion = "2.15.2"

dependencies {
    implementation("org.junit.jupiter:junit-jupiter:$junitVersion")
    implementation("com.fasterxml.jackson.core:jackson-databind:$jacksonVersion")
}
```

## Управление версиями

### Переменные в build.gradle.kts

```kotlin
// build.gradle.kts

val junitVersion = "5.10.0"
val seleniumVersion = "4.13.0"

dependencies {
    testImplementation("org.junit.jupiter:junit-jupiter:$junitVersion")
    implementation("org.seleniumhq.selenium:selenium-java:$seleniumVersion")
}
```

## Транзитивные зависимости

**Транзитивные зависимости** — это зависимости зависимостей.

**Пример:**
```kotlin
dependencies {
    implementation("org.seleniumhq.selenium:selenium-java:4.13.0")
}
```

**Selenium зависит от:**
```
selenium-java
├── selenium-api
├── selenium-chrome-driver
│   └── selenium-api
├── selenium-firefox-driver
│   └── selenium-api
└── ...
```

Gradle автоматически загрузит ВСЁ дерево зависимостей.

## Исключение зависимостей

**Зачем нужно:**
- Избежать конфликтов версий
- Исключить ненужную транзитивную зависимость

### Исключить конкретную транзитивную зависимость

```kotlin
dependencies {
    implementation("org.example:library:1.0.0") {
        exclude(group = "org.unwanted", module = "unwanted-library")
    }
}
```

### Исключить группу

```kotlin
dependencies {
    implementation("org.example:library:1.0.0") {
        exclude(group = "org.unwanted")
    }
}
```

## Конфликты зависимостей

**Что происходит:**
- Две зависимости требуют разные версии одной библиотеки
- Gradle выбирает новую версию по умолчанию

**Пример:**
```
Library A → commons-lang3:3.12.0
Library B → commons-lang3:3.14.0

Gradle выберет: 3.14.0 (новую)
```

### Разрешение конфликтов

**Вариант 1: Принудительно указать версию**

```kotlin
configurations.all {
    resolutionStrategy {
        force("org.apache.commons:commons-lang3:3.13.0")
    }
}
```

**Вариант 2: Запретить конфликтующие версии**

```kotlin
configurations.all {
    resolutionStrategy {
        failOnVersionConflict()
    }
}
```

**Вариант 3: Исключить транзитивную зависимость**

```kotlin
dependencies {
    implementation("org.example:a:1.0.0") {
        exclude(group = "org.conflict", module = "conflict-lib")
    }
}
```

## Репозитории

**Репозитории** — это места, откуда Gradle скачивает зависимости.

### Основные репозитории

**Maven Central:**
```kotlin
repositories {
    mavenCentral()
}
```

**Google Maven (для Android):**
```kotlin
repositories {
    mavenCentral()
    google()
}
```

**Свой репозиторий:**
```kotlin
repositories {
    maven {
        url = uri("https://repo.example.com/maven2")
        credentials {
            username = "user"
            password = "pass"
        }
    }
}
```

**Локальный репозиторий:**
```kotlin
repositories {
    mavenLocal()
}
```

## Полезные команды

### Показать дерево зависимостей

```bash
./gradlew dependencies
```

### Показать зависимости для конкретной конфигурации

```bash
./gradlew dependencies --configuration testRuntimeClasspath
```

### Найти, откуда взялась зависимость

```bash
./gradlew dependencyInsight --dependency selenium-api
```

### Анализ зависимостей (плагин)

```kotlin
plugins {
    id("com.github.ben-manes.versions") version "0.47.0"
}
```

```bash
./gradlew dependencyUpdates
# Покажет, какие зависимости устарели
```

## Практические примеры

### Пример 1: Проект автотестов

```kotlin
dependencies {
    // Тестовый фреймворк
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")

    // Web-автоматизация (Selenium)
    implementation("org.seleniumhq.selenium:selenium-java:4.13.0")
    implementation("io.github.bonigarcia:webdrivermanager:5.5.3")

    // Web-автоматизация (Selenide)
    testImplementation("com.codeborne:selenide:7.0.4")

    // REST тесты
    testImplementation("io.rest-assured:rest-assured:5.3.2")

    // Утверждения
    testImplementation("org.assertj:assertj-core:3.24.2")

    // Логгер
    implementation("org.slf4j:slf4j-api:2.0.7")
    runtimeOnly("ch.qos.logback:logback-classic:1.4.11")

    // Allure
    testImplementation("io.qameta.allure:allure-junit5:2.24.0")
}
```

### Пример 2: Исключение ненужного логгера

```kotlin
dependencies {
    implementation("org.example:library:1.0.0") {
        exclude(group = "commons-logging", module = "commons-logging")
    }
}
```

## Резюме

| Конфигурация | Когда использовать | Пример |
|--------------|-------------------|---------|
| **implementation** | Основной код | Бизнес-логика, сервисы |
| **testImplementation** | Тесты | JUnit, AssertJ |
| **compileOnly** | Компиляция | Lombok, аннотации |
| **annotationProcessor** | Процессоры | Lombok, MapStruct |
| **runtimeOnly** | Runtime | JDBC драйверы, логгеры |

**Запомнить:**
- `testImplementation` для тестов (не попадает в JAR)
- `implementation` для основного кода
- Lombok = `compileOnly` + `annotationProcessor`
- `./gradlew dependencies` для просмотра дерева

---

**Следующий урок:** [Структура и конфигурация проекта](04_project_structure.md)
