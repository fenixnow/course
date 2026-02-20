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

    // Аннотация
    testImplementation("jakarta.annotation:jakarta.annotation-api:2.1.1")
}

// Конфигурация OpenAPI Generator
openApiGenerate {
    generatorName.set("java")
    inputSpec.set("$rootDir/src/test/resources/openapi.yaml")
    outputDir.set("$buildDir/generated")
    modelPackage.set("com.example.model")
    apiPackage.set("com.example.api")
    library.set("rest-assured")
    additionalProperties.set(mapOf(
        "dateLibrary" to "java17",
        "serializationLibrary" to "jackson",
        "useJakartaEe" to "true"
    ))

    // Генерируем модели и API
    generateApiTests.set(false)
    generateModelTests.set(false)
    generateModelDocumentation.set(true)

    // игнорируем файлы для генерации
    ignoreFileOverride.set(".openapi-generator-java-sources.ignore")
}

tasks.test {
    useJUnitPlatform()
}

tasks.compileJava {
    dependsOn("openApiGenerate")
}
