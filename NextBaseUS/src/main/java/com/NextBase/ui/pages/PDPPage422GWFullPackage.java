package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage422GWFullPackage extends projectSpecificMethod {
	public PDPPage422GWFullPackage () {
		
	}
	
	public PDPPage422GWFullPackage verify422GWfullpackagePDPpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[normalize-space()='More than just a Dash Cam']")).isDisplayed();
		if (displayed) 
			System.out.println("422GWfullpackagePDPpageisDisplayed ");
		
		return this;
		}
	
	public CartPage click422GWElitepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new CartPage();
		}
	
		
}
