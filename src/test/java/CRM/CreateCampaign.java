package CRM;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import BaseClass.BaseClass;
import POM.Create_Campaign;
import POM.LoginPage;

public class CreateCampaign extends BaseClass{
	//WebDriver driver;
	/*
	 * 
	 */
	@Test	
public void toCreateCampaign() throws InterruptedException  {
		//Create Object of POM Class Create_Campaign
	Create_Campaign cc = new Create_Campaign(driver);
	cc.getCampaigns_BTN().click();
	cc.getCreateCampaign_BTN().click();
	cc.getCampaign_Name().sendKeys("smk");
	cc.getCampaign_Status().sendKeys("Active");
	cc.getTarget_Audience().sendKeys("");
	cc.getTarget_Size().sendKeys("10");
	Thread.sleep(3000);
	 }
	}