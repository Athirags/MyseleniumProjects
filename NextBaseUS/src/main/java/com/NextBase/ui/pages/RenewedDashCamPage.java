package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class RenewedDashCamPage extends projectSpecificMethod {
	public RenewedDashCamPage () {
		
	}
public RenewedDashCamPage verifyRenewedDashCampageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Renewed Dash Cams']")).isDisplayed();
		if (displayed) {
			System.out.println("Renewed Dash cam page is displayed");
		}
		return this;
		}
		
public AccessoriesCollectionPage clickFooterAccessories() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Accessories']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new AccessoriesCollectionPage();
	}
		
		
}
