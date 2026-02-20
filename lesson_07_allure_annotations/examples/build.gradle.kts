plugins {
    id("java")
    id("io.qameta.allure") version "3.0.1"
}

group = "vkusvill"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 5
    testImplementation(platform("org.junit:junit-bom:5.10.3"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")

    // REST Assured
    testImplementation("io.rest-assured:rest-assured:5.5.7")
    
    // Allure
    testImplementation("io.qameta.allure:allure-junit5:2.31.0")
    testImplementation("io.qameta.allure:allure-rest-assured:2.31.0")
    
    // Hamcrest матчеры (для утверждений)
    testImplementation("org.hamcrest:hamcrest:2.2")
    
    // Lombok (для удобства работы с DTO)
    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
    testCompileOnly("org.projectlombok:lombok:1.18.34")
    testAnnotationProcessor("org.projectlombok:lombok:1.18.34")
    
    // JSON обработка
    testImplementation("com.google.code.gson:gson:2.11.0")
}

tasks.test {
    useJUnitPlatform()
    
    // Allure configuration
    systemProperty("allure.results.directory", "build/allure-results")
    
    // Параметры для REST Assured
    systemProperty("restassured.baseURI", "https://jsonplaceholder.typicode.com")
}

// Настройка Allure плагина
allure {
    version.set("2.31.0")
    adapter {
        aspectjWeaver.set(true)
        frameworks {
            junit5 {
                enabled.set(true)
                autoconfigureListeners.set(true)
            }
        }
    }
}