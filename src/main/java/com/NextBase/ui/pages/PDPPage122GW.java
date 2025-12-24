package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage122GW extends projectSpecificMethod {
	public PDPPage122GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage122GW verifyPDPPage122GWPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-d783e99d-9e94-4e09-a787-27923cc6b6e9']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) 
			System.out.println("PDPPage122GWPageisDisplayed ");
		
		return this;
		}

	
	public PDPPage122GW click122GWHowtoBuybutton() throws InterruptedException {
		Thread.sleep(3000);
		WebElement findElement = driver.findElement(By.xpath("(//a[@id='buyNow'])[2]"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}	
	public PDPPage122GW clickRepcoRetailerframe() throws InterruptedException {
		//WebDriver frame6 = driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='addtocartpopup']']")));
		Thread.sleep(3000);
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='addtocartpopup']"));
		driver.switchTo().frame(frame);
		return this;
		}
	public RepcoPage clickAmazonRetailerButton() throws InterruptedException {
		driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@title='Iframe Example']")));
		Thread.sleep(4000);
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Amazon']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  new RepcoPage(driver);
	}
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
}
