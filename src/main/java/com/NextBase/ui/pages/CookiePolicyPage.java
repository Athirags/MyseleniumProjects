package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CookiePolicyPage extends projectSpecificMethod {
	public CookiePolicyPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public CookiePolicyPage Verifycookiepolicypageisdisplayed() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("//b[text()='Política de cookies']")).isDisplayed();
		if (displayed) {
			System.out.println("Cookiepolicy page is displayed");
		}
		return this;
		}
	
	public CookiePolicyPage clickFooterManageCookie() {
		WebElement findElement = driver.findElement(By.xpath("//li[@class='navigationlist manage-cookie-footer-hide']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	
	public CookiePolicyPage Verifywebsitedatacollectionpopup() throws InterruptedException {
		
		 boolean displayed = driver.findElement(By.xpath("(//h2[normalize-space()='Website Data Collection Preferences'])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("Website data collection preferences pop up is displayed");
		}
		return this;
		}
	public CookiePolicyPage clickcancel1() {
		WebElement findElement = driver.findElement(By.xpath("//button[normalize-space()='Cancel']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	
	public CookiePolicyPage clickcancel2() {
		WebElement findElement = driver.findElement(By.xpath("//button[normalize-space()='Cancel']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	
	
	public TermsAndCondition clickFooterTermsAndCondition() {
		WebElement findElement = driver.findElement(By.xpath("//a[text()=\"Términos y condiciones\"]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new TermsAndCondition(driver);
		}
	
	
}
