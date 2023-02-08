package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AccessoriesCollectionPage extends projectSpecificMethod {
	public AccessoriesCollectionPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public RearWindowCampdp ClickRearWindowCamViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-a990bb04-8bbe-4715-9e77-bdf83f44f82e']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearWindowCampdp(driver);
	}
public RearWindowCampdp ClickRearWindowCamImage() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-a990bb04-8bbe-4715-9e77-bdf83f44f82e']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearWindowCampdp(driver);
	}
public RearViewCameraPDP ClickRearViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-815599fd-2ae3-4ee3-8149-3aee8ed6d539']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearViewCameraPDP(driver);
	}
public RearViewCameraPDP ClickRearViewCameraImage() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@href='/modules/rear-view-camera/']//img[contains(@class,'shogun-image')]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RearViewCameraPDP(driver);
	}

public CabinviewCamPDP ClickCabinViewCameraViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-252a56be-d332-45c7-b335-647bb6f2bcbf']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CabinviewCamPDP(driver);
	}
public CabinviewCamPDP ClickCabinviewCameraImage() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@href='/modules/cabin-view-camera/']//img[contains(@class,'shogun-image')]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CabinviewCamPDP(driver);
	}
public CartPage ClickCabinViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-4f565999-7da0-45ab-b427-dfbfa461d0c3-atc-btn-wrapper']//a[@id='s-4f565999-7da0-45ab-b427-dfbfa461d0c3']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearWindowCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-ea9e1ded-9c08-4331-9aa8-d5af5be0002b-atc-btn-wrapper']//a[@id='s-ea9e1ded-9c08-4331-9aa8-d5af5be0002b']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
	}
public CartPage ClickRearViewCamAddToCart() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-631bfa34-40e8-4f97-ab70-4e276389903f-atc-btn-wrapper']//a[@id='s-631bfa34-40e8-4f97-ab70-4e276389903f']"));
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

public MicroSDcard64GBPDP Click64GBMicroSDCardImages() {
	WebElement ele1 = driver.findElement(By.xpath("//img[@title='64GB U3 Industrial Grade microSD Card']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new MicroSDcard64GBPDP(driver);


}

public NextBaseukHomepage clicknextbaseukHomepage() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NextBaseukHomepage(driver);















}}