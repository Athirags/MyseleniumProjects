package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CompareProductPage extends projectSpecificMethod {
	public CompareProductPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public CompareProductPage Verify622GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'622GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("selected 622GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	public CompareProductPage click522GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[normalize-space()='522GW']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify522GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'522GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 522GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	
	public CompareProductPage click322GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[normalize-space()='322GW']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify322GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'322GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 322GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	public CompareProductPage click322GwcloseButton() throws InterruptedException {
	
		WebElement ele1 = driver.findElement(By.xpath("(//a[@class=\"compareTable-removeProduct dash-close-btn\"])[3]"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	
	public PDPPage622GW click622GwLearnMore() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//a[contains(text(),'Learn more')])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new PDPPage622GW(driver);
		}
	
	public CompareProductPage verifyCompareProductPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Compare products']")).isDisplayed();
		if (displayed) {
			System.out.println("CompareProductPageisDisplayed");
		}
		return this;
		}
	
public ExclusiveOffersPage clickFooterExclusiveOffers() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@href='/exclusive-offers/']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new ExclusiveOffersPage(driver);
		}
	
	
	
}