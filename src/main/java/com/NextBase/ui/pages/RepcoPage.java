package com.NextBase.ui.pages;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class RepcoPage extends projectSpecificMethod {
	public RepcoPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}

		public RepcoPage VerifyRepcoRetailerPageisDisplayed() {
			boolean displayed = driver.findElement(By.xpath("(//div[@class=\"yCmsComponent yComponentWrapper\"])[2]")).isDisplayed();
			if (displayed) 
			System.out.println("Repco retailer page is displayed");	
			
			return this;
			}	
		
			
		
		
	
}
