package pom.rsa;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.LandingPage;

public class Standalonetest {
public static void main(String[] args) {
	String productneeded = "ZARA COAT 3";
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	
	driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	driver.manage().window().maximize();
	
	WebDriverWait wait = new WebDriverWait(driver,10);	
	
	LandingPage landingpage = new LandingPage(driver);		//calling object driver to constructor
	
	driver.findElement(By.id("userEmail")).sendKeys("abu@test.com");
	driver.findElement(By.id("userPassword")).sendKeys("Abu@1234");
	driver.findElement(By.id("login")).click();
	//login
	
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div.mb-3")));
	List<WebElement> products = driver.findElements(By.cssSelector("div.mb-3"));
	//taking list of products
	
	for(WebElement prod:products)
	{
		String productName = prod.findElement(By.cssSelector("b")).getText();	//first getting name of product
		List<WebElement> name = prod.findElements(By.cssSelector("b"));
		
		if(productName.equals(productneeded))
		{
			prod.findElement(By.xpath(".//button[@class='btn w-10 rounded']")).click();
			break;
			//. operator used to find the current element and prod.findelement searches only in the products list
			//so . operator used to search add to cart button under zara coat 3
			//check how to use java stream also instead of for loop
		}
	}
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner-overlay")));
	//wait till spinner overlay disappears
	
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Cart ')]")));
	driver.findElement(By.xpath("//button[contains(text(),'Cart ')]")).click();
	
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".cartSection")));
	List<WebElement> cartSection = driver.findElements(By.cssSelector(".cartSection"));
	
	for(WebElement cs : cartSection)		//checks for zara coat in cart section and select for checkout
	{
		String name = cs.findElement(By.cssSelector(".cartSection h3")).getText();
		
		if(name.equals("ZARA COAT 3"))
		{
			driver.findElement(By.xpath("//button[text()='Buy Now']")).click();
			break;
		}
	}
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[placeholder='Select Country']")));
	driver.findElement(By.cssSelector("[placeholder='Select Country']")).sendKeys("India");
	
	wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//button[contains(@class,'ta-item')])[2]")));
	driver.findElement(By.xpath("(//button[contains(@class,'ta-item')])[2]")).click();;
	//click india in info
	
	driver.findElement(By.xpath("//a[text()='Place Order ']")).click();
	
	String confirmMsg= driver.findElement(By.xpath("//h1[contains(text(),'Thankyou ')]")).getText();
	Assert.assertTrue(confirmMsg.equalsIgnoreCase("Thankyou for the order."));
	// to verify confirm message, as it is in lower case in DOM, so we use ignore case
}
}
