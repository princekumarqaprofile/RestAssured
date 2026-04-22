package stepDefination;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;


public class stepDefination1 {
	


@Given("user is on login page")
public void user_is_on_login_page() {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("Teting 1");
}

@When("user enters valid credentials")
public void user_enters_valid_credentials() {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("Teting 2");
}

@Then("user should be redirected to homepage")
public void user_should_be_redirected_to_homepage() {
    // Write code here that turns the phrase above into concrete actions
    System.out.println("Teting 3");
    }


	

}
