package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import com.NextBase.ui.base.projectSpecificMethod;

public class Orders extends projectSpecificMethod {
	public Orders () {
		
	}
	
public Addresses clickOnAddresses() {
	driver.findElement(By.xpath("//a[text()=\"Addresses\"]")).click();
	return new Addresses();
	}

	
	
}
