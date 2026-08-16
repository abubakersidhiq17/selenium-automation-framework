package stepdefinitions;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pageobjects.CartPage;
import pageobjects.CheckOutPage;
import pageobjects.ConfirmationPage;
import pageobjects.LandingPage;
import pageobjects.ProductCatalogue;
import pom.rsa.BaseTest;

public class StepDefinitionImplementation extends BaseTest {
public LandingPage landingpage;
public ProductCatalogue productcatalogue;
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() throws IOException
	{
		landingpage=launchApplication();
	}
	
	@Given("^Logged in with username (.+)  and Password (.+)$" )
	public void logged_in_with_username_and_password(String username, String password)
	{
		productcatalogue =landingpage.loginapplication(username,password);
	}
	
	@When("^I add the product (.+)  to cart$")
	public void i_add_the_product_to_cart(String productneeded)
	{
		productcatalogue.addToCart(productneeded);
		productcatalogue.goToCartPage();
	}
	
	@When("^Checkout (.+) and submit order$")
	public void checkout_submit_order(String productneeded)
	{
		CartPage cartpage = new CartPage(driver);

		boolean match = cartpage.VerifyProductDisplay(productneeded);

		Assert.assertTrue(match);

		cartpage.goToCheckout();
		
		CheckOutPage checkoutPage = new CheckOutPage(driver);

		checkoutPage.selectCountry("India");
		checkoutPage.submitOrder();
	}
	
	@Then("{string} message is displayed on confirmation page")
	public void message_displayed_on_confirmation_page(String string)
	{
		ConfirmationPage confirmationpage = new ConfirmationPage(driver);
		confirmationpage.verifyConfirmMessage();
		Assert.assertTrue(confirmationpage.verifyConfirmMessage().equalsIgnoreCase("Thankyou for the order."));
		driver.close();
	}
	 @Then("^\"([^\"]*)\" message is displayed$")
	    public void something_message_is_displayed(String strArg1) throws Throwable {
	   
		  Assert.assertEquals(strArg1,landingpage.errorMessage());
	    	driver.close();
	    }

	}

