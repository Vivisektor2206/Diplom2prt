package tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Test;

public class SimpleRestTest {
    @Test
    public void testRestAssuredImport() {
        Response response = RestAssured.get("https://httpbin.org/get");
        response.then().statusCode(200);
    }
}
