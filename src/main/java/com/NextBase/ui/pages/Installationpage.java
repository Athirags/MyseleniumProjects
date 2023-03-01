package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Installationpage extends projectSpecificMethod {
	public Installationpage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public Installationpage verify622GWinstallationpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-dfe1bf1b-2955-41f9-b662-01079e367f11']//h3[@class='classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("622 GW installation page is displayed");
		}
		return this;
		}
		
	
		
}
