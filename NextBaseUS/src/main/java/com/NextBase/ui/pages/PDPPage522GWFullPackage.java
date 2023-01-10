package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage522GWFullPackage extends projectSpecificMethod {
	public PDPPage522GWFullPackage () {
		
	}
	
	public PDPPage522GWFullPackage verify522GWfullpackagePDPpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("(//p[contains(@class,'createcs')])[1]")).isDisplayed();
		if (displayed) 
			System.out.println("522GWfullpackagePDPpageisDisplayed");
		
		return this;
		}

	public CartPage click522GWFullPackagepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new CartPage();
		}
		
}
