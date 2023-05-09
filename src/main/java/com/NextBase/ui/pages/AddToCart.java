package com.NextBase.ui.pages;

import org.apache.commons.collections4.bag.SynchronizedSortedBag;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AddToCart extends projectSpecificMethod {
	public AddToCart (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public CartPage clickAddTocartButton() throws InterruptedException {
		Thread.sleep(3000);
		WebElement ele1 = driver.findElement(By.xpath("//button[contains(@class,'round go')]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new CartPage(driver);
		}

	public AddToCart clickRearwindowCamAddToBundle() {
		WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p178']//span[contains(text(),'Add to bundle')]"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	public AddToCart click128GBSDCardAddToBundle() {
		WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p176']//span[contains(text(),'Add to bundle')]"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	public AddToCart clickgiftbag() {
		WebElement findElement = driver.findElement(By.xpath(""));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}	
	
	public AddToCart click622GBDashCamAddToBundle() {
		WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p266']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	public AddToCart clickMainfeaturesoff622GW() {
		WebElement findElement = driver.findElement(By.xpath("//a[@class='text-primary feature266 featureclick']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
		public AddToCart Verifyfeaturesoff622GWisDisplayed() {
				boolean displayed = driver.findElement(By.xpath("(//div[@class=\"featuersmaindiv\"])[1]")).isDisplayed();
				if (displayed) {
				System.out.println("622GW features IS Displayed");	
				}
				return this;
				}
		public AddToCart clickHidefeaturesoff622GW() {
			WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Hide features']"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}
	
		public AddToCart clickRemove622GW() {
			WebElement findElement = driver.findElement(By.xpath("(//button[normalize-space()='Remove'])[1]"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}
	
		public AddToCart click522GBDashCamAddToBundle() {
			WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p203']//span[contains(text(),'Add to bundle')]"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}
	
		public AddToCart clickRearviewCamAddToBundle() {
			WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p180']//span[contains(text(),'Add to bundle')]"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}	
		
		public AddToCart click256GBSDCardAddToBundle() {
			WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p188']"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}		
		public AddToCart clickLearnMore128GBSD() {
			WebElement findElement = driver.findElement(By.xpath("(//a[contains(text(),'Learn more')])[4]"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}	
		
		public AddToCart Verifyfeaturesoff128GBSDPOPUPisDisplayed() {
			boolean displayed = driver.findElement(By.xpath("//div[@class=\"small-12 large-6 columns\"]//h1")).isDisplayed();
			if (displayed) 
			System.out.println("128GBSD features IS Displayed");	
			
			return this;
			}	
			
		public AddToCart click128GBSDCloseButton() {
			WebElement findElement = driver.findElement(By.xpath("//span[@class=\"modal-close\"]"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;	
		}		
		
		public AddToCart clickHardwareKitAddtoBundle() {
			WebElement findElement = driver.findElement(By.xpath("//button[@id='bun-p189']"));
			driver.executeScript("arguments[0].click();", findElement);
			return this;
			}		
		
			
		
		
	
}
