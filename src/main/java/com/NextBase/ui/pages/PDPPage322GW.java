package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class PDPPage322GW extends projectSpecificMethod {
	public PDPPage322GW (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public PDPPage322GW VerifyPDPPage322GWDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("//div[@id='s-00e16b12-9448-474d-80ef-a3afc45af853']//h2[@class='classyunicodedone']")).isDisplayed();
		if (displayed) 
			System.out.println("PDPPage322GWPageisDisplayed ");
		return this;
		}

	public AddToCart click322GWHOWToBuyButton() throws InterruptedException {
		Thread.sleep(5000);
		WebElement findElement = driver.findElement(By.xpath("//div[@class='prizeInstalment_desktop_container']//a[@id='buyNow']"));
		driver.executeScript("arguments[0].click();", findElement);
		return new AddToCart(driver);
		}
	public PDPPage322GW clickRepcoRetailerframe() throws InterruptedException {
		//WebDriver frame6 = driver.switchTo().frame(driver.findElement(By.xpath("//iframe[@class='addtocartpopup']']")));
		Thread.sleep(3000);
		WebElement frame = driver.findElement(By.xpath("//iframe[@class='addtocartpopup']"));
		driver.switchTo().frame(frame);
		return this;
		}
	public RepcoPage clickRepcoRetailerButton() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Repco']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  new RepcoPage(driver);
	}
	public RepcoPage clickHarveyNormanButton() {
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Harvey Norman']"));
		driver.executeScript("arguments[0].click();", ele1);
		return  new RepcoPage(driver);
	}
	public FrontAndRearDashCamPage clickfrontandrearbutton() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new FrontAndRearDashCamPage(driver);
		}
}
