package vkusvill.allure.basics;

import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 9: @Step - Декомпозиция тестов на шаги
 *
 * @Step позволяет разбить тест на логические шаги для лучшей читаемости отчёта.
 *
 * Три способа создания шагов:
 * 1. **Annotated step** — метод с аннотацией @Step
 * 2. **Lambda step** — лямбда через Allure.step()
 * 3. **No-op step** — просто имя шага через Allure.step(name)
 *
 * Параметры в шагах:
 * - {0}, {1}, ... — индексы аргументов метода
 * - {name}, {email}, ... — имена параметров
 *
 * Вложенные шаги:
 * - Шаги могут быть вложенными (вызов @Step метода из другого @Step)
 * - Отображается в виде дерева в отчёте
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#test-steps">Allure JUnit 5 - Steps</a>
 */
@DisplayName("Урок 9: Аннотация @Step")
public class StepAnnotationTest {

    @Test
    @DisplayName("Базовый аннотированный шаг")
    void basicAnnotatedStep() {
        // Вызов метода с @Step автоматически создаст шаг в отчёте
        loginStep();
        assertTrue(true);
    }

    @Step("Когда я выполняю вход в систему")
    private void loginStep() {
        // Этот метод появится как шаг в отчёте
        assertTrue(true);
    }

    @Test
    @DisplayName("Шаги с параметрами")
    void stepWithParameters() {
        createUser("John Doe", "[email protected]");
        createUser("Jane Smith", "[email protected]");
        assertTrue(true);
    }

    @Step("Когда я создаю пользователя с именем {0} и email {1}")
    private void createUser(String name, String email) {
        // {0} и {1} будут заменены на значения аргументов
        assertTrue(true);
    }

    @Test
    @DisplayName("Вложенные шаги")
    void nestedSteps() {
        // Шаги могут вызывать другие шаги
        completeAuthentication();
        assertTrue(true);
    }

    @Step("Авторизация в системе")
    private void completeAuthentication() {
        openLoginPage();
        enterCredentials();
        submitForm();
    }

    @Step("Когда я открываю страницу входа")
    private void openLoginPage() {
        assertTrue(true);
    }

    @Step("И я ввожу учётные данные")
    private void enterCredentials() {
        enterUsername();
        enterPassword();
    }

    @Step("И я ввожу логин")
    private void enterUsername() {
        assertTrue(true);
    }

    @Step("И я ввожу пароль")
    private void enterPassword() {
        assertTrue(true);
    }

    @Step("И я нажимаю кнопку войти")
    private void submitForm() {
        assertTrue(true);
    }

