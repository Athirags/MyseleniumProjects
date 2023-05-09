package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class RegisterWarranty extends projectSpecificMethod {
	public RegisterWarranty (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public RegisterWarranty VerifyRegisterWarrantyPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[@class='zn-heading classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("Register WarrantyPage is displayed");
		}
		return this;
		}
	public Klarnafaqpage clickklarnafaq() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Klarna FAQs']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new Klarnafaqpage(driver);
		}
	
}
