package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage422GWFullPackage extends projectSpecificMethod {
	public PDPPage422GWFullPackage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public PDPPage422GWFullPackage verify422GWfullpackagePDPpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//a[normalize-space()='422GW Dash Cam']")).isDisplayed();
		if (displayed) 
			System.out.println("422GWfullpackagePDPpageisDisplayed ");
		
		return this;
		}
	
	public iframe click422GWElitepagebuybutton() {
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

