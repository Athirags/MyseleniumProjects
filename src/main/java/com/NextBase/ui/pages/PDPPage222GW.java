package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage222GW extends projectSpecificMethod {
	public PDPPage222GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage222GW verifyPDPPage222GWPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='Stay Sharp']")).isDisplayed();
		if (displayed) 
			System.out.println("PDPPage222GWPageisDisplayed ");
		
		return this;
		}

	public NextBaseukHomepage clicknextbaseukHomepage() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NextBaseukHomepage(driver);
		}
	public AddToCart click222GWBuybutton() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new AddToCart(driver);
		}	
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
}
