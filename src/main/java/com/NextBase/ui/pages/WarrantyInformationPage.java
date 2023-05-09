package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class WarrantyInformationPage extends projectSpecificMethod {
	public WarrantyInformationPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public WarrantyInformationPage VerifyWarrantyInformationPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//div[@class='zn-element zn-lg']//h1[@class='classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("Warranty Information Page is dsiplayed");
		}
		return this;
		}
	
	public RegisterWarranty clickFooterRegisterwarranty() {
		WebElement findElement = driver.findElement(By.xpath("//a[@href='/mx/help-and-support/warranty/']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new RegisterWarranty(driver);
		}
}
