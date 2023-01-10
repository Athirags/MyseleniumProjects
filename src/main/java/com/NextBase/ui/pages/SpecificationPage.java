package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class SpecificationPage extends projectSpecificMethod {
	public SpecificationPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public SpecificationPage verify522GWSpecificationpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='At a glance']")).isDisplayed();
		if (displayed) {
			System.out.println("522GW Specification Page is displayed ");
		}
		return this;
		}
	
public AddToCart click522GWBuybuttoninPDPpage() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("(//a[@id='buyNow'])[2]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new AddToCart(driver);
	}
		
	
		
}
