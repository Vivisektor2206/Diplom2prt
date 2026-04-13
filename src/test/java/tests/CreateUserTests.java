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
        User uniqueUser = UserData.getUniqueUser();
        authClient.register(uniqueUser).then().statusCode(SC_OK);

        authClient.register(uniqueUser)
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
}