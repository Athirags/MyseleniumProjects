package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class FooterPrivacyPolicy extends projectSpecificMethod {
	public FooterPrivacyPolicy(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public FooterPrivacyPolicy Verifyprivacypolicypageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//h1[@class='zn-heading classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("privacy policy page is displayed");
		}
		return this;
		}
	
	public CookiePolicyPage clickFooterCookiePolicy() {
		WebElement findElement = driver.findElement(By.xpath("//a[normalize-space()='Política de cookies']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new CookiePolicyPage(driver);
		}
}
