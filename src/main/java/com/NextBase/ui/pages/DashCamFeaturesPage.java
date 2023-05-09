package com.NextBase.ui.pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class DashCamFeaturesPage extends projectSpecificMethod {
	public DashCamFeaturesPage(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
		public DashCamFeaturesPage verifyDashCamFeaturesPageisDisplayed() throws InterruptedException {
			
			boolean displayed = driver.findElement(By.xpath("//div[@class='shogun-heading-component']//h2[@class='classyunicodedone']")).isDisplayed();
			if (displayed) {
				System.out.println("DashCam FeaturesPage is Displayed");
			}
			return this;
			}	
		
		
		public InsurancePage clickFooterInsurance() {
			WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Insurance']"));
			driver.executeScript("arguments[0].click();", findElement);
			return new InsurancePage(driver);
			}	
		
		
}