package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GWElitePackage extends projectSpecificMethod {
	public PDPPage622GWElitePackage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public PDPPage622GWElitePackage verify622ElitePackageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'createcs')]")).isDisplayed();
		if (displayed) 
			System.out.println("622GWElitepageisDisplayed");
		
		return this;
		}
	public iframe click622GWElitepagebuybutton() {
		WebElement findElement = driver.findElement(By.xpath("(//button[@id='btn-id'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return new iframe(driver);
		}
	
	public NextBaseGlobalNZHomepage clicknextpagehomepage() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
		driver.executeScript("arguments[0].click();", findElement);
		return new NextBaseGlobalNZHomepage(driver);
		}
	public ExclusiveOffersPage clickexclusiveOffersPage() {
		WebElement findElement = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Exclusive Offers']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new ExclusiveOffersPage(driver);
		}
}
