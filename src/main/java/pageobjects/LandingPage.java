package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractclassReusables.ReusableUtil;

public class LandingPage extends ReusableUtil {

	WebDriver driver;
	
	public LandingPage(WebDriver driver)
	{
		//constructor
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	//WebElement userEmails = driver.findElement(By.id("userEmail"));
	//instead of this we can use a design pattern called pagefactory
	
	@FindBy(id="userEmail")
	WebElement userEmail;
	
	@FindBy(id="userPassword")
	WebElement passwordEle;
	
	@FindBy(id="login")
	WebElement submit;
	
	@FindBy(css="[class*='flyInOut']")
	WebElement errorMessageBy;
	
	public ProductCatalogue loginapplication(String email, String password) 
	{
		userEmail.sendKeys(email);
		passwordEle.sendKeys(password);			//page object classes should not have data, no hardcode
		waitForElementToBeClickable(submit);
		submit.click();
		return new ProductCatalogue(driver);
	}	
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/auth/login");
	}
	public String errorMessage()
	{
		    waitForElementToAppear(errorMessageBy);
		    return errorMessageBy.getText();
		}
	}

