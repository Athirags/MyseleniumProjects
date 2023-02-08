package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class NextBaseukHomepage extends projectSpecificMethod {
	public NextBaseukHomepage (RemoteWebDriver inWardDriver) {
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
	
	
	public NextBaseukHomepage ClickSerchButton() {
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
	public NextBaseukHomepage ClickAssistance() {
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
	public ExclusiveOffersPage ClickStartshopping() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-6a8662a8-67b4-49c2-8219-29331e215671']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new ExclusiveOffersPage(driver);
	}
	public RenewedDashCamPage ClickseeRenewdDashCam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-671987b3-4975-4d25-8300-9810515e8572']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new RenewedDashCamPage(driver);
	}
	public PDPPage622GWElitePackage Clickshopnow() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-311756fc-c182-48d9-8345-68f2e16ba6bb']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new PDPPage622GWElitePackage(driver);
	}
	public PDPPage222GW Click222DashcamBuynow() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-5ac6e540-000c-4f8f-a702-911026830610']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new PDPPage222GW(driver);
	}
	public AccessoriesCollectionPage ClickViewRearDashCam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-753081f4-1c97-418b-b968-700b14d6942e']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	}
	public InsurancePage ClickLearnMore() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-f9e79bc1-de9c-4f6e-b557-6cc58ca3aef6']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new InsurancePage(driver);
	}
	public VideoUploadPage ClickShareYourVideos() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-600b9d08-2cfb-4ce5-a1f0-660146935e23']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new VideoUploadPage(driver);
	}
	public NextBaseukHomepage ClickStartArrowButton() {
		WebElement ele1 = driver.findElement(By.xpath("//i[@class='fa fa-angle-right']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
	}
	
	
	
	}
	
	
	
	
	
	
	

