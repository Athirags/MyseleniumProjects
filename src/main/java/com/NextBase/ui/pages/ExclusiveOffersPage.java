package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class ExclusiveOffersPage extends projectSpecificMethod {
	public ExclusiveOffersPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		public PDPPage522GWFullPackage Click522GWFullPackageViewDetails() {
			WebElement ele1 = driver.findElement(By.xpath("(//a[@id='s-5a3f70cd-4502-4d52-a6c0-6f1d747d7a09'])[1]"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage522GWFullPackage(driver); 
		
	}
		public PDPPage322GWFullPackage2 Click322GWFullPackageViewDetails() {
			WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-1d805312-c6f7-4fec-80ab-5f93dd836ea5']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage322GWFullPackage2(driver); 
		
	}	
		public PDPPage422GWFullPackage Click422GWFullPackageViewDetails() {
	WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-4bff8135-fcb3-4842-9ebc-867b1bfcf43a']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage422GWFullPackage(driver); 
		
	}	
		public PDPPage622GWElitePackage Click622GWElitePackageViewDetails() {
			WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-ab1984a5-19ea-463f-9e18-ec4f691ce9d5']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new  PDPPage622GWElitePackage(driver); 
		
	}		
		public AddToCart ClickStartBuildingButton() {
			WebElement ele1 = driver.findElement(By.xpath("//a[@id='s-d811a14b-17c3-4cb6-81bf-6a664e5d0404']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new  AddToCart(driver); 
		
	}	
		public ExclusiveOffersPage verifyExclusiveOffersPageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//div[@id='s-4e4b1f96-e706-4692-bcee-7064ff96365f']//h2[@class='classyunicodedone']")).isDisplayed();
			if (displayed) {
				System.out.println("Exclusive OffersPage is Displayed");
			}
			return this;
			}	
		
		public DashCamFeaturesPage ClickOnfeatures() {
			WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Features']"));
			driver.executeScript("arguments[0].click();", ele1);
			return new  DashCamFeaturesPage(driver); 		
		
		}	
		public NextBaseGlobalNZHomepage ClicknextBaseHomePage() {
			WebElement ele1 = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
			driver.executeScript("arguments[0].click();", ele1);
			return new NextBaseGlobalNZHomepage(driver);		
		
		}		
		
		public PDPPage622GWElitePackage Click622GWElitePackageImage() {
			WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-e8dd3771-af31-4d5d-8a63-9e7b0d2d829f\"]/a/img"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage622GWElitePackage(driver);
			}		
		
		public PDPPage522GWFullPackage Click522GWdashcamfullpackageImage() {
			WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-047df3cb-dc91-48fa-ba27-b135dcf1b043']//img[contains(@class,'shogun-lazyloaded')]"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage522GWFullPackage(driver);
			}	
	
		public PDPPage422GWFullPackage Click422GWFullPackageImage() {
			WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-8025a694-f802-46a1-ad7b-0b24a016336b\"]/a/img"));
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage422GWFullPackage(driver);
			}	
		
		public PDPPage322GWFullPackage2 Click322GWFullPackageImage() {
			WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-e022e886-4d47-48cf-a302-163048ff9520\"]/a/img"));
			
			driver.executeScript("arguments[0].click();", ele1);
			return new PDPPage322GWFullPackage2(driver);
			}
		
		
					
		
		
		
		
		
		
		
		
		
		
		
		
}