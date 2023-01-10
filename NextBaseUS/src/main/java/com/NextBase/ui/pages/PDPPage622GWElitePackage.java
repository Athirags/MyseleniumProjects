package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GWElitePackage extends projectSpecificMethod {
	public PDPPage622GWElitePackage () {
		
	}
	
	public PDPPage622GWElitePackage verifyElitePackageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'createcs')]")).isDisplayed();
		if (displayed) 
			System.out.println("622GWElitepageisDisplayed");
		
		return this;
		}
	public CartPage click622GWElitepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new CartPage();
		}
	
		
}
