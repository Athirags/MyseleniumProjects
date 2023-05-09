package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage222GW extends projectSpecificMethod {
	public PDPPage222GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage222GW verifyPDPPage222GWPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-a0cd9b06-1a8c-488a-9c10-45f883be7594']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) 
			System.out.println("PDPPage222GWPageisDisplayed ");
		
		return this;
		}

	public NextBaseGlobalNZHomepage clicknextbaseukHomepage() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NextBaseGlobalNZHomepage(driver);
		}
	public PDPPage222GW click222GWHOWToBuybutton() throws InterruptedException {
		Thread.sleep(6000);
		WebElement findElement = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}	
	public PDPPage222GW clickRepcoRetailerframe() throws InterruptedException {
		//WebDriver frame6 = driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='addtocartpopup']']")));
		Thread.sleep(3000);
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='addtocartpopup']"));
		driver.switchTo().frame(frame);
		return this;
		}
	public RepcoPage clickRepcoRetailerButton() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Repco']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  new RepcoPage(driver);
	}
	public RepcoPage clickmercadolibreButton() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Mercado Libre']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  new RepcoPage(driver);
	}
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
}
