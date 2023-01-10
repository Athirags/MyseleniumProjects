package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class nationaldashcamSafetyPortal extends projectSpecificMethod {
	public nationaldashcamSafetyPortal (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		
		public nationaldashcamSafetyPortal verifysafetyportalPageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Captured an incident on your dash cam?']")).isDisplayed();
			if (displayed) {
				System.out.println("National dashcam safety portal Page is Displayed");
			}
			return this;
			}	
		
		
	
		
}