package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCam622gwSupportPage extends projectSpecificMethod {
	public DashCam622gwSupportPage(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public NextBaseukHomepage verifyDashCam622gwSupportPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//b[normalize-space()='622GW Dash Cam Support']")).isDisplayed();
		if (displayed) 
			System.out.println("622GWDashcamSupportpageisDisplayed ");
		
		return new NextBaseukHomepage(driver);
		}
	
	
	
		
}
