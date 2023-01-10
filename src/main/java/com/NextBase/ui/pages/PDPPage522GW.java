package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage522GW extends projectSpecificMethod {
	public PDPPage522GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public PDPPage522GW verify522GWPDPpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='Easy on the eyes. Easy to use.']")).isDisplayed();
		if (displayed) {
			System.out.println("522GW PDP Page is displayed ");
		}
		return this;
		}
public SpecificationPage clickSpecificationof522GW() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//div[contains(text(),'Specification')])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new SpecificationPage(driver);
		}
	
		
}
