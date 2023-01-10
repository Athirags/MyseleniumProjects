package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class DriversClub extends projectSpecificMethod {
	public DriversClub (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public DriversClub VerifyDriversClubpageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Drivers Club']")).isDisplayed();
		if (displayed) {
			System.out.println("Drivers club page is displayed");
		}
		return this;
		}
	
	public FooterPrivacyPolicy clickFooterPrivacyPolicy() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Privacy Policy']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new FooterPrivacyPolicy(driver);
		}
}
