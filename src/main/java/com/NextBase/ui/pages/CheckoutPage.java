package com.NextBase.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class CheckoutPage extends projectSpecificMethod {
	public CheckoutPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	public CheckoutPage verifyproduct() {
		WebElement text2 = driver.findElement(By.xpath("(//section[@class=\"cart-section optimizedCheckout-orderSummary-cartSection\"])[1]"));
		 System.out.println("order summery:"+text2.getText());
		 return this;
		
		
		}
	public CheckoutPage verifySummaryproduct() {
		WebElement text2 = driver.findElement(By.xpath("//div[@class=\"product-column product-body\"]"));
		 System.out.println("order summery:"+text2.getText());
		 return this;
		
		
		}

}
