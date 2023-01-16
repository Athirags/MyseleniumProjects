package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AccessoriesCollectionPage extends projectSpecificMethod {
	public AccessoriesCollectionPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public RearWindowCampdp ClickRearWindowCamViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-c60ae770-6b82-4618-82c5-c858996d18d4']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearWindowCampdp(driver);
	}
public RearViewCameraPDP ClickRearViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-f28e03cc-bd46-43ab-867e-c7dd8d8aa474']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearViewCameraPDP(driver);
	}
public CabinviewCamPDP ClickCabinViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-70837a2f-20d1-45cc-9a44-20075f511551']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CabinviewCamPDP(driver);
	}
public CartPage ClickCabinViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-6b7109e8-611f-4350-a1a6-9f05a53fd265-atc-btn-wrapper']//a[@id='s-6b7109e8-611f-4350-a1a6-9f05a53fd265']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearWindowCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-81773d70-4528-497b-88b6-c7aa90ee154a-atc-btn-wrapper']//a[@id='s-81773d70-4528-497b-88b6-c7aa90ee154a']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-bfca0ba0-e15b-46d3-a611-80bf6ab27d71-atc-btn-wrapper']//a[@id='s-bfca0ba0-e15b-46d3-a611-80bf6ab27d71']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage Click32GBMicroSDcardAddtoCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@class='addtocart_zeno'][normalize-space()='Add to cart'])[3]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}

public CartPage ClickgoandpromountAddtoCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@class='addtocart_zeno'][normalize-space()='Add to cart'])[7]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}


public CartPage ClickAdhesivePlateAddtoCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//div[@class=\"zn-product-cart-button zen_add_to_bag \"])[12]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}

public CartPage ClickRearWindowCableAddtoCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@class='addtocart_zeno'][normalize-space()='Add to Bag'])[15]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}

public CartPage ClickPryingtoolAddtoCart() {
	WebElement ele1 = driver.findElement(By.xpath(""));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}

public AccessoriesCollectionPage verifyAccessoriesCollectionPageisDisplayed() throws InterruptedException {
	
	boolean displayed = driver.findElement(By.xpath("//h3[normalize-space()='Top sellers']")).isDisplayed();
	if (displayed) {
		System.out.println("Accessories collection page is displayed");
	}
	return this;
	}

public CompareProductPage ClickonFooterCompareProducts() {
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Compare Products']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CompareProductPage(driver);
	}


















}