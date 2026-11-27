package Durgesh.pageobjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import Durgesh.AbstractComponent.AbstractComponent;

public class confirmationPage extends AbstractComponent {
	
	WebDriver driver;

	public confirmationPage(WebDriver driver) {
		super(driver);
		// TODO Auto-generated constructor stub
		
		this.driver=driver;
		PageFactory.initElements(driver, this);
		
	}
	

	 @FindBy(css=(".hero-primary"))
    WebElement confirmMessege;
	 
	 public String getConfirmMessege() {
		 return confirmMessege.getText();
	 }

	

}
