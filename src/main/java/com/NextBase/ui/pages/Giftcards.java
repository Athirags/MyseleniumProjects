package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class Giftcards extends projectSpecificMethod {
	public Giftcards (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public Giftcards verifygiftcardpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Nextbase e-Gift Cards']")).isDisplayed();
		if (displayed) {
			System.out.println("egift card page is displayed");
		}
		return this;
		}
		
	
		
}
