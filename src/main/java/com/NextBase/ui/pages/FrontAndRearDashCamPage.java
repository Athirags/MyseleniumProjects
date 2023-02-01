package com.NextBase.ui.pages;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class FrontAndRearDashCamPage extends projectSpecificMethod {
	public FrontAndRearDashCamPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public AddToCart click622GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-06cb2870-a3e0-4dc3-b270-ce7b7c42d2be']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}

public AddToCart click522GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-cc93dc3f-1dda-4e84-9a8b-93b6dacaeb44']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}


public CompareProductPage click622GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("(//a[@id='s-b3194964-5c19-4802-bc5c-6f769334d16a'])[1]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click522GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-317139f8-3269-487a-9879-f2cb61795b0c']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click422GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-4bb152e4-ddec-4186-82ad-6d94b8783f99']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click322GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-10abf78e-9492-435d-ae18-95005c618f90']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click222GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-1aea7a29-7467-41df-acf9-12056886e8c5']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click122GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-1ad27122-b78e-40db-8d04-4890d0237845']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public PDPPage422GW click422GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-257db7b8-18e8-41bb-a35d-21514747b447']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage422GW(driver);
	}

public PDPPage522GW click522GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-683f98f7-ae74-4121-8ff2-e53720333155']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage522GW(driver);
	}	

public PDPPage622GW click622GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-3a4c5571-36b1-4593-b4f5-06ac0394ed08']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage622GW(driver);
	}

public AddToCart click422GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-a34b09eb-7824-4f3f-bbce-c23564991762']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public RenewedDashCamPage ClickrenewedDashcam() {
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Renewed Dash Cams']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RenewedDashCamPage(driver);
}
public AddToCart click322GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-92c71ff2-cbaf-4c81-84c4-6199f5cebde5']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public AddToCart click222GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-a5a20021-497b-4516-9c0f-f05079ea2d23']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public AddToCart click122GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-fc60d022-173c-4045-8761-6e502815afcd']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}

public NextBaseukHomepage clickNextbaseHomepagebutton() {
	WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
	driver.executeScript("arguments[0].click();", findElement);
	return new NextBaseukHomepage(driver);
}

public FrontAndRearDashCamPage Click622GWGalleryButton() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-fb38338e-77f8-403c-a01d-e71b10c1c711']//img[1]"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}

public FrontAndRearDashCamPage VerifyC622GalleryImageIsDisplayed() throws InterruptedException {
	Thread.sleep(2000);
	 boolean displayed = driver.findElement(By.xpath("//div[@id='s-a6b6f90a-26c9-4cf8-accb-53719ba8c29e']//img[contains(@class,'shogun-lazyloaded')]")).isDisplayed();
	if (displayed) 
		System.out.println("622GalleryImageIsDisplayed");
	
	return this;
	}



public FrontAndRearDashCamPage Clickclosebutton() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-46e8f1eb-900d-4077-a3da-438825784e57']//i[@class='fa fa-times']"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}
public PDPPage622GW Click622gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-43ce47b2-0ada-429f-b007-c304a7d804eb\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage622GW(driver);
}

public PDPPage322GW click322GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-3b05bb9f-8600-4eb2-9ddb-5cc459518beb']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage322GW(driver);
	}

public PDPPage222GW click222GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-70673600-39d2-4ae9-8442-8613bfce1aeb']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage222GW(driver);
	}

public PDPPage122GW click122GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-c0bce1f6-5cd5-4dac-8c3b-28ce4c5ea2ae']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage122GW(driver);
	}

public PDPPage522GW Click522gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-786ed952-2f4e-4407-96d6-f82fe4c9716d']//div[@class='shg-c-lg-10 shg-c-md-10 shg-c-sm-10 shg-c-xs-12']//img[1]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage522GW(driver);
}
public PDPPage422GW Click422gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-3e5284cc-6d53-4173-a773-697c8669b207\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage422GW(driver);
}
public PDPPage322GW Click322gwimage() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-e09bf0e7-826a-42a2-8a43-3ccb0861cfe6\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage322GW(driver);
}
public PDPPage222GW Click222gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-08427bdb-31d2-4efe-a189-c2fcadb65a4d\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage222GW(driver);
}

public PDPPage122GW Click122gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-c7bd3666-5ca7-49d8-b4b7-7a426848af36\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage122GW(driver);
}








}
