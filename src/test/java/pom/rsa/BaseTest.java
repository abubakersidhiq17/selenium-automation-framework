package pom.rsa;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import pageobjects.LandingPage;

public class BaseTest {
	public WebDriver driver;

	public LandingPage landingpage;
	public WebDriver initializeDriver() throws IOException
	{
		//properties class created in main folder, with globaldata.properties
		Properties prop = new Properties();		//creating object
		FileInputStream fis = new FileInputStream("C:\\Users\\sadiq\\eclipse-workspace\\eclipse workspace abu\\selenium_14june\\src\\main\\java\\resources\\GlobalData.properties");
		prop.load(fis);		//to extract the properties placing its path
		
		String browserName = System.getProperty("browser", prop.getProperty("browser"));
		System.out.println("BROWSER VALUE = " + browserName);
		if(browserName.contains("chrome") || browserName.contains("headless"))
		{
	WebDriverManager.chromedriver().setup();
	//driver = new ChromeDriver();
	ChromeOptions options = new ChromeOptions();
	if(browserName.contains("headless"))
	{
		options.addArguments("--headless");
	}
    Map<String, Object> prefs = new HashMap<String, Object>();
    prefs.put("credentials_enable_service", false);
    prefs.put("profile.password_manager_enabled", false);

    options.setExperimentalOption("prefs", prefs);
    options.addArguments("--disable-features=PasswordLeakDetection");
    options.addArguments("--incognito");

    driver = new ChromeDriver(options);

}
		else if(browserName.equalsIgnoreCase("firefox"))
		{
			//firefox
		}
		
		driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
		driver.manage().window().setSize(
			    new org.openqa.selenium.Dimension(1440, 900)
			);
		return driver;
}
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//reading json to string
		String JsonContent = FileUtils.readFileToString(new File(filePath));
		//new file and path we can place, or we can remove c until src and add user.dir with get property to dynamically search path
		
		//converting string to hashmap using jackson data bind
		
		ObjectMapper mapper = new ObjectMapper();
		List <HashMap<String,String>> data = mapper.readValue(JsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		return data;
	}
	public String getScreenshot(String TestCaseName,WebDriver driver) throws IOException
	{
		TakesScreenshot ts= (TakesScreenshot)driver;
		File source= ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + TestCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + TestCaseName + ".png";
	}
	@BeforeMethod(alwaysRun=true)
	public LandingPage launchApplication() throws IOException
	{
		driver=initializeDriver();
		landingpage = new LandingPage(driver);		
		landingpage.goTo();
		return landingpage;
	}
	@AfterMethod(alwaysRun=true)
	public void tearDown()
	{
		driver.close();
	}
}
