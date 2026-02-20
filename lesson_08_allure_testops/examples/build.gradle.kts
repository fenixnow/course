plugins {
    java
}

group = "com.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // JUnit 5 (последняя версия)
    testImplementation("org.junit.jupiter:junit-jupiter:5.14.2")

    // Allure JUnit 5 integration
    testImplementation("io.qameta.allure:allure-junit5:2.31.0")
}

tasks.test {
    useJUnitPlatform()
    maxParallelForks = 1
}
