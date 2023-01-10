package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GWElitePackage extends projectSpecificMethod {
	public PDPPage622GWElitePackage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public PDPPage622GWElitePackage verifyElitePackageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'createcs')]")).isDisplayed();
		if (displayed) 
			System.out.println("622GWElitepageisDisplayed");
		
		return this;
		}
	public iframe click622GWElitepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new iframe(driver);
		}
	
		
}
