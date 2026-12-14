package rahulshettyacademy.stepDefinitions;

import java.io.IOException;
import java.util.Map;

import org.testng.Assert;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.After;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.pageobjects.RegistrationPage;

public class RegistrationStepDefinitions extends BaseTest {
	private RegistrationPage registrationPage;

	@Given("I am on the registration page")
	public void i_am_on_the_registration_page() throws IOException {
		driver = initializeDriver();
		registrationPage = new RegistrationPage(driver);
		registrationPage.goTo();
	}

	@When("I submit the registration form with these details")
	public void i_submit_the_registration_form_with_these_details(DataTable registrationDetails) {
		Map<String, String> details = registrationDetails.asMap(String.class, String.class);
		registrationPage.registerUser(
				details.get("firstName"),
				details.get("lastName"),
				details.get("email"),
				details.get("mobile"),
				details.get("occupation"),
				details.get("gender"),
				details.get("password"),
				details.get("confirmPassword"));
	}

	@Then("registration should succeed and the login page should be displayed")
	public void registration_should_succeed_and_login_page_should_be_displayed() {
		Assert.assertTrue(driver.getCurrentUrl().contains("/auth/login"),
				"Expected successful registration to navigate to the login page, but URL was: "
						+ driver.getCurrentUrl());
	}

	@After
	public void closeBrowser() {
		if (driver != null) {
			driver.quit();
		}
	}
}
