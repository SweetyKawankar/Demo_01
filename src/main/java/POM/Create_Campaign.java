package POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Create_Campaign {
//To store new web element by using constructor
	WebDriver driver;
	public Create_Campaign(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//a[@href='/campaigns']")
	WebElement Campaigns_BTN;

	
	//Click on CreateCampaign_BTN
	//@FindBy(linkText  = "Create Campaign")
	@FindBy(xpath = "//span[text()='Create Campaign']")
	WebElement CreateCampaign_BTN;

	//Enter details for creating CreateCampaign
	@FindBy(name = "campaignId")
	WebElement Campaign_ID;
	
	@FindBy(name = "campaignName")
	WebElement Campaign_Name;
	
	@FindBy(name = "campaignStatus")
	WebElement Campaign_Status;
	
	@FindBy(name = "targetSize")
	WebElement target_Size;
	
	@FindBy(name = "expectedCloseDate")
	WebElement expected_CloseDate;
	
	@FindBy(name = "targetAudience")
	WebElement target_Audience;
	
	@FindBy(name = "description")
	WebElement Cam_description;
	
	@FindBy(xpath = "//button[@type='submit']")
	WebElement Click_ON_Campaign ;
	
	//Getter use for get value of private object

	public WebElement getCampaigns_BTN() {
		return Campaigns_BTN;
	}
	public WebElement getCreateCampaign_BTN() {
		return CreateCampaign_BTN;
	}

	public WebElement getCampaign_ID() {
		return Campaign_ID;
	}

	public WebElement getCampaign_Name() {
		return Campaign_Name;
	}
	public WebElement getCampaign_Status() {
		return Campaign_Status;
	}

	

	public WebElement getTarget_Size() {
		return target_Size;
	}

	

	public WebElement getExpected_CloseDate() {
		return expected_CloseDate;
	}

	public WebElement getTarget_Audience() {
		return target_Audience;
	}
	public WebElement getCam_description() {
		return Cam_description;
	}
	public WebElement getClick_ON_Campaign() {
		return Click_ON_Campaign;
	}
		
	
}
