package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

import com.NextBase.ui.base.projectSpecificMethod;

public class AddNewAddresses extends projectSpecificMethod {
	public AddNewAddresses(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public AddNewAddresses EnterFirstName(String Name) {
	driver.findElement(By.xpath("//input[@id=\"FormField_4_input\"]")).sendKeys(Name);
	return this;
	}
public AddNewAddresses EnterLastName(String LastName) {
	driver.findElement(By.xpath("//input[@id=\"FormField_5_input\"]")).sendKeys(LastName);
	return this;
}
public AddNewAddresses EnterCompanyName(String CompanyName) {
	driver.findElement(By.xpath("//input[@id=\"FormField_6_input\"]")).sendKeys(CompanyName);
	return this;
}
public AddNewAddresses EnterPhoneNumber(String PhoneNumber) {
	driver.findElement(By.xpath("//input[@id=\"FormField_7_input\"]")).sendKeys(PhoneNumber);	
	return this;
}
public AddNewAddresses EnterAddressLine1(String Addressline1 ) {
	driver.findElement(By.xpath("//input[@id=\"FormField_8_input\"]")).sendKeys(Addressline1);
	return this;
}
public AddNewAddresses EnterAddressLine2(String Addressline2) {
	driver.findElement(By.xpath("//input[@id=\"FormField_9_input\"]")).sendKeys(Addressline2);
	return this;
}
public AddNewAddresses EnterCity(String city) {
	driver.findElement(By.xpath("//input[@id=\"FormField_10_input\"]")).sendKeys(city);
	return this;
}
public AddNewAddresses SelectCountry() {
	WebElement select = driver.findElement(By.xpath("//select[@id=\"FormField_11_select\"]"));
	select.sendKeys("india");
	return this;
}

public AddNewAddresses SelectState() throws InterruptedException {
	Thread.sleep(3000);
	WebElement Kerala = driver.findElement(By.xpath("//select[@id='FormField_12_input']"));
	Kerala.sendKeys("kerala");
		return this;
}
public AddNewAddresses EnterPostCode(String pincode) {
	driver.findElement(By.xpath("//input[@id=\"FormField_13_input\"]")).sendKeys(pincode);
	return this;
}
public Addresses ClickSave() {
	WebElement ele4 = driver.findElement(By.xpath("//input[@class=\"button button--primary\"]"));
	driver.executeScript("arguments[0].click();", ele4);
	return new Addresses(driver);
}
}
