package com.example.allure;

import io.qameta.allure.AllureId;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Пример теста с использованием Allure аннотаций
 */
public class LoginTest {

    @Test
    @AllureId("12345")
    public void testSuccessfulLogin() {
        // Given
        String username = "testuser";
        String password = "password123";

        // When
        openLoginPage();
        enterCredentials(username, password);
        boolean isLoggedIn = clickLoginButton();

        // Then
        assertTrue(isLoggedIn, "Пользователь должен быть авторизован");
    }

    @Test
    @AllureId("12346")
    public void testLoginWithWrongPassword() {
        // Given
        String username = "testuser";
        String wrongPassword = "wrongpass";

        // When
        openLoginPage();
        enterCredentials(username, wrongPassword);
        boolean isLoggedIn = clickLoginButtonWithWrongPassword();

        // Then
        assertTrue(!isLoggedIn, "Авторизация должна завершиться ошибкой");
    }

    private void openLoginPage() {
        System.out.println("Открываем страницу логина");
    }

    private void enterCredentials(String username, String password) {
        System.out.println("Вводим логин: " + username);
    }

    private boolean clickLoginButton() {
        System.out.println("Кликаем кнопку входа");
        return true;
    }

    private boolean clickLoginButtonWithWrongPassword() {
        System.out.println("Кликаем кнопку входа с неверным паролем");
        return false;
    }
}
