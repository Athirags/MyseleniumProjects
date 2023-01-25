package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage322GW extends projectSpecificMethod {
	public PDPPage322GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage322GW VerifyPDPPage322GWDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-7fa922ec-87ca-47f5-948a-9b7b644e94c6']//img[contains(@class,'shogun-image')]")).isDisplayed();
		if (displayed) 
			System.out.println("PDPPage322GWPageisDisplayed ");
		return this;
		}

	public AddToCart click322GWBuyButton() {
		WebElement findElement = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new AddToCart(driver);
		}
	
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
}
