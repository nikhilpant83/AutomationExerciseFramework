package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContactUsPage {
	
	
	WebDriver driver;
	
	public ContactUsPage(WebDriver driver) {
		
		this.driver = driver;
		
		PageFactory.initElements(driver,this);
	}
	
		@FindBy(name = "name")
		WebElement name;
		
		@FindBy(name ="email")
		WebElement email;
		
		@FindBy(name = "subject")
		WebElement subject;
		
		@FindBy(id = "message")
		WebElement message;
		
		@FindBy(name = "submit")
		WebElement submitbtn;
		
		
		public void submitForm() {
			
			name.sendKeys("Nikhil Pant");
			email.sendKeys("nikhilpant@gmail.com");
			subject.sendKeys("testing");
			message.sendKeys("test");
			submitbtn.click();
			
		
	}

}
