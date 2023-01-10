package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class RegisterWarranty extends projectSpecificMethod {
	public RegisterWarranty () {
		
	}
	
	public RegisterWarranty VerifyRegisterWarrantyPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Register Warranty']")).isDisplayed();
		if (displayed) {
			System.out.println("Register WarrantyPage is displayed");
		}
		return this;
		}
	
	
}
