package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class NewsPage extends projectSpecificMethod {
	public NewsPage () {
		
	}
	
	public NewsPage Verifynewspageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("(//h1[normalize-space()='How to Choose the Right Dash Cam for You'])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("news and videos page is displayed");
		}
		return this;
		}
	
	public PressAndMedia clickFooterpressandmedia() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Press & Media']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new PressAndMedia();
		}
}
