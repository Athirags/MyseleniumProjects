package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class SpecificationPage extends projectSpecificMethod {
	public SpecificationPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public SpecificationPage verify522GWSpecificationpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//h2[normalize-space()='De un vistazo']")).isDisplayed();
		if (displayed) {
			System.out.println("522GW Specification Page is displayed ");
		}
		return this;
		}
	
public AddToCart click522GWHowtoBuybuttoninPDPpage() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
	return new AddToCart(driver);
	}
		
	
		
}
