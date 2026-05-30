@tag
Feature:  Error Validations 
 	I want to use this template for my feature file

  @ErrorValidations
 
 Scenario Outline: Positive testcase for submitting my order
 	Given   I landed on Ecommerce page
	When  logged in with the username<name> and password<password>
	Then  "Incorrect email or password." message is displayed
	
	Examples: 
	|name                 |password|productName|
	|vivekkais94@gmail.com|Na12...  |ZARA COAT 3|