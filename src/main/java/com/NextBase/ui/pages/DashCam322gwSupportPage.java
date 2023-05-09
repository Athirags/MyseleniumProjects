package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCam322gwSupportPage extends projectSpecificMethod {
	public DashCam322gwSupportPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public NextBaseGlobalNZHomepage verifyDashCam322gwSupportPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[@class='zn-heading classyunicodedone']//b")).isDisplayed();
		if (displayed) 
			System.out.println("122GWDashcamSupportpageisDisplayed ");
		
		return new NextBaseGlobalNZHomepage(driver);
		}
	
	
	
		
}
