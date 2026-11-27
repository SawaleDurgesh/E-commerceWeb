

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

import Durgesh.pageobjects.CartPage;
import Durgesh.pageobjects.LandingPage;
import Durgesh.pageobjects.ProductCataloguepage;
import Durgesh.pageobjects.checkoutPage;
import Durgesh.pageobjects.confirmationPage;


public class submitOrder {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String productName = "IPHONE 13 PRO";//IPHONE 13 PRO
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

		
		//create object of that landing page constructor
		LandingPage landingpage = new LandingPage(driver);
		landingpage.GoTo();
		ProductCataloguepage ProductCatalogue = landingpage.loginApplication("dada@gmail.com", "Pass@123");
		
		// create object of prodct catalogue page
		List<WebElement> product = ProductCatalogue.getProductsList();
		ProductCatalogue.addProductToCart(productName);
		CartPage cartpage = ProductCatalogue.GoToCartPage();
	
		
		//Object for cart page
		Boolean match = cartpage.verifyProductDisplay(productName);
		Assert.assertTrue(match); // assertion for product is present in list
		
		checkoutPage Checkoutpage = cartpage.GoToCheckOut();
		Checkoutpage.selectContry("India");
		
		confirmationPage ConfirmationMessege = Checkoutpage.submitOrder();
		// after click cart btn then move to cart page and validate product 
		
		
		// last page order is place successfully messege
		String confirmMessege = ConfirmationMessege.getConfirmMessege();
		Assert.assertTrue(confirmMessege.equalsIgnoreCase("Thankyou for the order."));
//		Assert.assertEquals(confirmMessege, "Thankyou for the order.");
		
		// close the browser
		driver.close();

		

	}

}
