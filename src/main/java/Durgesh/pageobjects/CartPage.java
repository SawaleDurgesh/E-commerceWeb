package Durgesh.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Durgesh.AbstractComponent.AbstractComponent;

public class CartPage extends AbstractComponent {

	
	WebDriver driver;
	
	public CartPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	@FindBy(css=".cartSection h3")
	List<WebElement> prductRitles;
	
	@FindBy(css=".totalRow button")// checkout btn
	WebElement checkout;
//	driver.findElement(By.cssSelector(".totalRow button")).click(); // cssselector class - totalrow , tag - button = checkout btn
	
	
	
	public Boolean verifyProductDisplay(String productName) {
//			List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		Boolean match = prductRitles.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return match;
		
	}
	
	public checkoutPage GoToCheckOut() {
		checkout.click();
		return new checkoutPage(driver);
		
		
	}
	
	
	
	

}
