package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class RearViewCameraPDP extends projectSpecificMethod {
	public RearViewCameraPDP (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public RearViewCameraPDP VerifyRearViewCameraPDPageisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//span[@data-shg-product-target='product-title']")).isDisplayed();
		if (displayed) 
			System.out.println("RearViewCameraPDPPageisdisplayed");
		
		return this;
		}
	public AccessoriesCollectionPage ClickAccessories() throws InterruptedException {
		Thread.sleep(6000);
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	
	}
	public CartPage clickRearViewCamAddToCart() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-1fad19a4-8d57-45f6-ae13-bc38c5636033-atc-btn-wrapper']//a[@id='s-1fad19a4-8d57-45f6-ae13-bc38c5636033']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new CartPage(driver);
		}
	
	public AccessoriesCollectionPage clickAccessories() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
		}
}