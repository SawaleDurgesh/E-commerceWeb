package Durgesh.pageobjects;

//import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Durgesh.AbstractComponent.AbstractComponent;

public class LandingPage extends AbstractComponent {
	
	WebDriver driver;
	
	// this is constructor 
	public LandingPage(WebDriver driver) {
		
		super(driver);
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	
//	WebElement userEmail = driver.findElement(By.id("userEmail"));
	
	//page factory 
	// input email
	@FindBy(id="userEmail")
	WebElement useremail;
	
	//user Password
//	WebElement pass = driver.findElement(By.id("userPassword"));
	
	@FindBy(id="userPassword")
	WebElement pass;
	
	// login btn
//	WebElement btutton = driver.findElement(By.id("login"));
	
	// for login btn
	@FindBy(id="login")
	WebElement submit;
	
	// for error validation 
	@FindBy(css="[class*='flyInOut'")
	WebElement errorMessege;
	
	
	
	public ProductCataloguepage loginApplication(String email, String Password) {
		//this method for login detail
		useremail.sendKeys(email);
		pass.sendKeys(Password);
		submit.click();
		
		ProductCataloguepage ProductCatalogue = new ProductCataloguepage(driver);
		return ProductCatalogue;
		
	}
	// thhis is error validatioin class method
	public String getErrorMessege() {
		waitforWebElementToAppear(errorMessege);
		return errorMessege.getText();
		
	}
	

	public void GoTo() {
		// this method for url
		driver.get("https://rahulshettyacademy.com/client");
		
	}
	

}
