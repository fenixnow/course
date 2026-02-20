package vkusvill.allure.basics;

import io.qameta.allure.Flaky;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Урок 13: @Flaky — Нестабильные тесты
 *
 * @Flaky помечает тест как нестабильный (flaky).
 * Нестабильный тест — это тест, который может проходить иногда, но не всегда.
 *
 * Когда использовать @Flaky:
 * - Тест периодически падает без изменения кода
 * - Тест зависит от случайных факторов (тайминги, race conditions)
 * - Тест ведёт себя по-разному в разных окружениях
 * - Вы знаете о проблеме, но ещё не исправили её
 *
 * Важно: @Flaky — это временное решение. Цель — исправить тест, а не оставить его помеченным навсегда.
 *
 * Документация:
 * @see <a href="https://allurereport.org/docs/junit5-reference/#flaky">Allure JUnit 5 - Flaky</a>
 */
@DisplayName("Урок 13: Аннотация @Flaky")
public class FlakyAnnotationTest {

    /**
     * Пример 1: Стабильный тест (не flaky)
     *
     * Этот тест проходит всегда при каждом запуске.
     * Он НЕ должен быть помечен как @Flaky.
     */
    @Test
    @DisplayName("Стабильный тест")
    void stableTest() {
        // Стабильный тест всегда проходит
        assertTrue(true);
    }

    /**
     * Пример 2: Нестабильный тест с случайностью (Flaky)
     *
     * Этот тест использует Random, поэтому иногда проходит, иногда падает.
     * Тест помечен @Flaky, чтобы указать на его нестабильность.
     *
     * При запуске этого теста несколько раз:
     * - Примерно 50% запусков пройдут (когда random < 0.5)
     * - Примерно 50% запусков упадут (когда random >= 0.5)
     */
    @Test
    @Flaky
    @DisplayName("Нестабильный тест с случайностью")
    void unstableTestWithRandom() {
        Random random = new Random();
        double value = random.nextDouble();

        // Тест проходит только в 50% случаев
        assertTrue(value < 0.5, "Тест упал, случайное значение: " + value);
    }

    /**
     * Пример 3: Нестабильный тест с таймингом (Flaky)
     *
     * Этот тест зависит от времени выполнения.
     * На быстрых машинах проходит, на медленных — может упасть.
     */
    @Test
    @Flaky
    @DisplayName("Нестабильный тест с таймингом")
    void unstableTestWithTiming() {
        long startTime = System.currentTimeMillis();

        // Имитация быстродействия
        for (int i = 0; i < 1000; i++) {
            Math.sqrt(i);
        }

        long duration = System.currentTimeMillis() - startTime;

        // Тест проходит только если выполняется быстро (< 5ms)
        assertTrue(duration < 5, "Тест выполнялся слишком долго: " + duration + "ms");
    }

    /**
     * Пример 4: Нестабильный тест с условием (Flaky)
     *
     * Этот тест использует текущее время, поэтому результат зависит от момента запуска.
     */
    @Test
    @Flaky
    @DisplayName("Нестабильный тест с условием по времени")
    void unstableTestWithTimeCondition() {
        int second = java.time.LocalTime.now().getSecond();

        // Тест проходит только в первую половину минуты (0-29 секунд)
        assertTrue(second < 30, "Тест упал, текущая секунда: " + second);
    }

    /**
     * Пример 5: Нестабильный тест с параллелизмом (Flaky)
     *
     * Этот тест может падать при параллельном запуске с другими тестами.
     * При последовательном запуске проходит стабильно.
     */
    @Test
    @Flaky
    @DisplayName("Нестабильный тест с параллелизмом")
    void unstableTestWithRaceCondition() {
        // Имитация race condition
        SharedResource resource = new SharedResource();

        Thread thread1 = new Thread(resource::access);
        Thread thread2 = new Thread(resource::access);

        thread1.start();
        thread2.start();

        try {
            thread1.join();
            thread2.join();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // Может упасть из-за race condition
        assertTrue(resource.getAccessCount() == 2,
            "Race condition detected, access count: " + resource.getAccessCount());
    }

    /**
     * Вспомогательный класс для демонстрации race condition
     */
    private static class SharedResource {
        private int accessCount = 0;

        public void access() {
            accessCount++;
        }

        public int getAccessCount() {
            return accessCount;
        }
    }
}
