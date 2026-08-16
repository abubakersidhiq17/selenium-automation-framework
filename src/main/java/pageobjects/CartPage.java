package pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import abstractclassReusables.ReusableUtil;

public class CartPage extends ReusableUtil {

    WebDriver driver;

    @FindBy(xpath = "//button[text()='Buy Now']")
    WebElement checkoutEle;

    @FindBy(css = ".cartSection h3")
    List<WebElement> cartProducts;

    public CartPage(WebDriver driver) {
        super(driver);
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean VerifyProductDisplay(String productneeded) {
    	

    	    for (WebElement cs : cartProducts) {

    	        String name = cs.getText();   // cs is already the h3 element

    	        if (name.equalsIgnoreCase(productneeded)) {
    	            return true;
    	        }
    	    }

    	    return false;
    	}
 

    public void goToCheckout() {
        checkoutEle.click();
    }
}