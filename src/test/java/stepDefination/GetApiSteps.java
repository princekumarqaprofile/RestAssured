package stepDefination;

import io.cucumber.java.en.*;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.equalTo;


public class GetApiSteps {

    private Response response;

    @Given("I set GET API endpoint")
    public void i_set_get_api_endpoint() {
    	RestAssured.baseURI="https://postman-echo.com";
    	response=given().when().get("/get");
        
    }

    @When("I send GET request")
    public void i_send_get_request() {
    	String res=response.asString();
    	System.out.println(res);
    	
        
    }

    @Then("I should receive status code {int}")
    public void i_should_receive_status_code(Integer statusCode) {
    	System.out.println("Testing ");
    	response.then().statusCode(200);
        
    }

    @Then("Response should contain url {string}")
    public void response_should_contain_url(String expectedUrl) {
    	response.then().body("url",org.hamcrest.Matchers.equalTo(expectedUrl));
       
    }

    @Then("Response should contain header {string} with value {string}")
    public void response_should_contain_header(String headerKey, String headerValue) {
    	response.then().body("headers." + headerKey, org.hamcrest.Matchers.equalTo(headerValue));
       
    }
}
