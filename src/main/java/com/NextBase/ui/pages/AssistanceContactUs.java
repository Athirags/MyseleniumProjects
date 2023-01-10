package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AssistanceContactUs extends projectSpecificMethod {
	public AssistanceContactUs (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public AssistanceContactUs VerifyContactUSPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Get in touch']")).isDisplayed();
		if (displayed) {
			System.out.println("ContactusPage is Displayed");
		}
		return this;
		}


	public DeliveryReturnsAndReplacemntpage clickFooterDelivery() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Delivery, Returns & Repairs']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new DeliveryReturnsAndReplacemntpage(driver);
		}















}