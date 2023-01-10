package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Orders extends projectSpecificMethod {
	public Orders (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public Addresses clickOnAddresses() {
	driver.findElement(By.xpath("//a[text()=\"Addresses\"]")).click();
	return new Addresses(driver);
	}

	
	
}
