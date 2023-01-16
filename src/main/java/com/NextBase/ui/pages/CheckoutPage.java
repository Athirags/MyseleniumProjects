package com.NextBase.ui.pages;

import java.util.List;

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
	List<WebElement> text2 = driver.findElements(By.xpath("//h4[@class=\"product-title optimizedCheckout-contentPrimary\"]"));
		for (WebElement product : text2) {
			System.out.println(product.getText());
		}

		 return this;
		
		
		}

}
