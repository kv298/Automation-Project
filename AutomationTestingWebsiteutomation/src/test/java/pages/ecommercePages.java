package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import utils.ElementUtil;

public class ecommercePages {

    private WebDriver driver;
    private ElementUtil elementUtil;

    public ecommercePages(WebDriver driver) {
        this.driver = driver;
        elementUtil = new ElementUtil(driver);
    }

    // Login / Home
    private By loginLink = By.xpath("//a[contains(text(),'Signup / Login')]");
    private By emailTextBox = By.xpath("(//input[@name='email'])[1]");
    private By passwordTextBox = By.xpath("(//input[@name='password'])[1]");
    private By loginBtnInLoginPage = By.xpath("//button[@data-qa='login-button']");
    private By deleteAccountBtn = By.xpath("//a[contains(text(),'Delete Account')]");
    private By automationText = By.xpath("//span[text()='Automation']");
    private By categoryTextOnHomePage = By.xpath("//h2[text()='Category']");
    private By productButton = By.xpath("//a[contains(text(),'Products')]");

    // Product listing / search
    private By searchText = By.xpath("//input[@name='search']");
    private By searchTextBtn = By.xpath("//button[@id='submit_search']");
    private By searchTextHeader = By.xpath("//h2[text()='Searched Products']");
    private By viewProductBtn = By.xpath("(//a[text()='View Product'])[1]");

    // Product details page
    private By rupeeSymbol = By.xpath("//div[@class='product-information']//span[contains(text(),'Rs')]");
    private By addToCartBtn = By.xpath("//button[contains(@class,'cart')]");

    // Cart popup / cart page
    private By viewCartText = By.xpath("//p[contains(text(),'has been added to cart')]");
    private By viewCartBtn = By.xpath("//u[text()='View Cart']");
    private By crossbtn = By.xpath("(//i[@class='fa fa-times'])[1]");
    private By proceedToCheckOut = By.xpath("//a[contains(text(),'Proceed To Checkout')]");

    // Checkout / payment
    private By deliveryAddressText = By.xpath("//h3[contains(text(),'Your delivery address')]");
    private By placeOrderBtn = By.xpath("//a[contains(text(),'Place Order')]");
    private By nameOfCardField = By.xpath("//input[@name='name_on_card']");
    private By cardNoField = By.xpath("//input[@name='card_number']");
    private By cvvField = By.xpath("//input[@name='cvc']");
    private By expiryMonthField = By.xpath("//input[@name='expiry_month']");
    private By expiryYearField = By.xpath("//input[@name='expiry_year']");
    private By payBtn = By.xpath("//button[@id='submit']");
    private By congratulationMssg = By.xpath("//p[contains(text(),'Congratulations')]");

    public void clickloginButton() {
        elementUtil.click(loginLink);
    }

    public void enterEmail(String email) {
        elementUtil.type(emailTextBox, email);
    }

    public void enterPassword(String password) {
        elementUtil.type(passwordTextBox, password);
    }

    public void loginBtnInLoginPage() {
        elementUtil.click(loginBtnInLoginPage);
    }

    public boolean checkLoginSuccess() {
        return elementUtil.isDisplayed(deleteAccountBtn);
    }

    public void performValidationOnHomePage() {
        Assert.assertTrue(elementUtil.isDisplayed(automationText));
        Assert.assertTrue(elementUtil.isDisplayed(categoryTextOnHomePage));
    }

    public void clickProductBtn() {
        elementUtil.click(productButton);
    }

    public void performValidationOnProductListingPage() {
        elementUtil.type(searchText, "men");
        elementUtil.click(searchTextBtn);
        Assert.assertTrue(elementUtil.isDisplayed(searchTextHeader));
    }

    public void clickViewProductBtn() {
        elementUtil.click(viewProductBtn);
    }

    public void performValidationsOnPDP() {
        Assert.assertTrue(elementUtil.isDisplayed(rupeeSymbol));
    }

    public void addToCart() {
        elementUtil.click(addToCartBtn);
    }

    public void viewCartPop() {
        Assert.assertTrue(elementUtil.isDisplayed(viewCartText));
    }

    public void viewCart() {
        elementUtil.click(viewCartBtn);
    }

    public void validationOnCart() {
        Assert.assertTrue(elementUtil.isDisplayed(crossbtn));
    }

    public void clickOnProceedTo() {
        elementUtil.click(proceedToCheckOut);
    }

    public void performValidationCheckOutPage() {
        Assert.assertTrue(elementUtil.isDisplayed(deliveryAddressText));
    }

    public void clickOnPlaceOrderBtn() {
        elementUtil.click(placeOrderBtn);
    }

    public void enterPaymentDetails() {
        elementUtil.type(nameOfCardField, "Kv dhaygude");
        elementUtil.type(cardNoField, "1234567890");
        elementUtil.type(cvvField, "333");
        elementUtil.type(expiryMonthField, "09");
        elementUtil.type(expiryYearField, "2029");
    }

    public void userClicksOnConfirmBtn() {
        elementUtil.click(payBtn);
    }

    public void PerformValidationOnCongratulation() {
        Assert.assertTrue(elementUtil.isDisplayed(congratulationMssg));
    }
}