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
	public CartPage clickCheckoutButtonforpopup() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Check out']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  this;
		}
	
	public CartPage Verify222dashcamwithrearcampopupmessageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//div[@id='swal2-html-container']//li[@class='content-here']")).isDisplayed();
		 if (displayed) {
			
		}
			System.out.println("222 Dashcam is not compatible with rear/cabin view cam");
		
		
		return this;
		}
	public CartPage clickcancelpopup() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//button[@class='swal2-cancel swal2-styled']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CartPage clickcontinuepopup() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//button[@class='sweet-ok']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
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
	
	public FrontAndRearDashCamPage clickFrontAndRearCam() {
		WebElement ele1 = driver.findElement(By.xpath("/html/body/header[1]/div[1]/div/div/div[2]/div/nav/ul[1]/li[4]"));
		
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
	
}
