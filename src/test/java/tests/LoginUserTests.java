package tests;

import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import tests.base.ApiBaseTest;
import model.User;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;

@DisplayName("Тесты авторизации пользователя")
public class LoginUserTests extends ApiBaseTest {

    @Test
    @DisplayName("Успешная авторизация существующего пользователя")
    @Description("Пользователь может авторизоваться с корректными данными")
    public void canLoginExistingUser() {
        authClient.login(testUser)
                .then()
                .statusCode(SC_OK)
                .body("success", equalTo(true))
                .body("user.email", equalTo(testUser.email))
                .body("user.name", equalTo(testUser.name))
                .body("accessToken", equalTo(accessToken));
    }

    @Test
    @DisplayName("Неудачная авторизация с неверным email")
    @Description("Нельзя авторизоваться с неверным email")
    public void cantLoginWithWrongEmail() {
        User wrongUser = new User("wrong_" + testUser.email, testUser.password, testUser.name);
        authClient.login(wrongUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Неудачная авторизация с неверным паролем")
    @Description("Нельзя авторизоваться с неверным паролем")
    public void cantLoginWithWrongPassword() {
        User wrongUser = new User(testUser.email, "wrong_" + testUser.password, testUser.name);
        authClient.login(wrongUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Неудачная авторизация без email")
    @Description("Нельзя авторизоваться, если не заполнен email")
    public void cantLoginWithoutEmail() {
        User noEmailUser = new User(null, testUser.password, testUser.name);
        authClient.login(noEmailUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }

    @Test
    @DisplayName("Неудачная авторизация без пароля")
    @Description("Нельзя авторизоваться, если не заполнен пароль")
    public void cantLoginWithoutPassword() {
        User noPasswordUser = new User(testUser.email, null, testUser.name);
        authClient.login(noPasswordUser)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("email or password are incorrect"));
    }
}
