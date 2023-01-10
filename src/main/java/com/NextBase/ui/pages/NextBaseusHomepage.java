package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class NextBaseusHomepage extends projectSpecificMethod {
	public NextBaseusHomepage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public LoginPage ClickLoginSymbol() {
		WebElement ele1 = driver.findElement(By.xpath("//i[@class='fontello-icon icon-user']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new LoginPage(driver);
		}
	
	public FrontAndRearDashCamPage ClickSeeDashCam() {
		WebElement ele1 = driver.findElement(By.xpath("(//a[normalize-space()='See Dash Cams'])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
	}
	public FrontAndRearDashCamPage ClickFrontAndRearDashCamMenu() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
	}
	
	public NextBaseusHomepage ClickSerchButton() {
		WebElement ele1 = driver.findElement(By.xpath("//button[@id='quick-search-expand']"));
		driver.executeScript("arguments[0].click();", ele1);
		
		return this;
	}
	
	public SerchPage Enteritem() {
		WebElement ele1 = driver.findElement(By.xpath("//input[@id='nav-quick-search']"));
		 ele1.sendKeys("522gw");
		ele1.sendKeys(Keys.ENTER);
		return new SerchPage(driver);	
	
	}	
	public ExclusiveOffersPage ClickExclusiveOffers() {
		WebElement ele1 = driver.findElement(By.xpath("(//a[@aria-label='Exclusive Offers'][normalize-space()='Exclusive Offers'])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new ExclusiveOffersPage(driver);
	
	}
	public AccessoriesCollectionPage ClickAccessories() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories'][normalize-space()='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	
	}
	public NextBaseusHomepage ClickAssistance() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@aria-label='Assistance']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		
}
	

	public AssistanceContactUs ClickContactUs() {
		WebElement ele1 = driver.findElement(By.xpath("//a[contains(@class,'navPage-subMenu-action navPages-action dropdown-item classyunicodedone')][normalize-space()='Contact Us']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceContactUs(driver);
	}

	public EasySetUpPage ClickEasySetUpinstallguideGuide() {
		WebElement ele1 = driver.findElement(By.xpath("(//a[contains(@class,'navPage-subMenu-action navPages-action dropdown-item classyunicodedone')][normalize-space()='Setup Install Guide'])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new EasySetUpPage(driver);
	}
	public FrontAndRearDashCamPage ClickFooterDashcam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
}
	public AssistanceProductSupport ClickFooterProductsupport() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Product Support']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceProductSupport(driver);
}	
	
	
	
	public BussinessAndFleetDashCamPage ClickFooterFleet() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Fleet']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new BussinessAndFleetDashCamPage(driver);
	
	
	
	}
	public AboutUs ClickFooterAboutus() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='About Us']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AboutUs(driver);	
	}

	public AssistanceProductSupport Clicksupport() {
		WebElement ele1 = driver.findElement(By.xpath("//a[contains(@class,'navPage-subMenu-action navPages-action dropdown-item classyunicodedone')][normalize-space()='Support']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceProductSupport(driver);	
	}
	}
	
	
	
	
	
	
	

