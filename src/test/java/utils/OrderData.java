package utils;

import io.qameta.allure.Step;
import model.Order;

import java.util.Arrays;
import java.util.List;

public class OrderData {
    // Валидные ID ингредиентов
    private static final List<String> VALID_INGREDIENTS = Arrays.asList(
            "60d3b41abdacab0026a733c6",
            "609646e4dc916e00276b2870"
    );

    // Невалидный ID ингредиента
    private static final String INVALID_INGREDIENT = "invalid_hash";

    @Step("Создание заказа с валидными ингредиентами")
    public static Order getOrderWithIngredients() {
        return new Order(VALID_INGREDIENTS);
    }

    @Step("Создание пустого заказа")
    public static Order getEmptyOrder() {
        return new Order(null);
    }

    @Step("Создание заказа с невалидными ингредиентами")
    public static Order getOrderWithInvalidIngredients() {
        return new Order(Arrays.asList(INVALID_INGREDIENT));
    }
}
