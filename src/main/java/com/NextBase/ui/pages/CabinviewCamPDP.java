package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CabinviewCamPDP extends projectSpecificMethod {
	public CabinviewCamPDP (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public CabinviewCamPDP VerifyCabinviewCamPDPPageisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//span[@data-shg-product-target='product-title']")).isDisplayed();
		if (displayed) 
			System.out.println("CabinviewCamPDPPageisdisplayed");
		
		return this;
		}
	public AccessoriesCollectionPage ClickAccessories() throws InterruptedException {
		Thread.sleep(6000);
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	
	}
	public CartPage clickCabinViewCamAddToCart() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-427eb2ea-4668-4a8b-9307-5fa1f2ec914e-atc-btn-wrapper']//a[@id='s-427eb2ea-4668-4a8b-9307-5fa1f2ec914e']"));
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