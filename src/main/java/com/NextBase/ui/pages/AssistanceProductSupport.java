package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class AssistanceProductSupport extends projectSpecificMethod {
	public AssistanceProductSupport (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public AssistanceProductSupport VerifyHelpandResourcePageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Help & Resources']")).isDisplayed();
		if (displayed) {
			System.out.println("HelpandResourcePageisdisplayed(");
		}
		return this;
		}
	
	
	public DashCam622gwSupportPage click622GWdashCamSupport() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//img[contains(@class,'someimage')])[12]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new DashCam622gwSupportPage(driver);
		}


public DashCam322gwSupportPage click322GWdashCamSupport() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//img[@class='someimage'])[17]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new DashCam322gwSupportPage(driver);
		}

public FrontAndRearDashCamPage clickSeries2() throws InterruptedException {
	WebElement ele1 = driver.findElement(By.xpath("//button[normalize-space()='Dash Cams']"));

	driver.executeScript("arguments[0].click();", ele1);
	return new FrontAndRearDashCamPage(driver);	
	}

public EasySetUpPage clickfootersetupinstallguide() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Setup & Install Guide']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new EasySetUpPage(driver);
	}








}