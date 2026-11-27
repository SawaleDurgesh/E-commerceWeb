package Durgesh.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Durgesh.AbstractComponent.AbstractComponent;

public class checkoutPage extends AbstractComponent {
	
	WebDriver driver;
	
	public checkoutPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	 @FindBy(css=(".action__submit"))
     WebElement submit;


	@FindBy(css="[placeholder='Select Country']")
	WebElement country;
	
	@FindBy(xpath="(//button[@class=\"ta-item list-group-item ng-star-inserted\"])[2]")
	WebElement Selectcountry;
	
	
//	@FindBy(xpath=("//button[@class="ta-item list-group-item ng-star-inserted"])[2]"))
//	WebElement Selectcountry;
//	
	 By result = By.cssSelector(".ta-results");

	
	
	public void selectContry(String contryName) {
		
		Actions a = new Actions(driver);
		a.sendKeys(country, contryName).build().perform();
		
		// wait for contry list is visible
//		waitforElementToAppear(By.cssSelector(".ta-results"));
		waitforElementToAppear(result);
		
		Selectcountry.click(); // choose india 
		
	}
	
	public confirmationPage submitOrder() {
		submit.click();
		
		return new confirmationPage(driver);
	}
	
	

}
