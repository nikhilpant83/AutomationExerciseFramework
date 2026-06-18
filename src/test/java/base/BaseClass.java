package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public WebDriver driver;
	
	@BeforeMethod
	
	public void setUp() {
		
		WebDriverManager.chromedriver().setup();
		
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.get("https://automationexercise.com/");
		
		
		
	}
    @AfterMethod
	public void tearDown() throws InterruptedException {
    	
    	Thread.sleep(5000);
    	if(driver!=null) {
    		
    	//	driver.quit();
    	}
		
		
	}
}
