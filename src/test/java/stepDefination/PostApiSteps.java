package stepDefination;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;

public class PostApiSteps {

    private Response response;

    @Given("I set POST API endpoint")
    public void i_set_post_api_endpoint() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @When("I send POST request with body")
    public void i_send_post_request_with_body(String requestBody) {
        response = given()
                        .header("Content-Type", "application/json")
                        .body(requestBody)
                        .when()
                        .post("/post");

        // Print full response in console
        System.out.println("===== POST Response =====");
        response.prettyPrint();
    }

    @Then("I should receive POST status code {int}")
    public void i_should_receive_post_status_code(Integer statusCode) {
        response.then().statusCode(statusCode);
    }

    @Then("Response from POST should contain url {string}")
    public void response_from_post_should_contain_url(String expectedUrl) {
        response.then().body("url", equalTo(expectedUrl));
    }

    @Then("Response from POST should contain json field {string} with value {string}")
    public void response_from_post_should_contain_json_field_with_value(String field, String value) {
        response.then().body("json." + field, equalTo(value));
    }

    @Then("Response from POST should contain header {string} with value {string}")
    public void response_from_post_should_contain_header_with_value(String headerKey, String headerValue) {
        response.then().body("headers." + headerKey, equalTo(headerValue));
    }
}
