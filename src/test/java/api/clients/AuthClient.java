package api.clients;

import api.ApiClient;
import model.User;
import io.restassured.response.Response;


public class AuthClient extends ApiClient {
    private static final String REGISTER_ENDPOINT = "/api/auth/register";
    private static final String LOGIN_ENDPOINT = "/api/auth/login";

    public Response register(User user) {
        return post(REGISTER_ENDPOINT, user);
    }

    public Response login(User user) {
        return post(LOGIN_ENDPOINT, user);
    }
}
