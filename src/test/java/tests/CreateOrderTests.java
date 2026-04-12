package tests;

import api.clients.OrderClient;
import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Test;
import tests.base.ApiBaseTest;
import utils.OrderData;
import model.Order;

import static org.apache.http.HttpStatus.*;
import static org.hamcrest.CoreMatchers.equalTo;
import static org.hamcrest.CoreMatchers.notNullValue;

@DisplayName("Тесты создания заказа")
public class CreateOrderTests extends ApiBaseTest {
    private OrderClient orderClient = new OrderClient();

    @Test
    @DisplayName("Создание заказа с авторизацией и ингредиентами")
    @Description("Успешное создание заказа с авторизованным пользователем и валидными ингредиентами")
    public void canCreateOrderWithAuthAndIngredients() {
        Order order = OrderData.getOrderWithIngredients();

        orderClient.createOrder(order, accessToken)
                .then()
                .statusCode(SC_CREATED)
                .body("success", equalTo(true))
                .body("order.number", notNullValue());
    }

    @Test
    @DisplayName("Создание заказа без авторизации")
    @Description("Нельзя создать заказ без авторизации")
    public void cantCreateOrderWithoutAuth() {
        Order order = OrderData.getOrderWithIngredients();

        orderClient.createOrderWithoutAuth(order)
                .then()
                .statusCode(SC_UNAUTHORIZED)
                .body("success", equalTo(false))
                .body("message", equalTo("You should be authorised"));
    }

    @Test
    @DisplayName("Создание заказа без ингредиентов")
    @Description("Нельзя создать заказ без ингредиентов")
    public void cantCreateOrderWithoutIngredients() {
        Order emptyOrder = OrderData.getEmptyOrder();

        orderClient.createOrder(emptyOrder, accessToken)
                .then()
                .statusCode(SC_BAD_REQUEST)
                .body("success", equalTo(false))
                .body("message", equalTo("Ingredient ids must be provided"));
    }

    @Test
    @DisplayName("Создание заказа с невалидными ингредиентами")
    @Description("Ошибка при создании заказа с невалидным хешем ингредиентов")
    public void cantCreateOrderWithInvalidIngredients() {
        Order invalidOrder = OrderData.getOrderWithInvalidIngredients();

        orderClient.createOrder(invalidOrder, accessToken)
                .then()
                .statusCode(SC_INTERNAL_SERVER_ERROR)
                .body("success", equalTo(false));
    }
}
