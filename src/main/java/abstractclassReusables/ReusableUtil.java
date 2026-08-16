package abstractclassReusables;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import pageobjects.CartPage;
import pageobjects.OrderPage;

public class ReusableUtil {

	WebDriver driver;
	public ReusableUtil(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//button[contains(text(),'Cart ')]")
	WebElement cartHeader;
	
	@FindBy(css="[routerlink*='myorders']")
	WebElement ordersHeader;

 
	public void waitForElementToAppear(By findBy	)
	{
		WebDriverWait wait = new WebDriverWait(driver,10);
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
	}
	public void waitForElementToAppear(WebElement findBy	)
	{
		WebDriverWait wait = new WebDriverWait(driver,10);
		wait.until(ExpectedConditions.visibilityOf(findBy));
	}
	public void waitForElementToBeClickable(WebElement element)
	{
	    WebDriverWait wait = new WebDriverWait(driver, 10);
	    wait.until(ExpectedConditions.elementToBeClickable(element));
	}
	 public void waitForElementToDisappear(By findBy) {
	        WebDriverWait wait = new WebDriverWait(driver,10);
	        wait.until(ExpectedConditions.invisibilityOfElementLocated(findBy));
	    }
	 public CartPage goToCartPage()
	 {
		 cartHeader.click();
		 
		 return new CartPage(driver);
		
	 }
	 public OrderPage goToOrdersPage()
	 {
		 ordersHeader.click();
		 OrderPage orderPage = new OrderPage(driver);
		 return orderPage;
		
	 }
}
