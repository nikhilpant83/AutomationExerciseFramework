package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegistrationPage {
	
	WebDriver driver;
	
	
	public RegistrationPage(WebDriver driver) {
		
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//input[@data-qa='signup-name']")
	WebElement name;
	
	@FindBy(xpath = "//input[@data-qa='signup-email']")
	WebElement email;
	
	@FindBy(xpath = "//button[@data-qa='signup-button']")
	WebElement Signupbtn;
	


    
    public void register(String uname, String uemail) {
    	
    	name.sendKeys(uname);
    	email.sendKeys(uemail);
    	Signupbtn.click();
    }

}
