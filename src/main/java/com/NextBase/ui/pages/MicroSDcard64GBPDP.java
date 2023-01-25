package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class MicroSDcard64GBPDP extends projectSpecificMethod {
	public MicroSDcard64GBPDP (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		
		public MicroSDcard64GBPDP verifyMicroSDcard64GBPDPPageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//h1[@class='productView-title nb-heading-gradiant classyunicodedone']")).isDisplayed();
			if (displayed) {
				System.out.println("MicroSDcard64GBPDP Page  is Displayed");
			}
			return this;
			}	
		
		
	
		
}