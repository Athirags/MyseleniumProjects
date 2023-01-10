package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCam622gwSupportPage extends projectSpecificMethod {
	public DashCam622gwSupportPage () {
		
	}
	
	public NextBaseusHomepage verifyDashCam622gwSupportPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='znid-868833939123']//b[1]")).isDisplayed();
		if (displayed) 
			System.out.println("622GWDashcamSupportpageisDisplayed ");
		
		return new NextBaseusHomepage();
		}
	
	
	
		
}
