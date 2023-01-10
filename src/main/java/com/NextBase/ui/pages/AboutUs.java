package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AboutUs extends projectSpecificMethod {
	public AboutUs (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public AboutUs VerifyAboutuspageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h3[normalize-space()='About Us']")).isDisplayed();
		if (displayed) 
			System.out.println("About us page is displayed");
		
		return this;
		}
	
	public NewsPage clickFooterNews() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='News']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NewsPage(driver);
		}
}
