package Durgesh;

//import static org.testng.Assert.assertEquals;

import java.io.IOException;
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
import org.testng.annotations.Test;

import Durgesh.TestComponents.Retry;

import Durgesh.TestComponents.BaseTest;
import Durgesh.pageobjects.CartPage;
import Durgesh.pageobjects.LandingPage;
import Durgesh.pageobjects.ProductCataloguepage;
import Durgesh.pageobjects.checkoutPage;
import Durgesh.pageobjects.confirmationPage;


public class errorValidation extends BaseTest {
	
////
	@Test (groups = {"ErrorHanding"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws IOException
	{
		String productName = "IPHONE 13 PRO";//IPHONE 13 PRO
		LandingPage landingpage = LaunchApplication();
		landingpage.loginApplication("dad@gmail.com", "Pass#123");
//		Assert.assertEquals(landingpage.getErrorMessege(), "Incorrect email or password");
		Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessege());
	}
//	
	
	@Test
	public void productErrorValidation() throws IOException
	{
		String productName = "IPHONE 13 PRO";//IPHONE 13 PRO
		LandingPage landingpage = LaunchApplication();
		ProductCataloguepage ProductCatalogue = landingpage.loginApplication("kabir@gmail.com", "Kaka@123");
		
		// create object of prodct catalogue page
		List<WebElement> product = ProductCatalogue.getProductsList();
		ProductCatalogue.addProductToCart(productName);
		CartPage cartpage = ProductCatalogue.GoToCartPage();

		//Object for cart page
		Boolean match = cartpage.verifyProductDisplay("IPHONE 14 PRO");
		Assert.assertFalse(match); // assertion for product is present in list
		
	}

}
