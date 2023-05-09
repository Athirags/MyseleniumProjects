package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AssistanceContactUs extends projectSpecificMethod {
	public AssistanceContactUs (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public AssistanceContactUs VerifyContactUSPageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[@class='fnt-b font-weight-bld fnt-size classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("ContactusPage is Displayed");
		}
		return this;
		}
	

	
	
	public WarrantyInformationPage clickFooterWarrantyInformation() throws InterruptedException {
		Thread.sleep(3000);
		WebElement findElement3 = driver.findElement(By.xpath("//a[@href='/mx/help-and-support/warranty-information/']"));
		driver.executeScript("arguments[0].click();", findElement3);
		return new WarrantyInformationPage(driver);
		}














}