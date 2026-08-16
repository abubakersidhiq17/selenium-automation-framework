package pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractclassReusables.ReusableUtil;

public class OrderPage extends ReusableUtil {

    WebDriver driver;

    @FindBy(xpath = "//button[text()='Buy Now']")
    WebElement checkoutEle;

    @FindBy(css = "tr td:nth-child(3)")
	private List<WebElement> productNames;

    public OrderPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }


    public Boolean VerifyOrderDisplay(final String productneeded) 
    	{
    		Boolean match = productNames.stream().anyMatch(product -> product.getText().equalsIgnoreCase(productneeded));
    		return match;

    	 
    	}
    }
 

  