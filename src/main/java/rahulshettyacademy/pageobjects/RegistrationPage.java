package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class RegistrationPage extends AbstractComponent {
	WebDriver driver;

	public RegistrationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id="firstName")
	WebElement firstName;

	@FindBy(id="lastName")
	WebElement lastName;

	@FindBy(id="userEmail")
	WebElement userEmail;

	@FindBy(id="userMobile")
	WebElement userMobile;

	@FindBy(css="select[formcontrolname='occupation']")
	WebElement occupationDropdown;

	@FindBy(css="input[formcontrolname='gender']")
	List<WebElement> genderOptions;

	@FindBy(id="userPassword")
	WebElement userPassword;

	@FindBy(id="confirmPassword")
	WebElement confirmPassword;

	@FindBy(css="input[formcontrolname='required']")
	WebElement ageConsent;

	@FindBy(id="login")
	WebElement registerButton;

	public LandingPage registerUser(String firstName, String lastName, String email, String mobile,
			String occupation, String gender, String password, String confirmPassword) {
		this.firstName.sendKeys(firstName);
		this.lastName.sendKeys(lastName);
		userEmail.sendKeys(email);
		userMobile.sendKeys(mobile);
		new Select(occupationDropdown).selectByVisibleText(occupation);
		genderOptions.stream()
				.filter(option -> option.getAttribute("value").equalsIgnoreCase(gender))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Unsupported gender: " + gender))
				.click();
		this.userPassword.sendKeys(password);
		this.confirmPassword.sendKeys(confirmPassword);
		ageConsent.click();
		registerButton.click();
		return new LandingPage(driver);
	}

	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/#/auth/register");
	}
}
