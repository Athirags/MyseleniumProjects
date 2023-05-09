package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PressAndMedia extends projectSpecificMethod {
	public PressAndMedia (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PressAndMedia VerifyPressandmediaisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//b[text()=\"Prensa y medios de comunicación\"]")).isDisplayed();
		if (displayed) {
			System.out.println("press and media page is displayed");
		}
		return this;
		}
	
	public DriversClub clickDriversClub() {
		WebElement findElement = driver.findElement(By.xpath("//a[text()='Club de conductores']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new DriversClub(driver);
		}
}
