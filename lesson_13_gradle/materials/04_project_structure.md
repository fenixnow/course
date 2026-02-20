# Структура и конфигурация Gradle проекта

## Стандартная структура проекта

```
my-project/
├── build.gradle.kts          # Конфигурация сборки (Kotlin DSL)
├── settings.gradle.kts       # Настройки проекта
├── gradle.properties         # Глобальные свойства
├── build/                    # Результаты сборки (создаётся Gradle)
├── src/                      # Исходный код
│   ├── main/
│   │   ├── java/             # Java код
│   │   ├── kotlin/           # Kotlin код (если есть)
│   │   └── resources/        # Ресурсы (config, properties)
│   └── test/
│       ├── java/             # Тесты на Java
│       ├── kotlin/           # Тесты на Kotlin
│       └── resources/        # Тестовые ресурсы
├── gradle/
│   └── wrapper/              # Gradle Wrapper
└── .gradle/                  # Кеш Gradle (создаётся автоматически)
```

## Основные файлы конфигурации

### 1. `build.gradle.kts` — основной файл сборки

> **Важно:** `build.gradle.kts` — это современная реализация конфигурационного файла Gradle на языке Kotlin. На старых проектах вы можете встретить `build.gradle` (на языке Groovy). Оба варианта работают одинаково, но `.kts` версия рекомендуется для новых проектов.

**Что настраивается:**
- Плагины
- Зависимости
- Задачи (tasks)
- Конфигурация проекта

**Пример:**
```kotlin
plugins {
    java
    application
}

group = "com.example"
version = "1.0.0"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.junit.jupiter:junit-jupiter:5.10.0")
    testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
}

tasks.test {
    useJUnitPlatform()
}
```

**Разделы `build.gradle.kts`:**

#### `plugins {}` — подключаемые плагины

```kotlin
plugins {
    // Java плагин (компиляция Java)
    java

    // Application плагин (для запуска приложений)
    application

    // Внешний плагин
    id("com.github.ben-manes.versions") version "0.47.0"

    // Плагин из buildSrc
    id("my.custom.plugin")
}
```

**Частые плагины:**
- `java` — поддержка Java
- `application` — запуск Java приложений
- `checkstyle` — проверка стиля кода
- `pmd` — анализ кода
- `jacoco` — покрытие тестами

#### Группа и версия

```kotlin
group = "com.example.myproject"
version = "1.0.0"
```

Используется при создании JAR:
```
myproject-1.0.0.jar
```

#### `repositories {}` — откуда скачивать зависимости

```kotlin
repositories {
    mavenCentral()              // Основной репозиторий
    google()                    // Google Maven (Android)
    mavenLocal()                // Локальный репозиторий
    maven { url = uri("https://repo.spring.io/milestone") }
}
```

#### `dependencies {}` — зависимости проекта

```kotlin
dependencies {
    implementation("...")
    testImplementation("...")
    // (подробнее в уроке 3)
}
```

#### `tasks {}` — конфигурация задач

```kotlin
tasks.test {
    useJUnitPlatform()
}

tasks.compileJava {
    options.encoding = "UTF-8"
}

tasks.jar {
    manifest {
        attributes("Main-Class" to "com.example.Main")
    }
}
```

### 2. `settings.gradle.kts` — настройки проекта

**Что настраивается:**
- Имя проекта
- Подмодули (для многомодульных проектов)
- Репозитории плагинов
- Miraлизацию

**Пример:**
```kotlin
rootProject.name = "my-project"

include("module-core")
include("module-app")
```

**Для многомодульного проекта:**
```kotlin
rootProject.name = "big-project"

include(
    "core",
    "web",
    "api"
)
```

Структура:
```
big-project/
├── build.gradle.kts
├── settings.gradle.kts
├── core/
│   └── build.gradle.kts
├── web/
│   └── build.gradle.kts
└── api/
    └── build.gradle.kts
```

### 3. `gradle.properties` — глобальные свойства

**Что настраивается:**
- Версии зависимостей
- Настройки JVM
- Флаги оптимизации
- Секреты (⚠️ не коммитить в git!)

**Пример:**
```properties
# Версии
org.gradle.java.home=/Library/Java/JavaVirtualMachines/jdk-17.jdk/Contents/Home

# JVM опции
org.gradle.jvmargs=-Xmx2048m -XX:MaxMetaspaceSize=512m

# Свойства проекта
version=1.0.0
group=com.example
```

**Использование в `build.gradle.kts`:**
```kotlin
version = property("version") as String
group = property("group") as String
```

## Gradle Wrapper

**Gradle Wrapper** — это скрипт, который позволяет запускать Gradle без установки.

**Файлы Wrapper:**
```
gradle/
├── wrapper/
│   ├── gradle-wrapper.jar     # JAR wrapper'а
│   └── gradle-wrapper.properties
├── gradlew                    # Скрипт для Unix/Mac
└── gradlew.bat                # Скрипт для Windows
```

**Зачем нужен:**
- Команда использует одну версию Gradle
- Не нужно устанавливать Gradle
- Гарантирует воспроизводимость сборки

**Использование:**
```bash
# Вместо:
gradle build

# Используем:
./gradlew build       # Mac/Linux
gradlew.bat build     # Windows
```

