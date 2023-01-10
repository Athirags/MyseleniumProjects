package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CartPage extends projectSpecificMethod {
	public CartPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	
	public CartPage clickplusbutton() throws InterruptedException {
		Thread.sleep(3000);
		WebElement findElement3 = driver.findElement(By.xpath("//button[@class=\"button button--icon cartinc\"]"));
		driver.executeScript("arguments[0].click();", findElement3);
		return this;
		}
	public CartPage clickremoveButton() {
		WebElement element = driver.findElement(By.xpath("//button[@aria-label='Remove 522GW Dash Cam from cart']"));
		driver.executeScript("arguments[0].click();",element);
		return this;
		}
	
	public CartPage clickConfirmOkButton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@class='swal2-confirm button'])[1]"));
		driver.executeScript("arguments[0].click();",findElement);
		return this;
		}
	public CheckoutPage clickCheckoutButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Check out']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new CheckoutPage(driver);
		}
	public CartPage clickUpgradeButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//button[normalize-space()='Upgrade']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CartPage VerifyProductIsUpgrade() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//a[normalize-space()='522GW Dash Cam']")).isDisplayed();
		if (displayed) 
			System.out.println("The Selected product is upgraded");
		
		return this;
		}
	public AccessoriesCollectionPage ClickAccessories() {
		WebElement ele1 = driver.findElement(By.xpath("(//a[@aria-label='Accessories'][normalize-space()='Accessories'])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage(driver);
	
	}
	
}
