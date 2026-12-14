package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.CartPage;
import rahulshettyacademy.pageobjects.LandingPage;
import rahulshettyacademy.pageobjects.OrderConfirmationPage;
import rahulshettyacademy.pageobjects.OrdersPage;
import rahulshettyacademy.pageobjects.ProductCatalogPage;

/**
 * Logs in with an existing account, places an order, and verifies the order history.
 * Test input is loaded from {@code src/test/java/rahulshettyacademy/data/PurchaseOrder.json}.
 */
public class SubmitOrderTest extends BaseTest {
	private String email;
	private String password;
	private String lastProductName;

	/**
	 * Logs in with the supplied existing account, places the requested product order,
	 * and verifies the confirmation. Each JSON entry must provide login credentials
	 * and a product.
	 *
	 * @param input account credentials and product name for this test scenario
	 * @throws IOException if the test data or related file operation fails
	 * @throws InterruptedException if an interrupt occurs during the Selenium flow
	 * Return type: {@code void}; this test verifies behavior through TestNG assertions.
	 */
	@Test(dataProvider = "getData", groups = { "Purchase" })
	public void submitOrder(HashMap<String, String> input) throws IOException, InterruptedException {

		// Keep the login details so the order-history check can use the same account.
		email = input.get("registerEmail");
		password = input.get("registerPassword");
		lastProductName = input.get("product");

		// Start at the login page, then complete the purchase.
		ProductCatalogPage productCatalog = landingPage.loginApplication(email, password);
		productCatalog.addProductToCart(input.get("product"));
		CartPage cartPage = productCatalog.goToCartPage();
		Assert.assertTrue(cartPage.verifyProductAddedToCart(input.get("product")),
				"Expected product was not present in the cart: " + input.get("product"));
		cartPage.checkOutProduct();
		cartPage.selectCountryDropdown("India");
		OrderConfirmationPage orderConfirmation = cartPage.submitOrder();
		String confirmMessage = orderConfirmation.verifyOrderConfirmation();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."),
				"Unexpected order confirmation message: " + confirmMessage);
		String orderId = orderConfirmation.getOrderId();
		System.out.println(orderId);
	}

	/**
	 * Logs in with the account used by {@link #submitOrder(HashMap)} and checks its orders.
	 *
	 * Return type: {@code void}; this test verifies order history through a TestNG assertion.
	 */
	@Test(dependsOnMethods = { "submitOrder" })
	public void orderHistoryTest() {
		ProductCatalogPage productCatalog = landingPage.loginApplication(email, password);
		OrdersPage orderpage = productCatalog.goToOrdersPage();
		Assert.assertTrue(orderpage.verifyOrderDisplay(lastProductName));
	}
	

	/**
	 * Loads purchase scenarios from the JSON file and wraps each scenario map as
	 * one TestNG data-provider argument.
	 *
	 * @return a two-dimensional array containing one input map per test scenario
	 * @throws IOException if the JSON test data cannot be read
	 */
	@DataProvider
	public Object[][] getData() throws IOException {
		List<HashMap<String, String>> data = getJsonToMap(
				System.getProperty("user.dir") + "//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");

		Object[][] testData = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i);
		}
		return testData;
	}

}
