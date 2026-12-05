package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderConfirmationPage;
import rahulshettyacademy.pageobjects.OrdersPage;
import rahulshettyacademy.pageobjects.ProductCatalogPage;

public class SubmitOrderTest extends BaseTest {
	String productName = "ZARA COAT 3";

	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		ProductCatalogPage productCatalog = landingPage.loginApplication(input.get("email"), input.get("password"));
		productCatalog.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalog.goToCartPage();
		Boolean match = cartPage.verifyProductAddedToCart(input.get("product"));
		Assert.assertTrue(match);
		cartPage.checkOutProduct();
		cartPage.selectCountryDropdown("India");
		OrderConfirmationPage orderConfirmation = cartPage.submitOrder();
		String confirmMessage = orderConfirmation.verifyOrderConfirmation();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
		String orderId = orderConfirmation.getOrderId();
		System.out.println(orderId);
	}

	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalogPage productCatalog = landingPage.loginApplication("miteshjani90@ymail.com", "Test@123");
		OrdersPage orderpage = productCatalog.goToOrdersPage();
		Assert.assertTrue(orderpage.verifyOrderDisplay(productName));
	}
	

	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonToMap(
				System.getProperty("user.dir") + "//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");

		return new Object[][] { { data.get(0) }, { data.get(1) } };
	}
	
	
//	@DataProvider
//	public Object[][] getData() throws IOException {
//		HashMap<String, String> map = new HashMap<String, String>();
//		map.put("email", "miteshjani90@ymail.com");
//		map.put("password", "Test@123");
//		map.put("product", "ZARA COAT 3");
//		
//		HashMap<String, String> map1 = new HashMap<String, String>();
//		map1.put("email", "janimitesh90@gmail.com");
//		map1.put("password", "Test@1234");
//		map1.put("product", "ADIDAS ORIGINAL");
//
//		return new Object[][] { { map }, { map1 } };
//	}

//	@DataProvider
//	public Object[][] getData() {
//		
//		return new Object[] [] {{"miteshjani90@ymail.com","Test@123","ZARA COAT 3"},{"janimitesh90@gmail.com","Test@1234","ADIDAS ORIGINAL"}};
//	}

}
