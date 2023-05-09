package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class NextBaseGlobalNZHomepage extends projectSpecificMethod {
	public NextBaseGlobalNZHomepage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public LoginPage ClickLoginSymbol() {
		WebElement ele1 = driver.findElement(By.xpath("//i[@class='fontello-icon icon-user']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new LoginPage(driver);
		}
	
	public FrontAndRearDashCamPage ClickSeeDashCam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-51f5e4eb-200e-42f1-93a9-f03665a308e0']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
	}
	public FrontAndRearDashCamPage ClickLearnmore() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-42062e60-3d1c-4851-a462-896f9bcdafdc']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
	}
	
	public PDPPage222GW ClickViewthedashcam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-314110e7-2e18-4b8c-a36f-6ab04d1c001e']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new PDPPage222GW(driver);
	}
	public AccessoriesCollectionPage ClickViewreardashcamdashcam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-85468244-e5a0-479f-82d2-97a6bd57e4a0']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	}
	public FrontAndRearDashCamPage ClickFrontAndRearDashCamMenu() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
	}
	
	
	public NextBaseGlobalNZHomepage ClickSerchButton() {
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
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	
	}
	public NextBaseGlobalNZHomepage ClickAssistance() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@aria-label='Asistencia']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		
}
	

	public AssistanceContactUs ClickContactUs() {
		WebElement ele1 = driver.findElement(By.xpath("//div[@aria-hidden='false']//div//div//div//a[@aria-label='Dash Cams'][normalize-space()='Contacto']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceContactUs(driver);
	}

	public EasySetUpPage ClickEasySetUpinstallguideGuide() {
		WebElement ele1 = driver.findElement(By.xpath("//div[contains(@class,'header-center1 centeralignitem')]//div[3]//div[1]//a[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new EasySetUpPage(driver);
	}
	public FrontAndRearDashCamPage ClickFooterDashcam() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
}
	public AssistanceProductSupport ClickFooterProductsupport() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@href='/mx/help-and-support/']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AssistanceProductSupport(driver);
}	
	
	public BussinessAndFleetDashCamPage ClickFooterFleet() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@href='/mx/business-fleet/']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new BussinessAndFleetDashCamPage(driver);
	}
	public AboutUs ClickFooterAboutus() {
		WebElement ele1 = driver.findElement(By.xpath("//a[@href='/mx/about/']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AboutUs(driver);	
	}

	public AssistanceProductSupport Clicksupport() {
		WebElement ele1 = driver.findElement(By.xpath("//div[@class='navigation-menu']//div[1]//div[1]//div[1]//div[1]//a[1]"));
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
		WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-85468244-e5a0-479f-82d2-97a6bd57e4a0']"));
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
	public NextBaseGlobalNZHomepage ClickStartArrowButton() {
		WebElement ele1 = driver.findElement(By.xpath("//i[@class='fa fa-angle-right']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
	}
	
	
	
	}
	
	
	
	
	
	
	

