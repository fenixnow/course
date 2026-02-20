import com.example.ApiClient;
import com.example.api.DefaultApi;
import com.example.model.Pet;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.response.Validatable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Примеры тестов с использованием сгенерированного API клиента.
 *
 * Обратите внимание: это примеры для демонстрации.
 * В реальных тестах нужно использовать mock-сервер или тестовое окружение.
 */
public class PetTestWithApiClient {

    private DefaultApi petsApi;

    @BeforeEach
    void setUp() {
        // Инициализация API клиента
        petsApi = ApiClient.api(
                ApiClient.Config.apiConfig().reqSpecSupplier(() ->
                        new RequestSpecBuilder()
                                .setBaseUri("https://petstore.example.com/v1"))
        )._default();
    }

    @Test
    void testGetPetById() {
        // Вызов метода через API клиент
        Pet pet = petsApi.getPetById()
                .idPath(1L)
                .execute(Validatable::then)
                .statusCode(200)
                .extract().as(Pet.class);

        // Проверки
        assertThat(pet).isNotNull();
        assertThat(pet.getId()).isEqualTo(1L);
        assertThat(pet.getName()).isNotBlank();
    }

    @Test
    void testCreatePet() {
        // Создаём DTO для запроса
        Pet newPet = new Pet();
        newPet.setId(999L);
        newPet.setName("Buddy");
        newPet.setTag("dog");

        // Создаём через API клиент
        Pet createdPet = petsApi.createPet()
                .body(newPet)
                .execute(Validatable::then)
                .statusCode(200)
                .extract().as(Pet.class);

        // Проверки
        assertThat(createdPet).isNotNull();
        assertThat(createdPet.getId()).isEqualTo(999L);
        assertThat(createdPet.getName()).isEqualTo("Buddy");
        assertThat(createdPet.getTag()).isEqualTo("dog");
    }
}
