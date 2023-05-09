package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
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

	

public PDPPage622GW click622GWHowtoBuybutton() throws InterruptedException {
	Thread.sleep(6000);
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
	}
public PDPPage622GW clickRepcoRetailerframe() throws InterruptedException {
	//WebDriver frame6 = driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='addtocartpopup']']")));
	Thread.sleep(3000);
	WebElement frame = driver.findElement(By.xpath("//iframe[@class='addtocartpopup']"));
	driver.switchTo().frame(frame);
	return this;
	}
public RepcoPage clickRepcoRetailerButton() {
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Amazon']"));
	driver.executeScript("arguments[0].click();", ele1);
	return  new RepcoPage(driver);
}
public Installationpage clickInstallation() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@class='atltbns']//div[@class='altButton2 classcheck']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new Installationpage(driver);
}


}
