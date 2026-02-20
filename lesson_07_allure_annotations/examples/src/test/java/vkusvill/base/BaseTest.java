package vkusvill.base;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.RestAssured;
import io.restassured.filter.log.LogDetail;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import org.junit.jupiter.api.BeforeAll;

import static io.restassured.config.RestAssuredConfig.newConfig;
import static io.restassured.config.LogConfig.logConfig;

/**
 * Базовый класс для всех API тестов.
 * Содержит общую конфигурацию REST Assured и логирование.
 */
public abstract class BaseTest {

    @BeforeAll
    public static void setup() {
        // Базовая конфигурация REST Assured
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        RestAssured.basePath = "";
        
        // Включаем логирование при ошибках
        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        
        // Добавляем фильтры
        RestAssured.filters(
            new AllureRestAssured(),  // Интеграция с Allure отчетами
            new RequestLoggingFilter(LogDetail.ALL),  // Логирование запросов
            new ResponseLoggingFilter(LogDetail.ALL)  // Логирование ответов
        );
        
        // Настройка конфигурации
        RestAssured.config = newConfig()
            .logConfig(logConfig()
                .enableLoggingOfRequestAndResponseIfValidationFails()
            );
    }
}
