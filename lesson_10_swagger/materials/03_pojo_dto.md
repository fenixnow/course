# POJO / DTO простыми словами

## Базовые понятия

### POJO — Plain Old Java Object
**Простой старый Java-объект** — обычный Java класс без специальных требований.

**Характеристики POJO:**
- Не наследуется от специальных классов
- Не реализует специальные интерфейсы
- Не использует аннотации (минимум)
- Простые поля + getters/setters

### DTO — Data Transfer Object
**Объект передачи данных** — контейнер для передачи данных между слоями приложения.

**Для чего нужен DTO:**
- Передача данных по сети (API запросы/ответы)
- Изоляция бизнес-логики от данных
- Скрытие внутренней структуры БД

## В чём разница?

### POJO — это **концепция**
```
POJO = "обычный класс" без усложнений
```

**Пример POJO:**
```java
public class User {
    private Long id;
    private String name;

    public User() {}

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
```

### DTO — это **назначение**
```
DTO = "класс для передачи данных"
```

**Пример DTO:**
```java
public class UserDto {
    @JsonProperty("user_id")      // Как в JSON
    private Long userId;

    @JsonProperty("full_name")
    private String fullName;

    // Getters/Setters
}
```

## Важный момент

**DTO — это всегда POJO** (обычно), но не всегда POJO — это DTO!

```
DTO ⊂ POJO

Все DTO — это POJO (обычные классы)
Но не все POJO — это DTO (могут быть Entity, Value Object, etc.)
```

## Аналогия из жизни

### POJO — это коробка
```
□ Любая коробка для хранения вещей
□ Не имеет специальных требований
□ Просто хранит содержимое
```

### DTO — это почтовая посылка
```
□ Коробка с конкретным назначением
□ Для отправки другому человеку
□ Стандартизированная форма
□ Содержимое понятно получателю
```

## Типы классов в автотестах

### 1. **DTO** — для API запросов/ответов
```java
// Для отправки на сервер
public class CreateUserRequest {
    private String name;
    private String email;
}

// Для получения от сервера
public class UserResponse {
    private Long id;
    private String name;
    private String email;
}
```

### 2. **Entity** — для базы данных
```java
@Entity
@Table(name = "users")
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "full_name")
    private String name;
}
```

### 3. **Domain Model** — бизнес-логика
```java
public class User {
    private final Long id;
    private final String name;

    public User(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public boolean isValid() {
        return name != null && !name.isEmpty();
    }
}
```

## Почему важно понимать разницу?

### В автотестах

**❌ Плохо — смешивать слои:**
```java
// Используем Entity для API запросов
UserEntity entity = new UserEntity();
entity.setName("Test");
api.sendRequest(entity); // Не нужен @Id и другие аннотации БД
```

**✅ Хорошо — разделение:**
```java
// Отдельный DTO для API
UserDto dto = new UserDto();
dto.setName("Test");
api.sendRequest(dto);

// Отдельный Entity для БД
UserEntity entity = new UserEntity();
entity.setName("Test");
database.save(entity);
```

## Связь с Swagger/OpenAPI

### Как Swagger генерирует DTO

**Из схемы:**
```yaml
User:
  type: object
  properties:
    user_id:
      type: integer
    user_name:
      type: string
```

**Генерируется DTO:**
```java
public class User {
    @JsonProperty("user_id")
    private Integer userId;

    @JsonProperty("user_name")
    private String userName;

    // Это DTO — для API коммуникации
    // Это POJO — обычный класс без магии
}
```

## Lombok — упрощение POJO/DTO

### Без Lombok
```java
public class UserDto {
    private Long id;
    private String name;

    public UserDto() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}
```

### С Lombok
```java
@Data // Генерирует getters, setters, toString, equals, hashCode
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Long id;
    private String name;
}
```

## Запомнить

| Понятие | Смысл | Использование |
|---------|-------|---------------|
| **POJO** | Обычный Java класс | Любой класс без усложнений |
| **DTO** | Объект для передачи данных | API запросы/ответы |
| **Entity** | Объект БД | Работа с базой данных |
| **Model** | Бизнес-модель | Бизнес-логика |
