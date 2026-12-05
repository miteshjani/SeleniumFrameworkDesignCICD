package rahulshettyacademy.stepDefinitions;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderConfirmationPage;
import rahulshettyacademy.pageobjects.ProductCatalogPage;

public class StepDefinitionImpl extends BaseTest {
	public LandingPage landingPage;
	public ProductCatalogPage productCatalog;
	public CartPage cartPage;
	public OrderConfirmationPage orderConfirmation;
	@Given("I landed on Ecommerce Page")
	public void I_landed_on_Ecommerce_Page() throws IOException {
		landingPage =launchApplication();
	}
	@Given("^Logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String userName,String password) {
		 productCatalog = landingPage.loginApplication(userName, password);
	}
	
//	@When("^Logged in with username (.+) and password (.+)$")
//	public void logged_in_uname_and_password(String userName,String password) {
//		 productCatalog = landingPage.loginApplication(userName, password);
//	}
	
	
	@When("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException {
		productCatalog.addProductToCart(productName);
		
	}
	
	@When("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName) {
		cartPage = productCatalog.goToCartPage();
		Boolean match = cartPage.verifyProductAddedToCart(productName);
		Assert.assertTrue(match);
		cartPage.checkOutProduct();
		cartPage.selectCountryDropdown("India");
		 orderConfirmation = cartPage.submitOrder();
	}
	
	@Then("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string) {
		String confirmMessage = orderConfirmation.verifyOrderConfirmation();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		String orderId = orderConfirmation.getOrderId();
		System.out.println(orderId);
	}
	
	@Then("{string} message is displayed")
	public void message_displayed(String string) {
		Assert.assertEquals(string, landingPage.getErrorMessage());
		driver.quit();
	}
	
}
