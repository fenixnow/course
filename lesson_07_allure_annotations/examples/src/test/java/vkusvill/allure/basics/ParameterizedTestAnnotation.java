package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Named;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.EnumSource;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 11: Параметризованные тесты
 *
 * Параметризованные тесты позволяют запускать один тест с разными наборами данных.
 *
 * Режимы отображения параметров (Parameter.Mode):
 * - DEFAULT — параметр отображается в таблице (по умолчанию)
 * - MASKED — параметр отображается, но значение скрыто (для паролей, токенов)
 * - HIDDEN — параметр не отображается в отчёте (но сохраняется в allure_results)
 *
 * Дополнительно:
 * - excluded=true — параметр исключается из сравнения при анализе истории
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#parametrized-tests">Allure JUnit 5 - Parameters</a>
 * @see <a href="https://allurereport.org/docs/guides/junit5-parametrization/">Guide - JUnit 5 Parametrization</a>
 * @see <a href="https://junit.org/junit5/docs/current/user-guide/#writing-tests-parameterized-tests">JUnit 5 Parameterized Tests</a>
 */
@DisplayName("Урок 11: Параметризованные тесты")
public class ParameterizedTestAnnotation {

    // ========== @ValueSource ==========

    @ParameterizedTest
    @DisplayName("Тест с @ValueSource (строки)")
    @ValueSource(strings = {"user1", "user2", "user3"})
    void valueSourceStrings(String username) {
        // Каждый запуск будет с разным username
        assertTrue(true);
    }

    @ParameterizedTest(name = "{displayName} [{index}] {arguments}")
    @DisplayName("Тест с именем параметра")
    @ValueSource(strings = {"value1", "value2", "value3"})
    void valueSourceWithName(String value) {
        // Плейсхолдеры в name:
        // {displayName} - значение из @DisplayName
        // {index} - номер итерации (0, 1, 2, ...)
        // {arguments} - все аргументы
        // {0}, {1} - конкретный аргумент по индексу
        assertTrue(true);
    }

    @ParameterizedTest
    @DisplayName("Тест с @ValueSource (числа)")
    @ValueSource(ints = {1, 2, 3, 5, 8, 13})
    void valueSourceInts(int number) {
        assertTrue(true);
    }

    // ========== @EnumSource ==========

    @ParameterizedTest
    @DisplayName("Тест с @EnumSource")
    @EnumSource(Role.class)
    void enumSource(Role role) {
        assertTrue(true);
    }

    @ParameterizedTest
    @DisplayName("Тест с @EnumSource (исключая)")
    @EnumSource(value = Role.class, names = {"ADMIN"}, mode = EnumSource.Mode.EXCLUDE)
    void enumSourceExclude(Role role) {
        // Запустится для всех ролей кроме ADMIN
        assertTrue(true);
    }

    // ========== @MethodSource ==========

    @ParameterizedTest
    @DisplayName("Тест с @MethodSource")
    @MethodSource("provideUsernames")
    void methodSource(String username) {
        assertTrue(true);
    }

    private static Stream<Arguments> provideUsernames() {
        return Stream.of(
            Arguments.of("user1"),
            Arguments.of("user2"),
            Arguments.of("user3")
        );
    }

    @ParameterizedTest(name = "Login: {0}")
    @DisplayName("Тест с именованными параметрами")
    @MethodSource("provideNamedUsers")
    void methodSourceWithNames(String username, String email) {
        assertTrue(true);
    }

    private static Stream<Arguments> provideNamedUsers() {
        return Stream.of(
            Arguments.of("user1", "[email protected]"),
            Arguments.of("user2", "[email protected]"),
            Arguments.of("user3", "[email protected]")
        );
    }

    // ========== @Param (Allure) ==========

    @Test
    @DisplayName("Динамические параметры через Allure.parameter()")
    void dynamicParametersDefault() {
        // Режим DEFAULT - параметр отображается в таблице
        Allure.parameter("username", "testuser");
        Allure.parameter("email", "[email protected]");
        Allure.parameter("role", "user");

        assertTrue(true);
    }