**Указание версии Gradle:**

В `gradle/wrapper/gradle-wrapper.properties`:
```properties
distributionUrl=https\://services.gradle.org/distributions/gradle-8.5-bin.zip
```

Или через задачу:
```bash
./gradlew wrapper --gradle-version 8.5
```

## Папка `build/`

**Что содержится:**
- Скомпилированные классы
- JAR файлы
- Отчёты тестов
- Результаты задач

**Структура:**
```
build/
├── classes/
│   ├── java/main/         # Скомпилированные классы
│   └── java/test/         # Скомпилированные тесты
├── libs/
│   └── myproject-1.0.0.jar # Собранный JAR
├── reports/
│   └── tests/
│       └── test/          # HTML отчёты тестов
├── test-results/
│   └── test/              # XML результаты тестов
└── tmp/
    └── test/              # Временные файлы
```

**Важно:** Папка `build/` удаляется командой `clean`.

## Source Sets (Наборы исходников)

**Source Set** — это логическая группа исходного кода.

**Стандартные source sets:**
- `main` — основной код
- `test` — тестовый код

**Структура:**
```
src/
├── main/
│   ├── java/              # Java код main
│   └── resources/         # Ресурсы main
└── test/
    ├── java/              # Java код test
    └── resources/         # Ресурсы test
```

**Создание своего source set:**
```kotlin
sourceSets {
    create("integrationTest") {
        java.srcDir("src/integrationTest/java")
        resources.srcDir("src/integrationTest/resources")
        compileClasspath += sourceSets.main.get().output
        runtimeClasspath += sourceSets.main.get().output
    }
}

configurations["integrationTestImplementation"]
    .extendsFrom(configurations.testImplementation.get())
```

## Конфигурация задач

### Настройка задачи `test`

```kotlin
tasks.test {
    // Использовать JUnit 5
    useJUnitPlatform()

    // Показывать логи в консоли
    testLogging {
        events("passed", "skipped", "failed")
        showStandardStreams = true
    }

    // Останавливаться при ошибке
    failFast = true

    // Память для тестов
    maxHeapSize = "2g"
}
```

### Настройка компиляции

```kotlin
tasks.compileJava {
    sourceCompatibility = "17"
    targetCompatibility = "17"

    options.encoding = "UTF-8"
    options.compilerArgs.add("-Xlint:unchecked")
}
```

### Создание JAR

```kotlin
tasks.jar {
    manifest {
        attributes(
            "Main-Class" to "com.example.Main",
            "Implementation-Version" to version
        )
    }

    // Включить зависимости в JAR (fat JAR)
    from(configurations.runtimeClasspath.get()
        .map { if (it.isDirectory) it else zipTree(it) })
}
```

## Многомодульные проекты

**Зачем нужно:**
- Разделение большого проекта на модули
- Переиспользование кода между модулями
- Независимая сборка модулей

**Пример структуры:**
```
e-commerce/
├── build.gradle.kts
├── settings.gradle.kts
├── core/
│   └── build.gradle.kts
├── web/
│   └── build.gradle.kts
└── api/
    └── build.gradle.kts
```

**`settings.gradle.kts`:**
```kotlin
rootProject.name = "e-commerce"

include("core", "web", "api")
```

**`build.gradle.kts` (root):**
```kotlin
plugins {
    java
}

subprojects {
    apply(plugin = "java")

    repositories {
        mavenCentral()
    }

    dependencies {
        testImplementation("org.junit.jupiter:junit-jupiter:5.10.0")
    }

    tasks.test {
        useJUnitPlatform()
    }
}
```

**Зависимость между модулями:**

`web/build.gradle.kts`:
```kotlin
dependencies {
    implementation(project(":core"))
    implementation(project(":api"))
}
```

## Полезные конфигурации

### 1. Кодировка

```kotlin
tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

tasks.withType<Test> {
    systemProperty("file.encoding", "UTF-8")
}
```

### 3. Версия Java

```kotlin
java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}
```

### 4. Репортинг

```kotlin
tasks.test {
    testLogging {
        events("passed", "skipped", "failed", "standard_out", "standard_error")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showExceptions = true
        showCauses = true
        showStackTraces = true
    }
}
```

## Полезные команды

### Показать дерево проекта

```bash
./gradlew project
```

### Показать все свойства проекта

```bash
./gradlew properties
```

### Показать все задачи

```bash
./gradlew tasks --all
```

### Запустить модуль в многомодульном проекте

```bash
./gradlew :web:build
./gradlew :core:test
```

## Резюме

| Файл | Назначение |
|------|------------|
| **build.gradle.kts** | Основная конфигурация сборки |
| **settings.gradle.kts** | Настройки проекта и модулей |
| **gradle.properties** | Глобальные свойства и оптимизация |
| **gradlew** | Gradle Wrapper скрипт |
| **build/** | Результаты сборки |

**Запомнить:**
- `build.gradle.kts` — основной файл конфигурации
- `settings.gradle.kts` — для многомодульных проектов
- `gradle.properties` — для версий и оптимизации
- Всегда используйте Gradle Wrapper (`./gradlew`)
- Папка `build/` — для результатов сборки

---

**Конец урока 13!**
