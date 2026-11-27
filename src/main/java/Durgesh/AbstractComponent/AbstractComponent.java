package Durgesh.AbstractComponent;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import Durgesh.pageobjects.CartPage;
import Durgesh.pageobjects.OrderPage;

public class AbstractComponent {
	
	WebDriver driver;
	
	public AbstractComponent(WebDriver driver) {
		
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
		
	}
	
	@FindBy(xpath="(//button[@class='btn btn-custom'])[3]")
	WebElement CartHeader;
//	driver.findElement(By.cssSelector("[routerlink*='cart']")).click(); // click cart btn
	
	

	@FindBy(css="[routerlink*='myorders']")
	WebElement OrderHeader;

	public void waitforElementToAppear(By findBy) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(findBy));
		
	}
	
	public void waitforWebElementToAppear(WebElement findBy) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOf(findBy));
		
	}
	
	// veryfy the cartpage 
	public CartPage GoToCartPage() {
		CartHeader.click();
		CartPage cartpage = new CartPage(driver);
		return cartpage;
		
	}

	// for verify the order in orders page
	public OrderPage GoToOrdersPage() {
		OrderHeader.click();
		OrderPage orderpage = new OrderPage(driver);
		return orderpage;
		
	}
	
	
	public void waitForElementDisAppear(WebElement element) {
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.invisibilityOf(element));

	}

}
