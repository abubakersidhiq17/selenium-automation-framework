package pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractclassReusables.ReusableUtil;

public class ProductCatalogue extends ReusableUtil {

	WebDriver driver;
	
	public ProductCatalogue(WebDriver driver)
	{
		//constructor
		super(driver);	
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//List<WebElement> products = driver.findElements(By.cssSelector("div.mb-3"));
	
	@FindBy(css="div.mb-3")
	List<WebElement> products;		//as it is findelements so just write list of webelement
	
	By productsBy = By.cssSelector("div.mb-3"); //this css is used in wait, so use by productsby, only for driver.findelem we can use pagefactory
	By addToCart = By.xpath(".//button[@class='btn w-10 rounded']");
	By toastMessage = By.cssSelector(".ngx-spinner-overlay");
	By spinner = By.cssSelector(".ngx-spinner-overlay");
	
	public List<WebElement> getProductList()
	{
		// first wait for product to load 
		// and return products
		
		waitForElementToAppear(productsBy);
		return products;
	}
	
	public WebElement getProductByName(String productneeded)
	{
		for(WebElement prod:getProductList())
		{
			String productName = prod.findElement(By.cssSelector("b")).getText();	//first getting name of product
			List<WebElement> name = prod.findElements(By.cssSelector("b"));
			
			if(productName.equals(productneeded)) {
			return prod;
	}
}
		return null;
	}
	
	public void addToCart(String productneeded)
	{
		WebElement prod = getProductByName(productneeded);		//first getting products name and then click on required product
		prod.findElement(addToCart).click();
		waitForElementToDisappear(toastMessage);
		waitForElementToDisappear(spinner);
	}
}
