package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	public LoginPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id = "username")
	private WebElement UN;
	
	@FindBy(id = "inputPassword")
	private WebElement Pass;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement Click_ON_sign ;
	
	@FindBy(xpath = "//div[@class='dropdown-item logout']")
	private WebElement Click_ON_Logout ;

	
	public WebElement getUN() {
		return UN;
	}
	public WebElement getPass() {
		return Pass;
	}
	public WebElement getClick_ON_sign() {
		return Click_ON_sign;
	}	

}
