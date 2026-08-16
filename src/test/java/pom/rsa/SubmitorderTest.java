package pom.rsa;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageobjects.CartPage;
import pageobjects.CheckOutPage;
import pageobjects.ConfirmationPage;
import pageobjects.OrderPage;
import pageobjects.ProductCatalogue;

public class SubmitorderTest extends BaseTest {
	
	String productneeded = "ZARA COAT 3";
	
	@Test(dataProvider="getData", groups= {"Purchase"})
	public void SubmitOrder(HashMap<String,String> input ) throws IOException
	{
		
//	LandingPage landingpage = launchApplication();
	
	ProductCatalogue productcatalogue =landingpage.loginapplication(input.get("email"), input.get("password"));
	
	productcatalogue.addToCart(input.get("productneeded"));
	productcatalogue.goToCartPage();
	
	CartPage cartpage = new CartPage(driver);

	boolean match = cartpage.VerifyProductDisplay(input.get("productneeded"));

	Assert.assertTrue(match);

	cartpage.goToCheckout();
	
	CheckOutPage checkoutPage = new CheckOutPage(driver);

	checkoutPage.selectCountry("India");
	checkoutPage.submitOrder();
	
	
	ConfirmationPage confirmationpage = new ConfirmationPage(driver);
	confirmationpage.verifyConfirmMessage();
	Assert.assertTrue(confirmationpage.verifyConfirmMessage().equalsIgnoreCase("Thankyou for the order."));
}
	
	@Test(dependsOnMethods=("SubmitOrder"))
	public void orderHistoryTest()
	{
		ProductCatalogue productcatalogue =landingpage.loginapplication("abu@test.com", "Abu@1234");
		OrderPage orderPage = productcatalogue.goToOrdersPage();
		Assert.assertTrue(orderPage.VerifyOrderDisplay(productneeded));
	}
	
	
	
	@DataProvider
	public Object[][] getData() throws IOException
	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email", "abu@test.com");
//		map.put("password", "Abu@1234");
//		map.put("productneeded", "ZARA COAT 3");
//		
//		HashMap<String,String> map1 = new HashMap<String,String>();
//		map1.put("email", "anshika@gmail.com");
//		map1.put("password", "Iamking@000");
//		map1.put("productneeded", "ADIDAS ORIGINAL");
		
		java.util.List<HashMap<String, String>> data = getJsonDataToMap(System.getProperty("user.dir") +"\\src\\test\\java\\test\\data\\purchase.json");
		return new Object [][] { {data.get(0)},{data.get(1)} };
	}
}
