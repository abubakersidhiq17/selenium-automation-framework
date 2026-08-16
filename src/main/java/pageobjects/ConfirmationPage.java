package pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractclassReusables.ReusableUtil;

public class ConfirmationPage extends ReusableUtil{
WebDriver driver;
	
	public ConfirmationPage(WebDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//h1[contains(text(),'Thankyou ')]")
	WebElement confirmMsg;
	
	public String verifyConfirmMessage() {
		return confirmMsg.getText();
	}
	
}
