package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage422GW extends projectSpecificMethod {
	public PDPPage422GW(RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
public PDPPage422GW verify422GWPDPpageidDisplayed() throws InterruptedException {
		
	boolean displayed = driver.findElement(By.xpath("(//h2[@class='classyunicodedone'])[2]")).isDisplayed();
	if (displayed) {
		System.out.println("422GW PDP Page is displayed ");
	}
	return this;
	}
	public AddToCart click422GWHowtoBuybuttoninPDPpage() throws InterruptedException {
		Thread.sleep(5000);
		WebElement ele1 = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new AddToCart(driver);
		}
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
	public ExclusiveOffersPage clickexclusiveOffersPage() {
		WebElement findElement = driver.findElement(By.xpath("//a[@class='navPages-action classyunicodedone'][normalize-space()='Exclusive Offers']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new ExclusiveOffersPage(driver);
		}
	
}
