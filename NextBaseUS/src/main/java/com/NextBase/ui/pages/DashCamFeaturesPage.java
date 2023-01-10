package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCamFeaturesPage extends projectSpecificMethod {
	public DashCamFeaturesPage () {
		
	}
		
		public DashCamFeaturesPage verifyDashCamFeaturesPageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='Dash Cam Features']")).isDisplayed();
			if (displayed) {
				System.out.println("DashCam FeaturesPage is Displayed");
			}
			return this;
			}	
		
		
		
		
		
}