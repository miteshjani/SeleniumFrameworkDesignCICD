package rahulshettyacademy.tests;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.RegistrationPage;

/**
 * Registers customers using the account details in PurchaseOrder.json.
 * Run this test with unused email addresses before running SubmitOrderTest.
 */
public class RegistrationTest extends BaseTest {

	/**
	 * Submits one registration scenario and verifies navigation to the login page.
	 *
	 * @param input registration fields for this scenario
	 * @throws IOException if the registration test data cannot be read
	 * Return type: {@code void}; the outcome is verified with a TestNG assertion.
	 */
	@Test(dataProvider = "getRegistrationData", groups = { "Registration" })
	public void registerUser(HashMap<String, String> input) throws IOException {
		RegistrationPage registrationPage = new RegistrationPage(driver);
		registrationPage.goTo();
		registrationPage.registerUser(
				input.get("firstName"),
				input.get("lastName"),
				input.get("registerEmail"),
				input.get("mobile"),
				input.get("occupation"),
				input.get("gender"),
				input.get("registerPassword"),
				input.get("registerPassword"));

		Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
				"Expected registration to navigate to the login page, but URL was: "
						+ driver.getCurrentUrl());
	}

	/**
	 * Loads registration scenarios from the shared purchase test-data JSON file.
	 *
	 * @return one registration data map per test scenario
	 * @throws IOException if the JSON test data cannot be read
	 */
	@DataProvider
	public Object[][] getRegistrationData() throws IOException {
		List<HashMap<String, String>> data = getJsonToMap(
				System.getProperty("user.dir")
						+ "//src//test//java//rahulshettyacademy//data//PurchaseOrder.json");

		Object[][] testData = new Object[data.size()][1];
		for (int i = 0; i < data.size(); i++) {
			testData[i][0] = data.get(i);
		}
		return testData;
	}
}
