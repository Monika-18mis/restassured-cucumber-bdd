package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import utils.ConfigReader;

import java.util.HashMap;
import java.util.Map;

public class AuthSteps {
    private static String token;
    private Response response;

    @Given("User has valid credentials")
    public void user_has_valid_credentials() {
        RestAssured.baseURI = ConfigReader.getProperty("base.url");
    }

    @When("User sends login request")
    public void user_sends_login_request() {
        Map<String, String> body = new HashMap<>();
        body.put("username", ConfigReader.getProperty("username"));
        body.put("password", ConfigReader.getProperty("password"));

        response = RestAssured
                .given()
                .contentType("application/json")
                .body(body)
                .post("/auth/login");

        token = response.jsonPath().getString("token");
    }

    @Then("Authentication token should be generated")
    public void authentication_token_should_be_generated() {
        Assertions.assertNotNull(token, "Token should not be null!");
    }

    public static String getToken() {
        return token;
    }
}
