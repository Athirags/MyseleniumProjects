package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class DeliveryReturnsAndReplacemntpage extends projectSpecificMethod {
	public DeliveryReturnsAndReplacemntpage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public DeliveryReturnsAndReplacemntpage VerifyDeliveryPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//b[normalize-space()='Delivery, Returns & Repairs']")).isDisplayed();
		if (displayed) {
			System.out.println("Delivery,Returns and Replacement page is displayed");
		}
		return this;
		}


	public WarrantyInformationPage clickFooterWarrantyInformation() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Warranty Information']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new WarrantyInformationPage(driver);
		}















}