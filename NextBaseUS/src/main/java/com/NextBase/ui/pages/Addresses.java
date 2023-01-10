package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class Addresses extends projectSpecificMethod {
	public Addresses () {
		
	}
	
	public AddNewAddresses clickOnPlusButton() {
		WebElement ele3 = driver.findElement(By.xpath("//span[@class=\"address-symbol\"]"));
		driver.executeScript("arguments[0].click();", ele3);
		return new AddNewAddresses();
	}
		

}
