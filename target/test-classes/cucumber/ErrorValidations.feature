Feature: Error Validation 

	@tag
	Scenario Outline: Positive test for submitting the order
	Given I landed on Ecommerce Page
	When  Logged in with username <name> and password <password>
	Then "Incorrect email or password." message is displayed 
	
	
	Examples:
		| name                 |  password  | 
		|miteshja90@gmail.com|  Test@123  | 
	
