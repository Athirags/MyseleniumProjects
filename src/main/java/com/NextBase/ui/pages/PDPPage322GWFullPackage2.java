package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage322GWFullPackage2 extends projectSpecificMethod {
	public PDPPage322GWFullPackage2 (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage322GWFullPackage2 Verify322GWFullPackagePageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'createcs')]")).isDisplayed();
		if (displayed) 
			System.out.println("322GWFullPackagePDPPageisDisplayed ");
		
		return this;
		}

	public iframe click322GWfullpackagepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new iframe(driver);
		}
	public ExclusiveOffersPage clickexclusiveOffersPage() {
		WebElement findElement = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Exclusive Offers']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new ExclusiveOffersPage(driver);
		}
		
}
