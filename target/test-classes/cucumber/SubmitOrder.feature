@tag
Feature:  : Purchase the order from Ecommerce website
 	I want to use this template for my feature file
 	
 Background:
	Given  I landed on Ecommerce page
 
 
 @Regression
 
 Scenario Outline: Positive testcase for submitting my order
 	Given  logged in with the username<name> and password<password>
	When  i add product<productName> to cart
	And checkout<productName> and submit the order
	Then  "THANKYOU FOR THE ORDER." message is displayed on confirmation page
	
	Examples: 
	|name                 |password|productName|
	|vivekkais94@gmail.com|Na12....  |ZARA COAT 3|