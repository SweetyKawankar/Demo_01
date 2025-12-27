package BaseClass;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import POM.LoginPage;

public class BaseClass {
	
protected WebDriver driver;
	
	@BeforeSuite
	public void BeforeSuite() {
		Reporter.log("Connect To DB", true);
	}
	@AfterSuite
	public void AfterSuite() {
		Reporter.log("Close To DB", true);
	}
	@BeforeClass
	public void BeforeClass() {
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@AfterClass
	public void AfterClass() {
		driver.quit();
	}
	@BeforeMethod
	public void beforeMethod() throws InterruptedException {
	 driver.get("http://49.249.28.218:8098"); 
	 LoginPage LP = new LoginPage(driver);
	 LP.getUN().sendKeys("rmgyantra");
	 LP.getPass().sendKeys("rmgy@9999");
	 LP.getClick_ON_sign().click();
	 Thread.sleep(5000);
	 }
	@AfterMethod
	public void afterMethod() {
		
	}


}
