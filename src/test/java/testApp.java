import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class testApp {

    public testApp(){

        @Given("I am on the SauceDemo login page")
        public void i_am_on_the_sauce_demo_login_page() {
            // Write code here that turns the phrase above into concrete actions
        }

        @When("I login with username {string} and password {string}")
        public void i_login_with_username_and_password(String string, String string2) {
            // Write code here that turns the phrase above into concrete actions
        }

        @Then("I should be redirected to the Products page")
        public void i_should_be_redirected_to_the_products_page() {
            // Write code here that turns the phrase above into concrete actions
        }

        @Then("I should see an error message {string}")
        public void i_should_see_an_error_message(String string) {
            // Write code here that turns the phrase above into concrete actions
        }

        @Given("I am logged in with username {string} and password {string}")
        public void i_am_logged_in_with_username_and_password(String username, String password) {
            // Write code here that turns the phrase above into concrete actions
        }

        @When("I add {string} to the cart")
        public void i_add_to_the_cart(String item) {
            // Write code here that turns the phrase above into concrete actions
            System.out.println(item);
        }

        @Then("the cart badge should show {string}")
        public void the_cart_badge_should_show(String string) {
            // Write code here that turns the phrase above into concrete actions
        }

        @Then("the cart should contain {string}")
        public void the_cart_should_contain(String string) {
            // Write code here that turns the phrase above into concrete actions
        }

        @Given("I have {string} in the cart")
        public void i_have_in_the_cart(String string) {
            // Write code here that turns the phrase above into concrete actions
        }

        @When("I checkout with first name {string}, last name {string}, and postal code {string}")
        public void i_checkout_with_first_name_last_name_and_postal_code(String string, String string2, String string3) {
            // Write code here that turns the phrase above into concrete actions
        }

        @Then("I should see the order confirmation message {string}")
        public void i_should_see_the_order_confirmation_message(String string) {
            // Write code here that turns the phrase above into concrete actions
        }

   }




}
