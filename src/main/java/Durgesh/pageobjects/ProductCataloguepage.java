package Durgesh.pageobjects;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Durgesh.AbstractComponent.AbstractComponent;

public class ProductCataloguepage extends AbstractComponent {

	WebDriver driver;

	// this is constructor
	public ProductCataloguepage(WebDriver driver) {

		super(driver);

		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

//	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));

	// page factory
	// input email
	@FindBy(css = ".mb-3")
	List<WebElement> products;

	@FindBy(css = ".ng-animating")
	WebElement DoWait;

	By ProductsBy = By.cssSelector(".mb-3");
	By addToCart = By.cssSelector(".card-body button:last-of-type");
	By tostMessege = By.id("toast-container");

	// method for products
	public List<WebElement> getProductsList() {
		waitforElementToAppear(ProductsBy);
		return products;
	}

	// method for all product name
	public WebElement getProductName(String productName) {
		WebElement item = getProductsList().stream()
				.filter(prod -> prod.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst()
				.orElse(null); // using stream() itrate loop
		return item;
	}

	// method for add to cart product
	public void addProductToCart(String productName) {
		WebElement item = getProductName(productName);
		item.findElement(addToCart).click();
		waitforElementToAppear(tostMessege);
		waitForElementDisAppear(DoWait);
//		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));

	}

}
