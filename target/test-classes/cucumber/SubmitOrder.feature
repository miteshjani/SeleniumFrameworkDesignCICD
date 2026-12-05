Feature: Purchase the Order 

Background:
Given I landed on Ecommerce Page
	@Regression
	Scenario Outline: Positive test for submitting the order
	Given Logged in with username <name> and password <password>
	When I add product <productname> to Cart
	And Checkout <productname> and submit the order
	Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
	
	
	Examples:
		| name                 |  password  | productname |
		|miteshjani90@ymail.com|  Test@123  | ZARA COAT 3 |
	
