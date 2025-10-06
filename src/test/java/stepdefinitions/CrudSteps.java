package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.equalTo;

public class CrudSteps {

    private Response response;

    @Given("I send a GET request to {string}")
    public void i_send_a_get_request(String endpoint) {
        response = RestAssured.given().get(endpoint);
    }

    @Given("I send a POST request to {string} with body:")
    public void i_send_a_post_request(String endpoint, String body) {
        response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body)
                .post(endpoint);
    }

    @Given("I send a PUT request to {string} with body:")
    public void i_send_a_put_request(String endpoint, String body) {
        response = RestAssured.given()
                .header("Content-Type", "application/json")
                .body(body)
                .put(endpoint);
    }

    @Given("I send a DELETE request to {string}")
    public void i_send_a_delete_request(String endpoint) {
        response = RestAssured.given().delete(endpoint);
    }

    @Then("the response status code should be {int}")
    public void the_response_status_code_should_be(Integer statusCode) {
        assertThat(response.getStatusCode(), equalTo(statusCode));
    }
}
