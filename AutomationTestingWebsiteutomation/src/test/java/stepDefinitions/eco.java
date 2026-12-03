package stepDefinitions;

import configs.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.ecommercePages;

import static utils.Constants.AUTOMATION_EXERCISE;

public class eco {

    WebDriver driver = DriverFactory.getDriver();
    ecommercePages ecommercePages =  new ecommercePages(driver);


    @Given("I am is on landing page")
    public   void i_am_is_on_landing_page() {

        Assert.assertTrue(driver.getTitle().contains(AUTOMATION_EXERCISE));
    }

    @Then("user clicks on login button")
    public void user_clicks_on_login_button() {

        ecommercePages.clickloginButton();
    }

    @Then("user enter login and password")
    public void user_enter_login_and_password() {
     ecommercePages.enterEmail("ksacker0@gmail.com");
     ecommercePages.enterPassword("#955211Kv");
    }

    @Then("user clicks login")
    public void user_clicks_login() {
     ecommercePages.loginBtnInLoginPage();
    }

    @Then("user validate  if login success")
    public void user_validate_if_login_success() {
        Assert.assertTrue(ecommercePages.checkLoginSuccess());

    }
    @Then("user performs validation on home page")
    public void user_performs_validation_on_home_page() {
        ecommercePages.performValidationOnHomePage();

    }
    @When("user clicks on products")
    public void user_clicks_on_products() {
        ecommercePages.clickProductBtn();

    }
    @Then("user performs the validation on product listing page")
    public void user_performs_the_validation_on_product_listing_page() {
        ecommercePages.performValidationOnProductListingPage();
    }
    @Then("user clicks on View product")
    public void user_clicks_on_view_product() {
        ecommercePages.clickViewProductBtn();
    }

    @Then("user perform validation on product description page")
    public void user_perform_validation_on_product_description_page() {
      ecommercePages.performValidationsOnPDP();
    }
    @Then("user clicks add to cart")
    public void user_clicks_add_to_cart() {
        ecommercePages.addToCart();
    }
    @Then("user will validate the pop up")
    public void user_will_validate_the_pop_up() {
       ecommercePages.viewCartPop();
    }
    @When("user Clicks on view cart")
    public void user_clicks_on_view_cart() {
        ecommercePages.viewCart();

    }
    @Then("user performs validation on cart page")
    public void user_performs_validation_on_cart_page() {
      ecommercePages.validationOnCart();
    }
    @When("user clicks on Proceed to checkout")
    public void user_clicks_on_proceed_to_checkout() {
   ecommercePages.clickOnProceedTo();
    }
    @Then("user  perform on validation on checkout page")
    public void user_perform_on_validation_on_checkout_page() {
   ecommercePages.performValidationCheckOutPage();
    }
    @When("user clicks on place order button")
    public void user_clicks_on_place_order_button() {
   ecommercePages.clickOnPlaceOrderBtn();
    }
    @Then("user enter the payment details")
    public void user_enter_the_payment_details() {
   ecommercePages.enterPaymentDetails();
    }
    @Then("user clicks on pay  and confirm  button")
    public void user_clicks_on_pay_and_confirm_button() {
 ecommercePages.userClicksOnConfirmBtn();
    }
    @Then("user  perform validation on Congratulation page")
    public void user_perform_validation_on_congratulation_page() {
 ecommercePages.PerformValidationOnCongratulation();
    }

}
