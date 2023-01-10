package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class NextBaseusHomepage extends projectSpecificMethod {
	public NextBaseusHomepage () {
		}
	
	public LoginPage ClickLoginSymbol() {
		WebElement ele1 = driver.findElement(By.xpath("//i[@class='fontello-icon icon-user']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new LoginPage();
		}
	
	public FrontAndRearDashCamPage ClickSeeDashCam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-51f5e4eb-200e-42f1-93a9-f03665a308e0']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage();
	}
	public FrontAndRearDashCamPage ClickFrontAndRearDashCamMenu() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage();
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
		return new SerchPage();	
	
	}	
	public ExclusiveOffersPage ClickExclusiveOffers() {
		WebElement ele1 = driver.findElement(By.xpath("(//a[@aria-label='Exclusive Offers'][normalize-space()='Exclusive Offers'])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new ExclusiveOffersPage();
	
	}
	public AccessoriesCollectionPage ClickAccessoriesAndParts() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories & Parts'][normalize-space()='Accessories & Parts']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage();
	
	}
	public NextBaseusHomepage ClickAssistance() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@aria-label='Assistance']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		
}
	

	public AssistanceContactUs ClickContactUs() {
		WebElement ele1 = driver.findElement(By.xpath("//a[contains(@class,'navPage-subMenu-action navPages-action dropdown-item classyunicodedone')][normalize-space()='Contact Us']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceContactUs();
	}

	public EasySetUpPage ClickEasySetUpGuide() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Easy Setup Guide'][normalize-space()='Easy Setup Guide']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new EasySetUpPage();
	}
	public FrontAndRearDashCamPage ClickFooterDashcam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage();
}
	public AssistanceProductSupport ClickFooterProductsupport() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Product Support']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceProductSupport();
}	
	
	
	
	public BussinessAndFleetDashCamPage ClickFooterFleet() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Fleet']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new BussinessAndFleetDashCamPage();
	
	
	
	}
	public AboutUs ClickFooterAboutus() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='About Us']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AboutUs();	
	}

	public AssistanceProductSupport Clicksupport() {
		WebElement ele1 = driver.findElement(By.xpath("//a[contains(@class,'navPage-subMenu-action navPages-action dropdown-item classyunicodedone')][normalize-space()='Support']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceProductSupport();	
	}
	}
	
	
	
	
	
	
	