    @Test
    @DisplayName("Скрытые параметры (MASKED)")
    void dynamicParametersMasked() {
        // Режим MASKED - параметр отображается, но значение скрыто
        Allure.parameter("username", "testuser");
        Allure.parameter("password", "secret123", io.qameta.allure.model.Parameter.Mode.MASKED);
        Allure.parameter("api_key", "key_abc123", io.qameta.allure.model.Parameter.Mode.MASKED);

        assertTrue(true);
    }

    @Test
    @DisplayName("Скрытые параметры (HIDDEN)")
    void dynamicParametersHidden() {
        // Режим HIDDEN - параметр не отображается в отчёте
        Allure.parameter("username", "testuser");
        Allure.parameter("internal_id", "12345", io.qameta.allure.model.Parameter.Mode.HIDDEN);
        Allure.parameter("session_token", "abc-def-ghi", io.qameta.allure.model.Parameter.Mode.HIDDEN);

        assertTrue(true);
    }

    @Test
    @DisplayName("Параметры с исключением из истории")
    void dynamicParametersExcluded() {
        // excluded=true - параметр исключается из сравнения при анализе истории
        // Полезно для timestamp, UUID и других уникальных значений
        Allure.parameter("username", "testuser");
        Allure.parameter("timestamp", "1704067200000", true);
        Allure.parameter("request_id", "req-12345", true);

        assertTrue(true);
    }

    @Test
    @DisplayName("Комбинированные режимы параметров")
    void combinedParameterModes() {
        // Пример с разными режимами
        Allure.parameter("login", "testuser", io.qameta.allure.model.Parameter.Mode.DEFAULT);
        Allure.parameter("password", "secret", io.qameta.allure.model.Parameter.Mode.MASKED);
        Allure.parameter("session_id", "sess-abc", io.qameta.allure.model.Parameter.Mode.HIDDEN);
        Allure.parameter("timestamp", String.valueOf(System.currentTimeMillis()), true);

        assertTrue(true);
    }

    // ========== Практические примеры ==========

    @Test
    @DisplayName("Практический пример: API запрос с параметрами")
    void practicalApiRequest() {
        // Параметры API запроса
        Allure.parameter("endpoint", "/api/users");
        Allure.parameter("method", "GET");
        Allure.parameter("status_code", "200");
        Allure.parameter("response_time_ms", "150");

        assertTrue(true);
    }

    @Test
    @DisplayName("Практический пример: Тест с авторизацией")
    void practicalAuthTest() {
        // Открытые параметры
        Allure.parameter("username", "testuser");
        Allure.parameter("environment", "production");

        // Скрытые параметры
        Allure.parameter("password", "SecretPass123!", io.qameta.allure.model.Parameter.Mode.MASKED);
        Allure.parameter("api_token", "tok_abc123xyz", io.qameta.allure.model.Parameter.Mode.MASKED);

        // Исключённые из истории (уникальные значения)
        Allure.parameter("timestamp", String.valueOf(System.currentTimeMillis()), true);
        Allure.parameter("nonce", "nonce-" + System.nanoTime(), true);

        assertTrue(true);
    }

    @ParameterizedTest(name = "API: {0} HTTP {1}")
    @DisplayName("Практический пример: Параметризованный API тест")
    @MethodSource("provideApiEndpoints")
    void parameterizedApiTest(String endpoint, String method, int expectedStatus) {
        Allure.parameter("endpoint", endpoint);
        Allure.parameter("method", method);
        Allure.parameter("expected_status", String.valueOf(expectedStatus));

        assertTrue(true);
    }

    private static Stream<Arguments> provideApiEndpoints() {
        return Stream.of(
            Arguments.of("/api/users", "GET", 200),
            Arguments.of("/api/users", "POST", 201),
            Arguments.of("/api/users/1", "GET", 200),
            Arguments.of("/api/users/1", "DELETE", 204)
        );
    }

    // ========== Вспомогательные классы ==========

    enum Role {
        USER,
        MODERATOR,
        ADMIN
    }
}
