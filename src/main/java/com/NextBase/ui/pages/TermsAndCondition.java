package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class TermsAndCondition extends projectSpecificMethod {
	public TermsAndCondition (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public TermsAndCondition VerifyTermsandconditionpageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("(//h1[@class='classyunicodedone'])[2]")).isDisplayed();
		if (displayed) 
			System.out.println("Terms And Condition Page is displayed");
		
		return this;
		}
	
	public nationaldashcamSafetyPortal clicknationalDashcamsafetyportalpage() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='National Dash Cam Safety Portal']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new nationaldashcamSafetyPortal(driver);
		}
			
}
