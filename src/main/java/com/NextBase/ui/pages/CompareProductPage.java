package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CompareProductPage extends projectSpecificMethod {
	public CompareProductPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public CompareProductPage Verify622GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'622GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("selected 622GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	public CompareProductPage Verify522GwCompareproductpageisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//h3[@class='card-title bg-grad-cmp classyunicodedone']//a[contains(text(),'522GW')]")).isDisplayed();
		if (displayed) {
			System.out.println("selected 522GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	public CompareProductPage click422GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='422gw-dash-cam comparisonlist.id dashactive']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify422GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//h3[@class='card-title bg-grad-cmp classyunicodedone']//a[contains(text(),'422GW')]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 422GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	public CompareProductPage click222GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='222-dash-cam comparisonlist.id dashactive']//img[@class='compare-dashcam ls-is-cached lazyloaded']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify222GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("//h3[@class='card-title bg-grad-cmp classyunicodedone']//a[contains(text(),'222')]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 222GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	public CompareProductPage click222GwButtonclosebutton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("(//a[@class=\"compareTable-removeProduct dash-close-btn\"])[3]"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage click122GwComparebutton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//a[@class='122-dash-cam comparisonlist.id dashactive']//img[@class='compare-dashcam ls-is-cached lazyloaded']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage click522GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[normalize-space()='522GW']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify522GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'522GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 522GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	
	public CompareProductPage click322GwCompareButton() throws InterruptedException {
		Thread.sleep(2000);
		WebElement ele1 = driver.findElement(By.xpath("//div[normalize-space()='322GW']"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	public CompareProductPage Verify322GwCompareisdisplayed() throws InterruptedException {
		Thread.sleep(2000);
		 boolean displayed = driver.findElement(By.xpath("(//a[contains(text(),'322GW')])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("Selected 322GW Dashcam is displayed in the compare page");
		}
		return this;
		}
	
	public CompareProductPage click322GwcloseButton() throws InterruptedException {
	
		WebElement ele1 = driver.findElement(By.xpath("(//a[@class=\"compareTable-removeProduct dash-close-btn\"])[3]"));
		driver.executeScript("arguments[0].click();", ele1);
		return this;
		}
	
	public PDPPage622GW click622GwLearnMore() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Más información']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new PDPPage622GW(driver);
		}
	
	public CompareProductPage verifyCompareProductPageisDisplayed() throws InterruptedException {
		
		boolean displayed = driver.findElement(By.xpath("(//h1[@class='bg-grad-cmp cmp-textcs classyunicodedone'])[1]")).isDisplayed();
		if (displayed) {
			System.out.println("CompareProductPageisDisplayed");
		}
		return this;
		}
	
public ExclusiveOffersPage clickFooterExclusiveOffers() throws InterruptedException {
		
		WebElement ele1 = driver.findElement(By.xpath("//a[@href='/exclusive-offers/']"));
		driver.executeScript("arguments[0].click();", ele1);
		return new ExclusiveOffersPage(driver);
		}
public FrontAndRearDashCamPage clickFrontAndRearDashcam() throws InterruptedException {
	
	WebElement ele1 = driver.findElement(By.xpath("//ul[@class='navPages-list centeralignitem']//a[@aria-label='Front & Rear Dash Cams']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new FrontAndRearDashCamPage(driver);
	}
public  DashCamFeaturesPage ClickOnfeatures() {
	WebElement ele1 = driver.findElement(By.xpath("//a[text()=\"Características\"]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new DashCamFeaturesPage(driver);
}
	
	
}