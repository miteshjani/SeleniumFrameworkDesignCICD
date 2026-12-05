package rahulshettyacademy.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshettyacademy.AbstractComponents.AbstractComponent;

public class OrderConfirmationPage extends AbstractComponent {
	WebDriver driver;

	public OrderConfirmationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	
	@FindBy(css=".hero-primary")
	WebElement orderMessage;
	
	@FindBy(css="td [class*='em-spacer-1'] label[class='ng-star-inserted']")
	WebElement orderId;
	
	
	public String verifyOrderConfirmation() {
		String confirmMessage =orderMessage.getText();
		return confirmMessage;
	}
	
	
	public String getOrderId() {
		String orderID =orderId.getText();
		String finalOrderId =orderID.replace("|","").trim();
		return finalOrderId;
	}

}
