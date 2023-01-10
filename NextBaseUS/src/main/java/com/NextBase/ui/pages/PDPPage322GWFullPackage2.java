package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage322GWFullPackage2 extends projectSpecificMethod {
	public PDPPage322GWFullPackage2 () {
		
	}
	
	public PDPPage322GWFullPackage2 Verify322GWFullPackagePageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'createcs')]")).isDisplayed();
		if (displayed) 
			System.out.println("322GWFullPackagePDPPageisDisplayed ");
		
		return this;
		}

	public CartPage click322GWfullpackagepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new CartPage();
		}
		
}
