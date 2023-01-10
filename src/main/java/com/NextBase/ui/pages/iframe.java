package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class iframe extends projectSpecificMethod {
	public iframe (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	 public CartPage clickadd() throws InterruptedException {
		// WebElement frame1 = driver.findElement(By.xpath("//iframe[@id=\"VideoWorker-0\"]"));
		// WebElement frame2 = driver.findElement(By.xpath("//iframe[@id=\"VideoWorker-1\"]"));
		// WebElement frame3 = driver.findElement(By.xpath("//iframe[@id=\"VideoWorker-2\"]"));
		// WebElement frame4 = driver.findElement(By.xpath("//iframe[@class='shogun-video-embed ']"));
		 WebElement frame5 = driver.findElement(By.xpath("//iframe[@class='home-fitting-popup iframepopup']"));
		// driver.switchTo().frame(frame1);
		// driver.switchTo().frame(frame2);
	 //driver.switchTo().frame(frame3);
	// driver.switchTo().frame(frame4);
	driver.switchTo().frame(frame5);
 
	WebElement findElement = driver.findElement(By.xpath("//div[contains(text(),'ADD')]"));//Open this page //now run
	driver.executeScript("arguments[0].click();", findElement);
	
	WebElement findElement1 = driver.findElement(By.xpath("//input[@class='textfield input']"));
	findElement1.sendKeys("12");
	WebElement findElement4 = driver.findElement(By.xpath("(//button[@class='add-to-cart-btn-popup'])//p"));
	driver.executeScript("arguments[0].click();",findElement4);
	driver.switchTo().defaultContent();
	return new CartPage(driver);
	}	
	














}