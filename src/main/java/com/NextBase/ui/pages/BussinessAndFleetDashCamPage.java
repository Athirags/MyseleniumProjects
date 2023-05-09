package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class BussinessAndFleetDashCamPage extends projectSpecificMethod {
	public BussinessAndFleetDashCamPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public BussinessAndFleetDashCamPage Verifybussinessandfleetpageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//b[text()=\"Cámara de control de flotas\"]")).isDisplayed();
		if (displayed) {
			System.out.println("bussiness and fleetpage is displayed");
		}
		return this;
		}
	
	public Automativedealership clickAutomotiveDealership() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Automotive Dealership']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new Automativedealership(driver);
		}
}
