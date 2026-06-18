package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	
	public LoginPage(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(xpath = "//input[@data-qa='login-email']")
	WebElement email;
	
	@FindBy(xpath = "//input[@data-qa='login-password']")
	WebElement password;
	
	@FindBy(xpath = "//button[@data-qa='login-button']")
	WebElement loginbtn;
	
	

    public void login(String user , String pass) {
    	email.sendKeys(user);
    	password.sendKeys(pass);
    	loginbtn.click();
    }

}
