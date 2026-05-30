package rahulshettyacademy.stepDefinitions;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.CheckOutPage;
import rahulshettyacademy.pageobjects.ConfirmationPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.ProductCatalogue;

public class StepDefinitionImp extends BaseTest {
	
	public LandingPage landingPage;
	public ProductCatalogue productCatalogue;
	public CartPage cartPage;
	public ConfirmationPage ConfirmationPage;
	
	
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException {
		landingPage=launchApplication();
	}
	//logged in with the username<name> and password<password>
	@Given("^logged in with the username(.+) and password(.+)$")
	public void logged_in_with_the_username_and_password(String username,String password) {
		productCatalogue=landingPage.loginApplication(username,password);
		
	}
	
	@When("^i add product(.+) to cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		List<WebElement> products = productCatalogue.getProductList();
		productCatalogue.addProductToCart(productName);
	}

	@And("^checkout(.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) throws InterruptedException {
		cartPage = productCatalogue.goTocartPage();
		Boolean match = cartPage.verifyProductDisplay(productName);
		Assert.assertTrue(match);
		CheckOutPage checkOutPage = cartPage.goToCheckOut();
		checkOutPage.selectCountry("india");
		ConfirmationPage = checkOutPage.submitOrder();
	}
	
	@Then ("{string} message is displayed on confirmation page")
	public void message_is_displayed_on_confirmation_page(String message) {
		String confirmMessage = ConfirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(message));
		driver.close();
		System.out.println("done successfully");
	}
	
	//We can create this step definition file by using tidy gherkin to chrome and by
	//pasting the feature file we can obtain the step defintion file template
	
	//Then  
	
	@Then("{string} message is displayed")
	public void message_Is_Displayed(String message) {
		Assert.assertEquals(message, landingPage.getErrorMessage());
		driver.close();
	}
	
}
