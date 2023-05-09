package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class VideoUploadPage extends projectSpecificMethod {
	public VideoUploadPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public VideoUploadPage VerifyVideoUploadPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[contains(text(),'We’d love to see your videos')]")).isDisplayed();
		if (displayed) {
			System.out.println("Video Upload page is displayed");
		}
		return this;
		}
	
	public NextBaseGlobalNZHomepage clicknextpagehomepage() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NextBaseGlobalNZHomepage(driver);
		}
}
