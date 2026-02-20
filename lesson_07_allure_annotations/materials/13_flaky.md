# @Flaky — Нестабильные тесты

## 📋 Описание

`@Flaky` — это аннотация, которая помечает тест как **нестабильный** (flaky). Нестабильный тест — это тест, который может проходить иногда, но не всегда. Результат такого теста непредсказуем и может отличаться при разных запусках без изменения кода.

## 🎯 Когда тест считается нестабильным

Тест является flaky, если:

- ✅ **Проходит иногда, падает иногда** — без изменения кода
- ✅ **Зависит от случайных факторов** — timing, race conditions, случайные данные
- ✅ **Ведёт себя по-разному в разных окружениях** — локально проходит, в CI падает
- ✅ **Вы знаете о проблеме, но ещё не исправили её**

## 💡 Базовое использование

### Стабильный тест (не flaky)

```java
@Test
@DisplayName("Стабильный тест")
void stableTest() {
    // Этот тест проходит всегда при каждом запуске
    // Он НЕ должен быть помечен как @Flaky
    assertTrue(true);
}
```

![Стабильный тест — проходит всегда](screenshots/13_flaky/01-stable-test.png)

### Нестабильный тест (Flaky)

```java
@Test
@Flaky
@DisplayName("Нестабильный тест")
void unstableTest() {
    // Тест иногда проходит, иногда падает
    // Помечен @Flaky, чтобы указать на нестабильность
}
```

## 🔍 Реальные примеры нестабильных тестов

### Пример 1: Случайные данные (Random)

```java
@Test
@Flaky
@DisplayName("Нестабильный тест с случайностью")
void unstableTestWithRandom() {
    Random random = new Random();
    double value = random.nextDouble();

    // Тест проходит только в 50% случаев
    assertTrue(value < 0.5, "Тест упал, случайное значение: " + value);
}
```

**Почему этот тест нестабилен:** Использует Random, поэтому результат непредсказуем. При разных запусках будет разное значение.

---

### Пример 2: Зависимость от тайминга

```java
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
```

**Почему этот тест нестабилен:** На быстрых машинах проходит, на медленных — падает. Зависит от нагрузки на систему.

---

### Пример 3: Зависимость от времени запуска

```java
@Test
@Flaky
@DisplayName("Нестабильный тест с условием по времени")
void unstableTestWithTimeCondition() {
    int second = java.time.LocalTime.now().getSecond();

    // Тест проходит только в первую половину минуты (0-29 секунд)
    assertTrue(second < 30, "Тест упал, текущая секунда: " + second);
}
```

**Почему этот тест нестабилен:** Результат зависит от момента запуска. Если запустить в 10 секунд — пройдёт, в 45 секунд — упадёт.

---

### Пример 4: Race condition

```java
@Test
@Flaky
@DisplayName("Нестабильный тест с параллелизмом")
void unstableTestWithRaceCondition() {
    SharedResource resource = new SharedResource();

    Thread thread1 = new Thread(resource::access);
    Thread thread2 = new Thread(resource::access);

    thread1.start();
    thread2.start();

    thread1.join();
    thread2.join();

    // Может упасть из-за race condition
    assertTrue(resource.getAccessCount() == 2,
        "Race condition detected");
}
```

**Почему этот тест нестабилен:** Общий ресурс без синхронизации. При параллельном выполнении может быть race condition.

## ⚠️ Важное предупреждение

**@Flaky — это временное решение, а не постоянное состояние!**

Цель пометки @Flaky:
- ✅ Показать, что вы знаете о проблеме
- ✅ Отслеживать нестабильные тесты в отчётах
- ✅ Приоритизировать исправление таких тестов

**Но НЕ использовать @Flaky чтобы:**
- ❌ Скрыть плохо написанные тесты
- ❌ Избежать исправления реальных проблем
- ❌ Сделать так, чтобы тесты "просто проходили"

## 📊 Как Allure отображает Flaky тесты

### Индикатор нестабильности

В отчёте Allure тесты с @Flaky помечаются специальным индикатором, показывающим, что тест нестабилен.

### История запусков

Allure отслеживает историю запусков и показывает стабильность теста:
- Если тест периодически падает и проходит — он flaky
- В отчёте видна статистика: "Стабильность: 45% (9 из 20 запусков упали)"

![Нестабильный тест — упал](screenshots/13_flaky/02-unstable-test-failed.png)

![Нестабильный тест — прошёл](screenshots/13_flaky/03-unstable-test-passed.png)

## 🎯 Как исправить нестабильный тест

### 1. Убрать случайность

```java
// ❌ Плохо: случайные данные
Random random = new Random();
int value = random.nextInt(100);

// ✅ Хорошо: фиксированный seed
Random random = new Random(12345);
int value = random.nextInt(100);
```

### 2. Добавить ожидания

```java
// ❌ Плохо: нет явного ожидания
element.click();

// ✅ Хорошо: явное ожидание
WebDriverWait wait = new WebDriverWait(driver, 10);
wait.until(ExpectedConditions.elementToBeClickable(element));
element.click();
```

### 3. Избежать зависимости от времени

```java
// ❌ Плохо: зависит от текущего времени
int second = LocalTime.now().getSecond();
assertTrue(second < 30);

// ✅ Хорошо: использовать фиксированное время
LocalTime fixedTime = LocalTime.of(10, 15);
assertTrue(fixedTime.getSecond() < 30);
```

### 4. Использовать синхронизацию

```java
// ❌ Плохо: race condition
thread1.start();
thread2.start();

// ✅ Хорошо: синхронизация или последовательный запуск
thread1.start();
thread1.join();
thread2.start();
thread2.join();
```

## 💡 Заключение

**@Flaky** — это инструмент для отслеживания проблемных тестов, а не способ их "спрятать".

Правильное использование:
1. Пометьте тест как @Flaky если он нестабилен
2. Создайте задачу на исправление
3. Исправьте тест
4. Уберите @Flaky когда тест станет стабильным

**Цель:** Сделать все тесты стабильными и убрать все аннотации @Flaky!

## 📚 Полный пример

Примеры кода вы можете найти в файле:
`examples/src/test/java/vkusvill/allure/basics/FlakyAnnotationTest.java`

## 📖 Полезные ссылки

- [Allure JUnit 5 - Flaky](https://allurereport.org/docs/junit5-reference/#flaky)
- [Flaky Tests Management](https://allurereport.org/docs/flaky-tests/)
- [Test Stability Best Practices](https://martinfowler.com/articles/nonDeterminism.html)
