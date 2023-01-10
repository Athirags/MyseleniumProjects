package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AccessoriesCollectionPage extends projectSpecificMethod {
	public AccessoriesCollectionPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public RearWindowCampdp ClickRearWindowCamViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-ddeeff44-078c-430e-bcc7-dfc437c38934']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearWindowCampdp(driver);
	}
public RearViewCameraPDP ClickRearViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-f6a43583-feae-4885-92bd-bf45043f7e1a']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearViewCameraPDP(driver);
	}
public CabinviewCamPDP ClickCabinViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-5304301c-cb0f-4caa-8da9-3ee36fe5d21b']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CabinviewCamPDP(driver);
	}
public CartPage ClickCabinViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@id='s-63fcaa4b-7bf9-406c-9700-b6c4504a70e4'])[2]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearWindowCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@id='s-59ecee0a-2336-4843-9245-248e9262752b'])[2]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@id='s-a3f6625e-a9a8-4105-96af-2702fb5ed134'])[2]"));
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