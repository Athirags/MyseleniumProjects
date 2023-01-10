package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class CartPage extends projectSpecificMethod {
	public CartPage () {
		
	}
	
	
	public CartPage clickplusbutton() throws InterruptedException {
		Thread.sleep(3000);
		WebElement findElement3 = driver.findElement(By.xpath("//button[@class=\"button button--icon cartinc\"]"));
		driver.executeScript("arguments[0].click();", findElement3);
		return this;
		}
	public CartPage clickremoveButton() {
		WebElement element = driver.findElement(By.xpath("//button[normalize-space()='Remove']"));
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
		WebElement ele1 = driver.findElement(By.xpath("//a[text()='Check out']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new CheckoutPage();
		}
	public CartPage clickUpgradeButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@class=\"mb-2 font-size-18 font-size-30 font-weight-bold center mt-0 mt-md-2 text-secondary large-3 columns\"]//button"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CartPage VerifyProductIsUpgrade() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//a[@class=\"cart-item-name__label heding157\"]")).isDisplayed();
		if (displayed) {
			System.out.println("The Selected product is upgraded");
		}
		return this;
		}
	public AccessoriesCollectionPage ClickAccessoriesAndParts() {
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Accessories & Parts'][normalize-space()='Accessories & Parts']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AccessoriesCollectionPage();
	
	}
	
}
