package rahulshettyacademy.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class CartPage extends AbstractComponent {
	WebDriver driver;
	public CartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	
	@FindBy(css=".cartSection h3")
	List<WebElement> cartProducts;
	
	@FindBy(css=".totalRow button")
	WebElement checkOutButton;
	
	@FindBy(css="[placeholder='Select Country']")
	WebElement countryDropdown;
	
	@FindBy(xpath="(//button[contains(@class,'ta-item')])[2]")
	WebElement dropDownOption;
	
	@FindBy(css="a[class*='btnn action__submit']")
	WebElement submitOrder;
	
	
	By dropDownResults =By.cssSelector(".ta-results");

	
	public boolean verifyProductAddedToCart(String productName) {
		boolean match =cartProducts.stream().anyMatch(cartProduct -> cartProduct.getText().equals(productName));
		return match;
		
	}
	
	public void checkOutProduct() {
		checkOutButton.click();
	}
	
	public void selectCountryDropdown(String country) {
		Actions a = new Actions(driver);
		a.sendKeys(countryDropdown, country).build().perform();
		waitForElementToAppear(dropDownResults);
		dropDownOption.click();
	}
	
	
	public OrderConfirmationPage submitOrder() {
		submitOrder.click();
		OrderConfirmationPage orderConfirmation = new OrderConfirmationPage(driver);
		return orderConfirmation;
	}
}
