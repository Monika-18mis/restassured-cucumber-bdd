package stepdefinitions;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.HashMap;
import java.util.Map;

public class UserSteps {
    private Response response;

    @Given("Authentication token is available")
    public void authentication_token_is_available() {
        Assertions.assertNotNull(AuthSteps.getToken(), "Auth token is missing!");
    }

    @When("User sends request to create a new user")
    public void user_sends_request_to_create_a_new_user() {
        Map<String, String> body = new HashMap<>();
        body.put("name", "John Doe");
        body.put("email", "john.doe@test.com");
        body.put("password", "pass123");

        response = RestAssured
                .given()
                .header("Authorization", "Bearer " + AuthSteps.getToken())
                .contentType("application/json")
                .body(body)
                .post("/users");
    }

    @Then("Response status code should be {int}")
    public void response_status_code_should_be(int expectedStatus) {
        Assertions.assertEquals(expectedStatus, response.getStatusCode());
    }
}
