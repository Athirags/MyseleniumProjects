package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage622GW extends projectSpecificMethod {
	public PDPPage622GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
	public AddToCart click622GWBuybuttoninPDPpage() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//a[@id='buyNow'])[2]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AddToCart(driver);
		}
public Installationpage clickInstallation() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("(//div[contains(text(),'Installation')])[1]"));
		driver.executeScript("arguments[0].click();", ele1);
		return new Installationpage(driver);
		}	

	
	
}
