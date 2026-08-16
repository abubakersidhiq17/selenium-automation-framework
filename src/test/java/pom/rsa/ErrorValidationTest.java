package pom.rsa;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageobjects.CartPage;
import pageobjects.ProductCatalogue;

public class ErrorValidationTest extends BaseTest {

	@Test(groups= {"ErrorHandling"})
	public void LoginErrorValidation() throws IOException {

	    landingpage.loginapplication("anshika@gmail.com", "Iamki000");

	    Assert.assertEquals(landingpage.errorMessage(),"Incorrect email or password.");
	}

	@Test
	public void ProductErrorValidation() throws IOException {

	    String productName = "ZARA COAT 3";

	    ProductCatalogue productcatalogue =
	            landingpage.loginapplication("abu@test.com", "Abu@1234");

	    productcatalogue.addToCart(productName);

	    CartPage cartPage = productcatalogue.goToCartPage();

	    Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");

	    Assert.assertFalse(match);
	}

	}
