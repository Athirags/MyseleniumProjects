package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class RearWindowCampdp extends projectSpecificMethod {
	public RearWindowCampdp (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public RearWindowCampdp VerifyRearWindowCamPDPPageisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//span[@data-shg-product-target='product-title']")).isDisplayed();
		if (displayed) 
			System.out.println("RearWindowCamPDPPageisdisplayed");
		
		return this;
		}
	public CartPage clickRearWindowCamAddToCart() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-3ed91c98-fc70-4311-8dfa-9a2b6470fc02-atc-btn-wrapper']//a[@id='s-3ed91c98-fc70-4311-8dfa-9a2b6470fc02']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new CartPage(driver);
		}
	
	public AccessoriesCollectionPage clickAccessories() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories'][normalize-space()='Accessories']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
		}
	public RearWindowCampdp clickrearwindowcameraimages() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@class='row adtn-image']//div[2]//span[1]//img[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public RearWindowCampdp Verifyrearwindowcameraimagesisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//img[contains(@class,'shogun-image')])[1]")).isDisplayed();
		if (displayed) 
			System.out.println("RearWindowCamnewImagesisdisplayed");
		
		return this;
		}
	
}