    @Test
    @DisplayName("Lambda шаги")
    void lambdaSteps() {
        // Lambda-шаги через Allure.step()
        Allure.step("Дано приложение открыто", stepContext -> {
            // Код шага
            assertTrue(true);
        });

        Allure.step("Когда я выполняю действие", stepContext -> {
            // Код шага
            assertTrue(true);
        });

        Allure.step("Тогда я вижу результат", stepContext -> {
            // Код шага
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Lambda шаги без контекста")
    void lambdaStepsNoContext() {
        // Lambda без параметра StepContext
        Allure.step("Когда я выполняю простое действие", () -> {
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("No-op шаги")
    void noOpSteps() {
        // Просто добавление шага без действий
        Allure.step("Дано тест инициализирован");
        assertTrue(true);
        Allure.step("Тогда тест завершён");
    }

    @Test
    @DisplayName("Шаги с изменением имени")
    void stepWithDynamicName() {
        Allure.step("Когда я выполняю действие", stepContext -> {
            String status = "успешно";
            stepContext.name("Когда я выполняю действие " + status);
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с параметрами через StepContext")
    void stepWithParametersInContext() {
        Allure.step("Когда я создаю нового пользователя", stepContext -> {
            String username = "testuser";
            String email = "[email protected]";

            stepContext.parameter("username", username);
            stepContext.parameter("email", email);
            stepContext.parameter("role", "admin");

            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с возвратом значения (без stepContext)")
    void stepWithReturnValue() {
        String userId = Allure.step("Когда я создаю нового пользователя", () -> {
            // Симулируем создание пользователя и возвращаем ID
            return "user_" + System.currentTimeMillis();
        });

        // Используем возвращённое значение в следующем шаге
        Allure.step("Тогда я получаю данные пользователя", () -> {
            // Симулируем получение данных пользователя
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с возвратом значения (с stepContext)")
    void stepWithReturnValueWithContext() {
        String userId = Allure.step("Когда я создаю нового пользователя", stepContext -> {
            String name = "Ivan";
            String email = "[email protected]";

            stepContext.parameter("name", name);
            stepContext.parameter("email", email);

            // Симулируем создание пользователя и возвращаем ID
            String createdUserId = "user_" + System.currentTimeMillis();
            return createdUserId;
        });

        // Используем возвращённое значение в следующем шаге
        Allure.step("Тогда я получаю данные пользователя", stepContext -> {
            stepContext.parameter("userId", userId);
            // Симулируем получение данных пользователя
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с возвратом объекта")
    void stepWithObjectReturn() {
        User user = Allure.step("Когда я регистрирую пользователя", () -> {
            // Симулируем регистрацию и возвращаем объект User
            return new User("user_123", "testuser", "[email protected]");
        });

        Allure.step("Тогда пользователь авторизован", () -> {
            assertTrue(user.isActive());
        });
    }

    @Test
    @DisplayName("Шаги с возвратом коллекции")
    void stepWithCollectionReturn() {
        java.util.List<String> users = Allure.step("Когда я получаю список пользователей", () -> {
            // Симулируем получение списка пользователей
            return java.util.Arrays.asList("user1", "user2", "user3");
        });

        Allure.step("Тогда список не пуст", () -> {
            org.junit.jupiter.api.Assertions.assertFalse(users.isEmpty());
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с возвратом Optional")
    void stepWithOptionalReturn() {
        java.util.Optional<String> maybeUser = Allure.step("Когда я ищу пользователя по email", () -> {
            // Симулируем поиск пользователя
            return java.util.Optional.of("user_123");
        });

        Allure.step("Тогда пользователь найден", () -> {
            assertTrue(maybeUser.isPresent());
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Смешивание аннотированных и lambda шагов")
    void mixedSteps() {
        annotatedMethodStep();
        Allure.step("Когда я выполняю lambda действие", () -> {
            assertTrue(true);
        });
        Allure.step("И система возвращает результат");
        assertTrue(true);
    }

    @Step("Когда я выполняю аннотированный метод")
    private void annotatedMethodStep() {
        assertTrue(true);
    }

    @Test
    @DisplayName("Практический пример: тест API")
    void practicalApiTest() {
        // Реальный пример: декомпозиция API теста на шаги
        givenUserExists();
        whenUserRequestsProfile();
        thenProfileIsReturned();
    }

    @Step("Дано пользователь авторизован в системе")
    private void givenUserExists() {
        Allure.step("Когда я создаю пользователя через API", () -> {
            assertTrue(true);
        });
    }

    @Step("Когда я запрашиваю профиль пользователя")
    private void whenUserRequestsProfile() {
        Allure.step("И я отправляю GET запрос к /api/user/profile", () -> {
            assertTrue(true);
        });
    }

    @Step("Тогда система возвращает профиль пользователя")
    private void thenProfileIsReturned() {
        Allure.step("И система возвращает код статуса 200", () -> {
            assertTrue(true);
        });
        Allure.step("И ответ содержит корректный JSON", () -> {
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Шаги с исключениями")
    void stepsWithExceptions() {
        Allure.step("Когда я выполняю шаг 1", () -> {
            assertTrue(true);
        });

        Allure.step("И я выполняю шаг 2 с ошибкой", () -> {
            // Если шаг упадёт с исключением, он будет отмечен как failed
            assertTrue(true);
        });
    }

    @Test
    @DisplayName("Множественные уровни вложенности")
    void deepNesting() {
        Allure.step("Авторизация в системе", step1 -> {
            step1.parameter("param", "value");

            Allure.step("Когда я открываю форму входа", step2 -> {
                Allure.step("И я ввожу логин", step3 -> {
                    Allure.step("И я ввожу пароль", () -> {
                        assertTrue(true);
                    });
                });
            });
        });
    }

    // ========== Вспомогательные классы для примеров ==========

    /**
     * Простой класс User для демонстрации возврата объектов из шагов
     */
    static class User {
        private final String id;
        private final String username;
        private final String email;

        public User(String id, String username, String email) {
            this.id = id;
            this.username = username;
            this.email = email;
        }

        public String getId() {
            return id;
        }

        public String getUsername() {
            return username;
        }

        public String getEmail() {
            return email;
        }

        public boolean isActive() {
            return true; // Для примера всегда возвращаем true
        }
    }
}
