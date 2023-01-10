package com.NextBase.ui.pages;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class FrontAndRearDashCamPage extends projectSpecificMethod {
	public FrontAndRearDashCamPage () {
		
	}
	
public AddToCart click622GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-de80f200-450e-4aac-90cb-ffd98a1e2859']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}

public AddToCart click522GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id=\"s-4e3bd163-a587-41e3-9780-01a1de761ecc\"]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}


public CompareProductPage click622GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("(//a[@id='s-b3194964-5c19-4802-bc5c-6f769334d16a'])[1]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage();
	}
public PDPPage422GW click422GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-257db7b8-18e8-41bb-a35d-21514747b447']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage422GW();
	}

public PDPPage522GW click522GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("(//a[@id='s-353a1bb2-e51a-423d-bdfb-259dd4cc2fa3'])[1]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage522GW();
	}	

public PDPPage622GW click622GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-3a4c5571-36b1-4593-b4f5-06ac0394ed08']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage622GW();
	}

public AddToCart click422GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-d063759f-8485-4104-a63d-49b3d7b1b38f']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}	

public RenewedDashCamPage ClickrenewedDashcam() {
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Renewed Dash Cams']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RenewedDashCamPage();
}
public AddToCart click322GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id=\"s-8dd4275b-6466-4d76-8ee4-420cf3a216be\"]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}	

public AddToCart click222GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id=\"s-7a312547-b3c6-4357-9680-9b431287c20a\"]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}	

public AddToCart click122GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id=\"s-f8a33d6f-6141-4106-8a03-fb50bcf9f583\"]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart();
	}

}
