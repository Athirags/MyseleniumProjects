package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Automativedealership extends projectSpecificMethod {
	public Automativedealership (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public Automativedealership VerifyAutomativedealershippageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//b[normalize-space()='Automotive Dealership Solutions']")).isDisplayed();
		if (displayed) {
			System.out.println("Automative delarship page is displayed");
		}
		return this;
		}
	
}