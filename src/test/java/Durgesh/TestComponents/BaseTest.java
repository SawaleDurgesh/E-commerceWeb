package Durgesh.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.google.common.io.Files;

import Durgesh.pageobjects.LandingPage;

public class BaseTest {
	
	public WebDriver driver;
	public LandingPage landingpage; 
	
	public WebDriver initializeDriver() throws IOException
	{
		
		Properties prop = new Properties();
		FileInputStream fis = new FileInputStream("C:\\Users\\sawal\\eclipse-workspace\\SeleniumFramework\\src\\main\\java\\Durgesh\\resources\\GlobalData.properties");
		prop.load(fis);
		String browserName = prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome")) {
		driver = new ChromeDriver();
		
	}
		else if(browserName.equalsIgnoreCase("firefox")) {
//			WebDriver driver = new FirefoxDriver();
	}
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver;
	}
	
//	
//	// create method for screenshot
//		public String getScreenShot(String testcaseName, WebDriver driver) throws IOException {
//			TakesScreenshot ts =(TakesScreenshot)driver;
//			File source = ts.getScreenshotAs(OutputType.FILE);
//			File file = new File(System.getProperty("user.dir")+ "//reports//" + testcaseName+ ".png");
//			Files.copy(source , file);
//			return System.getProperty("user.dir")+ "//reports//" + testcaseName+ ".png";
//		}
	
	public String getScreenShot(String testcaseName, WebDriver driver) throws IOException {
	    File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	    File file = new File(System.getProperty("user.dir") + File.separator + "reports"
	            + File.separator + testcaseName + ".png");
	    Files.createParentDirs(file);   // Guava method
	    Files.copy(source, file);
	    return file.getAbsolutePath();
	}
	
	
	@BeforeMethod (alwaysRun = true)
	public LandingPage LaunchApplication() throws IOException
	{
		driver = initializeDriver();
		 landingpage = new LandingPage(driver);
		landingpage.GoTo();
		return landingpage;
	}
	
	@AfterMethod(alwaysRun = true)
	public void TearDown() {
		driver.close();
	}

}
