package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage422GW extends projectSpecificMethod {
	public PDPPage422GW(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public PDPPage422GW verify422GWPDPpageidDisplayed() throws InterruptedException {
		
	boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='Ask Alexa']")).isDisplayed();
	if (displayed) {
		System.out.println("422GW PDP Page is displayed ");
	}
	return this;
	}
	public AddToCart click422GWBuybuttoninPDPpage() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//a[@id='buyNow'])[2]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AddToCart(driver);
		}
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
	public ExclusiveOffersPage clickexclusiveOffersPage() {
		WebElement findElement = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Exclusive Offers']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new ExclusiveOffersPage(driver);
		}
	
}
