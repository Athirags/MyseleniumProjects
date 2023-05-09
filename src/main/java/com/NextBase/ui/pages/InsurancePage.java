package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class InsurancePage extends projectSpecificMethod {
	public InsurancePage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		
		public InsurancePage verifyDashCaminsurancePageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Dash Cam Car Insurance']")).isDisplayed();
			if (displayed) {
				System.out.println("insurance Page is Displayed");
			}
			return this;
			}	
		
		public NextBaseGlobalNZHomepage clicknextbasehomepagebutton() throws InterruptedException {
			
			WebElement ele1 = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
			driver.executeScript("arguments[0].click();", ele1);
			return new NextBaseGlobalNZHomepage(driver);
			}
public Giftcards ClickfooterGiftCard() throws InterruptedException {
			
			WebElement ele1 = driver.findElement(By.xpath("//a[@href='/gift-card']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new Giftcards(driver);
			}


		
}