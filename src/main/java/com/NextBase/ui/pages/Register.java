package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Register extends projectSpecificMethod {
	public Register (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public Register EnterName() {
	driver.findElement(By.xpath("//input[@id='myInput']")).sendKeys("Dan");
	return this;
	}

public Register EnterLastName() {
	driver.findElement(By.xpath("//input[@id='customerlastname']")).sendKeys("Dan");
	return this;
	}
public Register EnterEmail() {
	driver.findElement(By.xpath("//input[@id='customeremail']")).sendKeys("athiravcew@gmail.com");
	return this;
	}	

public Register EnterPassword() {
	driver.findElement(By.xpath("//input[@id='customerpassword']")).sendKeys("Password1@");
	return this;
	}	
public Register Clicktickbutton1() {
	driver.findElement(By.xpath("//input[@id='vehicle1']"));
	return this;
	}	
public Register Clicktickbutton2() {
	driver.findElement(By.xpath("//input[@id='newsletter']"));
	return this;
	}
public Register Clicktickbutton3() {
	driver.findElement(By.xpath("//input[@id='TermsConditions']"));
	return this;
	}
}
