package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GWSienna extends projectSpecificMethod {
	public PDPPage622GWSienna (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public PDPPage622GWSienna verifyPDPPage622GWSiennaisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='New622GW SiennaLimited Edition']")).isDisplayed();
		if (displayed) {
			System.out.println("622GW Sienna PDP Page is displayed ");
		}
		return this;
		}
public NextBaseGlobalNZHomepage clicknextbasehomepagebutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", ele1);
		return new NextBaseGlobalNZHomepage(driver);
		}
	
		
}

	
	

