package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GW extends projectSpecificMethod {
	

	

	public PDPPage622GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public PDPPage622GW verifyPDPPage622GWisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-778a9f59-58b8-429e-ac9d-41be0ba91564']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) {
			System.out.println("PDPPage622GWisDisplayed");
		}
		return this;
		}

	
public AddToCart click622GWBuybuttoninPDPpage() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new AddToCart(driver);
	}

public Installationpage clickInstallation() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='atltbns']//div[@class='altButton2 classcheck'][normalize-space()='Installation']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new Installationpage(driver);
}


}
