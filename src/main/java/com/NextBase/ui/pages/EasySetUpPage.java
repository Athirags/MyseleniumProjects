package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class EasySetUpPage extends projectSpecificMethod {
	public EasySetUpPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public EasySetUpPage VerifySetUpandInstallGuidePage() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//div[@class='shogun-heading-component']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("SetUp and InstallGuide Page is Displayed");
		}
		return this;
		}


	public AssistanceContactUs clickfootercontact() {
		WebElement findElement = driver.findElement(By.xpath("//a[@href='/mx/contact/']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new AssistanceContactUs(driver);
		}















}