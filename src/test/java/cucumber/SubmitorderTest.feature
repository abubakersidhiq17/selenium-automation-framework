@tag
Feature: Purchase the order from Ecommerce website
I want to use this template for my future file
Background: 
Given I landed on Ecommerce page

@Regression
Scenario Outline: Positive test of Submitting order
Given Logged in with username <name>  and Password <password>
When I add the product <productname>  to cart
And Checkout <productname> and submit order
Then "THANKYOU FOR THE ORDER" message is displayed on confirmation page

Examples:
|name							| password	|	productname	|
|abu@test.com					| Abu@1234	|	ZARA COAT 3	|

 