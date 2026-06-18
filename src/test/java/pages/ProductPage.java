package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.time.Duration;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ProductPage {

	WebDriver driver;
	
	public ProductPage(WebDriver driver) {
		
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(id = "search_product")
	WebElement searchBox;
	
	@FindBy(id="submit_search")
    WebElement searchBtn;
	
	@FindBy(css="a[data-product-id='1']")
	WebElement addToCart;
	
	public void searchProduct(String product) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(searchBox));
		
		
		
		searchBox.sendKeys(product);
		searchBtn.click();
		
	}
	
	public void addProductToCart() {

	    WebDriverWait wait =
	            new WebDriverWait(driver, Duration.ofSeconds(10));

	    wait.until(ExpectedConditions.visibilityOf(addToCart));

	    JavascriptExecutor js =
	            (JavascriptExecutor) driver;

	    js.executeScript("arguments[0].scrollIntoView(true);", addToCart);

	    js.executeScript("arguments[0].click();", addToCart);
	}

}
