package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class TermsAndCondition extends projectSpecificMethod {
	public TermsAndCondition () {
		
	}
	
	public TermsAndCondition VerifyTermsandconditionpageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Terms and Conditions']")).isDisplayed();
		if (displayed) 
			System.out.println("Terms And Condition Page is displayed");
		
		return this;
		}
	
	
}
