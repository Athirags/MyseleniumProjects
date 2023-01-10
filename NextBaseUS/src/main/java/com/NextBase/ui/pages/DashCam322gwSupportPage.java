package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCam322gwSupportPage extends projectSpecificMethod {
	public DashCam322gwSupportPage () {
		
	}
	
	public NextBaseusHomepage verifyDashCam322gwSupportPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[@class='zn-heading classyunicodedone']")).isDisplayed();
		if (displayed) 
			System.out.println("322GWDashcamSupportpageisDisplayed ");
		
		return new NextBaseusHomepage();
		}
	
	
	
		
}
