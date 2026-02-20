import com.example.model.Pet;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.containsString;

/**
 * Примеры тестов с использованием Rest-Assured и сгенерированных DTO.
 *
 * Обратите внимание: это примеры для демонстрации.
 * В реальных тестах нужно использовать mock-сервер или тестовое окружение.
 */
public class PetTestWithRestAssured {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "https://petstore.example.com";
        RestAssured.basePath = "/v1";
    }

    @Test
    void testGetAllPets() {
        // Rest-Assured запрос с десериализацией в DTO
        Pet[] pets = given()
            .when()
            .get("/pets")
            .then()
            .statusCode(200)
            .extract()
            .as(Pet[].class);  // Десериализация JSON в массив DTO

        // Проверки
        assertThat(pets)
            .isNotNull()
            .isNotEmpty();

        assertThat(pets[0].getId())
            .isPositive();

        assertThat(pets[0].getName())
            .isNotBlank();
    }

    @Test
    void testGetPetById() {
        Long petId = 1L;

        // Rest-Assured запрос с десериализацией в DTO
        Pet pet = given()
            .pathParam("id", petId)
            .when()
            .get("/pets/{id}")
            .then()
            .statusCode(200)
            .extract()
            .as(Pet.class);  // Десериализация JSON в DTO

        // Проверки
        assertThat(pet.getId()).isEqualTo(petId);
        assertThat(pet.getName()).isNotBlank();
    }

    @Test
    void testGetPetByIdWithHeaders() {
        Long petId = 1L;

        // Пример с заголовками
        Pet pet = given()
            .header("Accept", "application/json")
            .header("Authorization", "Bearer token")
            .pathParam("id", petId)
            .when()
            .get("/pets/{id}")
            .then()
            .statusCode(200)
            .header("Content-Type", containsString("application/json"))
            .extract()
            .as(Pet.class);

        assertThat(pet).isNotNull();
    }

    @Test
    void testCreatePet() {
        // Создаём DTO для запроса
        Pet newPet = new Pet();
        newPet.setId(999L);
        newPet.setName("Buddy");
        newPet.setTag("dog");

        // Отправляем DTO как JSON в теле запроса
        Pet createdPet = given()
            .contentType("application/json")
            .body(newPet)  // Rest-Assured сериализует DTO в JSON
            .when()
            .post("/pets")
            .then()
            .statusCode(201)
            .extract()
            .as(Pet.class);

        // Проверки
        assertThat(createdPet.getId()).isEqualTo(999L);
        assertThat(createdPet.getName()).isEqualTo("Buddy");
        assertThat(createdPet.getTag()).isEqualTo("dog");
    }
}
