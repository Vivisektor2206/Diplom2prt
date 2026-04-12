package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import tests.base.ApiBaseTest;
import utils.UserData;
import model.User;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Тесты создания пользователя")
public class CreateUserTests extends ApiBaseTest {

    @Test
    @DisplayName("Создание уникального пользователя")
    @Description("Успешное создание нового пользователя с корректными данными")
    public void canCreateUniqueUser() {
        User user = UserData.getUniqueUser();

        authClient.register(user)
                .then()
                .statusCode(SC_CREATED)
                .body("success", equalTo(true))
                .body("user.email", equalTo(user.email))
                .body("user.name", equalTo(user.name));
    }

    @Test
    @DisplayName("Попытка создать существующего пользователя")
    @Description("Нельзя создать пользователя с уже существующим email")
    public void cantCreateExistingUser() {
        // Сначала создаём пользователя
        authClient.register(testUser).then().statusCode(SC_CREATED);

        // Пытаемся создать того же пользователя снова
        authClient.register(testUser)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("User already exists"));
    }

    @Test
    @DisplayName("Создание пользователя без обязательных полей")
    @Description("Нельзя создать пользователя, если не заполнено одно из обязательных полей")
    public void cantCreateUserWithoutRequiredFields() {
        // Тест без email
        User userWithoutEmail = UserData.getUserWithoutEmail();
        authClient.register(userWithoutEmail)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));

        // Тест без password
        User userWithoutPassword = UserData.getUserWithoutPassword();
        authClient.register(userWithoutPassword)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));

        // Тест без name
        User userWithoutName = UserData.getUserWithoutName();
        authClient.register(userWithoutName)
                .then()
                .statusCode(SC_FORBIDDEN)
                .body("success", equalTo(false))
                .body("message", equalTo("Email, password and name are required fields"));
    }
}
