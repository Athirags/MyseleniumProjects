package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class NewsPage extends projectSpecificMethod {
	public NewsPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public NewsPage Verifynewspageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[@class='banner-title classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("news  page is displayed");
		}
		return this;
		}
	
	public PressAndMedia clickFooterpressandmedia() {
		WebElement findElement = driver.findElement(By.xpath("//a[@href='/mx/press-media/']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new PressAndMedia(driver);
		}
}
