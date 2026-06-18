package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {

	
	WebDriver driver;
	
	public HomePage(WebDriver driver) {
		
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//a[contains(text(), ' Signup / Login' )]")
	WebElement loginlink;
	
	@FindBy(xpath="//a[@href='/products']")
	WebElement productsLink;
	
	@FindBy(xpath = "//a[contains(text(),'Contact us')]")
    WebElement contactUsLink;
	
	public void clickLogin() {
		
		loginlink.click();
	}
	
		
    public void clickProducts() {
    	productsLink.click();
    	
    }
    
    public void clickContactUs() {
    	contactUsLink.click();
    	

		
	}
}
