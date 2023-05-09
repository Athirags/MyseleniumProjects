package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage522GW extends projectSpecificMethod {
	public PDPPage522GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public PDPPage522GW verify522GWPDPpageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-605b3198-ec5e-46c0-b2d0-1113e224d6ac']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("522GW PDP Page is displayed ");
		}
		return this;
		}
public SpecificationPage clickSpecificationof522GW() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//div[@class='altButton1 classcheck '])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new SpecificationPage(driver);
		}
public AddToCart click522GWHOWTobuybutton() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new AddToCart(driver);
	}	
		
public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new FrontAndRearDashCamPage(driver);
	}
}
