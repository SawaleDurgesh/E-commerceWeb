package Durgesh;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import Durgesh.TestComponents.BaseTest;
import Durgesh.pageobjects.CartPage;
import Durgesh.pageobjects.LandingPage;
import Durgesh.pageobjects.OrderPage;
import Durgesh.pageobjects.ProductCataloguepage;
import Durgesh.pageobjects.checkoutPage;
import Durgesh.pageobjects.confirmationPage;


public class submitOrder extends BaseTest {
	String productName = "IPHONE 13 PRO";//IPHONE 13 PRO
	

	@Test (dataProvider = "getData", groups = {"purchase"})
	public void SubmitOrder(HashMap<String,String> input) throws IOException
	{
		LandingPage landingpage = LaunchApplication();
		ProductCataloguepage ProductCatalogue = landingpage.loginApplication(input.get("email"), input.get("pass"));
		
		// create object of prodct catalogue page
		List<WebElement> product = ProductCatalogue.getProductsList();
		ProductCatalogue.addProductToCart(input.get("product"));
		CartPage cartpage = ProductCatalogue.GoToCartPage();

		//Object for cart page
		Boolean match = cartpage.verifyProductDisplay(input.get("product"));
		Assert.assertTrue(match); // assertion for product is present in list
		checkoutPage Checkoutpage = cartpage.GoToCheckOut();
		Checkoutpage.selectContry("India");
		confirmationPage ConfirmationMessege = Checkoutpage.submitOrder();
		// after click cart btn then move to cart page and validate product 
		
		// last page order is place successfully messege
		String confirmMessege = ConfirmationMessege.getConfirmMessege();
		Assert.assertTrue(confirmMessege.equalsIgnoreCase("Thankyou for the order."));
//		Assert.assertEquals(confirmMessege, "Thankyou for the order.");
	
	}
	
	@Test (dependsOnMethods = {"SubmitOrder"})
	public void orderHistory() {
		ProductCataloguepage ProductCatalogue = landingpage.loginApplication("dada@gmail.com", "Pass@123");
		OrderPage orderpage = ProductCatalogue.GoToOrdersPage();
		
		Assert.assertFalse(orderpage.verifyOrderDisplay(productName));
		
	}
	

	// we can take a data using DataProvider 
	@DataProvider
	public Object[][] getData() {
		
		HashMap<String,String> map = new HashMap<String,String>();
		map.put("email", "dada@gmail.com");
		map.put("pass", "Pass@123");
		map.put("product","IPHONE 13 PRO");
		
		
		HashMap<String,String> map1 = new HashMap<String,String>();
		map1.put("email", "kabir@gmail.com");
		map1.put("pass", "Kaka@123");
		map1.put("product","ADIDAS ORIGINAL");
		
		
		return new Object[][] {{map},{map1}	};
		}
	
//	public Object[][] getData() {
//
//		return new Object[][] {{map},{"kabir@gmail.com","Kaka@123","ADIDAS ORIGINAL"}	};
//		}
	
	
	}


