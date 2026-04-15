package tests;

import api.clients.AuthClient;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Test;
import utils.UserData;
import model.User;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Тесты создания пользователя")
public class CreateUserTests {

    private final AuthClient authClient = new AuthClient();
    private User createdUser;

    @Test
    @DisplayName("Создание уникального пользователя")
    @Description("Успешное создание нового пользователя с корректными данными")
    public void canCreateUniqueUser() {
        createdUser = UserData.getUniqueUser();

        authClient.register(createdUser)
                .then()
                .statusCode(SC_CREATED)
                .body("success", equalTo(true))
                .body("user.email", equalTo(createdUser.email))
                .body("user.name", equalTo(createdUser.name));
    }

    @Test
    @DisplayName("Попытка создать существующего пользователя")
    @Description("Нельзя создать пользователя с уже существующим email")
    public void cantCreateExistingUser() {
        // Создаём уникального пользователя
        createdUser = UserData.getUniqueUser();
        authClient.register(createdUser).then().statusCode(SC_OK);

        // Пытаемся создать того же пользователя повторно
        authClient.register(createdUser)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без email")
    @Description("Нельзя создать пользователя, если не заполнен email")
    public void cantCreateUserWithoutEmail() {
        User userWithoutEmail = UserData.getUserWithoutEmail();
        authClient.register(userWithoutEmail)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без password")
    @Description("Нельзя создать пользователя, если не заполнен password")
    public void cantCreateUserWithoutPassword() {
        User userWithoutPassword = UserData.getUserWithoutPassword();
        authClient.register(userWithoutPassword)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }

    @Test
    @DisplayName("Создание пользователя без name")
    @Description("Нельзя создать пользователя, если не заполнено name")
    public void cantCreateUserWithoutName() {
        User userWithoutName = UserData.getUserWithoutName();
        authClient.register(userWithoutName)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }


    @After
    public void cleanup() {
        if (createdUser != null && createdUser.email != null) {
            authClient.deleteUser(createdUser.email);
        }
    }
}
