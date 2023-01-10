package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class LoginPage extends projectSpecificMethod {
	public LoginPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		
	
	
public LoginPage EnterUserName(String EmailID) {
	driver.findElement(By.xpath("//input[@id=\"login_email\"]")).sendKeys(EmailID);
	return this;
}

public LoginPage EnterPassword(String Password ) {
	driver.findElement(By.xpath("//input[@id=\"login_pass\"]")).sendKeys(Password);
	return this;
}

public Orders ClickLogin() {
	driver.findElement(By.xpath("//input[@class=\"button button--primary btn-black login-btn\"]")).click();
	return new Orders(driver);
}
public Register ClickRegister() {
	WebElement ele1 = driver.findElement(By.xpath("//p[@class='button button--primary btn-white login-btns']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new Register(driver);
	}
}
