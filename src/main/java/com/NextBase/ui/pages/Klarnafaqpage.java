package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Klarnafaqpage extends projectSpecificMethod {
	public Klarnafaqpage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public Klarnafaqpage Verifyklarnafaqpageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Klarna FAQs']")).isDisplayed();
		if (displayed) {
			System.out.println("klarna faq page is displayed");
		}
		return this;
		}
	
	
}
