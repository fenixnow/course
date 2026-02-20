package vkusvill.api;

import io.qameta.allure.Step;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import vkusvill.models.Post;

import static io.restassured.RestAssured.given;

/**
 * API клиент для работы с постами (Posts).
 * Содержит методы для выполнения запросов к API постов.
 */
public class PostsApi {

    /**
     * Получить все посты.
     */
    @Step("Получить список всех постов")
    public Response getAllPosts() {
        return given()
            .when()
            .get("/posts");
    }

    /**
     * Получить пост по ID.
     */
    @Step("Получить пост с ID: {postId}")
    public Response getPostById(Long postId) {
        return given()
            .pathParam("id", postId)
            .when()
            .get("/posts/{id}");
    }

    /**
     * Получить посты по userId.
     */
    @Step("Получить посты пользователя с ID: {userId}")
    public Response getPostsByUserId(Long userId) {
        return given()
            .queryParam("userId", userId)
            .when()
            .get("/posts");
    }

    /**
     * Создать новый пост.
     */
    @Step("Создать новый пост с заголовком: {post.title}")
    public Response createPost(Post post) {
        return given()
            .contentType("application/json")
            .body(post)
            .when()
            .post("/posts");
    }

    /**
     * Обновить пост.
     */
    @Step("Обновить пост с ID: {postId}")
    public Response updatePost(Long postId, Post post) {
        return given()
            .pathParam("id", postId)
            .contentType("application/json")
            .body(post)
            .when()
            .put("/posts/{id}");
    }

    /**
     * Удалить пост.
     */
    @Step("Удалить пост с ID: {postId}")
    public Response deletePost(Long postId) {
        return given()
            .pathParam("id", postId)
            .when()
            .delete("/posts/{id}");
    }
}
