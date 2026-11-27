package Durgesh;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Durgesh.pageobjects.LandingPage;


public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "ADIDAS ORIGINAL";//IPHONE 13 PRO
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		
		
		driver.get("https://rahulshettyacademy.com/client");
		
		
		////////////////////// login Page detail
		
		driver.findElement(By.id("userEmail")).sendKeys("dada@gmail.com"); /// login detail
		//create object of that landig page constructor
//		LandingPage landingpage = new LandingPage(driver);
		
		driver.findElement(By.id("userPassword")).sendKeys("Pass@123");
		driver.findElement(By.id("login")).click();
		
		//////////////////////// productCataloguePage
		
		// wait for product is visible 
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
		
		// List of Product
		List<WebElement> product = driver.findElements(By.cssSelector(".mb-3")); // find the common locator 
		
		WebElement item = product.stream().filter(prod->
		prod.findElement(By.cssSelector("b")).getText().equals(productName)).findFirst().orElse(null); // using stream() itrate loop 
		
		// click add to cart btn
		item.findElement(By.cssSelector(".card-body button:last-of-type")).click();
//		item.findElement(By.xpath("//button[@class='btn w-10 rounded']")).click();
		
		// wait for popup container is visible
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
		
		// wait for invisible for box
		wait.until(ExpectedConditions.invisibilityOf(driver.findElement(By.cssSelector(".ng-animating"))));
//		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("ng-animating")));
		
		 // click kart btn
		driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
		
///////////////////////////////// Cart Page
		
		// after click cart btn then move to cart page and validate product 
		List <WebElement> cartProducts = driver.findElements(By.cssSelector(".cartSection h3"));
		
		Boolean match = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		Assert.assertTrue(match); // assertion for product is present in list
		
		// click checkout btn css selector
		driver.findElement(By.cssSelector(".totalRow button")).click(); // cssselector class - totalrow , tag - button = checkout btn
		
		
		/////////////// checkout page
		
		// using Actions class we choose select options
		Actions a = new Actions(driver);
		a.sendKeys(driver.findElement(By.cssSelector("[placeholder='Select Country']")), "India").build().perform();
		
		// wait for contry list is visible
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".ta-results")));
		
		driver.findElement(By.xpath("(//button[@class=\"ta-item list-group-item ng-star-inserted\"])[2]")).click(); // choose india 
		
		// click place order btn
		driver.findElement(By.cssSelector(".action__submit")).click();
		
		///////////////////// confirmation page
		
		// last page order is place successfully messege
		String confirmMessege = driver.findElement(By.cssSelector(".hero-primary")).getText();
		Assert.assertTrue(confirmMessege.equalsIgnoreCase("Thankyou for the order."));
//		Assert.assertEquals(confirmMessege, "Thankyou for the order.");
		
		// click home btn
		driver.findElement(By.xpath("//button[@class='btn btn-custom']")).click();
		
		// close the browser
		driver.close();

		

	}

}
