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
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-2e9e7a4c-d62f-4df2-8eb6-a4ed357840d4']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}


public CompareProductPage click622GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("(//a[@id='s-b3194964-5c19-4802-bc5c-6f769334d16a'])[1]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click522GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-b95d6875-bd83-4fae-a494-c73499466896']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click422GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-a2aa799f-2bfc-4598-a9ee-9a2d8d819208']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click322GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-0a1c6cc4-ce6b-4f19-ab77-47f34df36aa6']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click222GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-cb840372-1c32-4b95-97f7-320d0a1e58f7']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public CompareProductPage click122GWcompareButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-9b2514db-784f-4f78-b80b-908e9a1c689a']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new CompareProductPage(driver);
	}
public PDPPage422GW click422GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-257db7b8-18e8-41bb-a35d-21514747b447']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage422GW(driver);
	}

public PDPPage522GW click522GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("(//a[@id='s-353a1bb2-e51a-423d-bdfb-259dd4cc2fa3'])[1]"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage522GW(driver);
	}	

public PDPPage622GW click622GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-3a4c5571-36b1-4593-b4f5-06ac0394ed08']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage622GW(driver);
	}

public AddToCart click422GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-8d882769-f541-4bf6-a203-50faed8e5410']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public RenewedDashCamPage ClickrenewedDashcam() {
	WebElement ele1 = driver.findElement(By.xpath("//a[normalize-space()='Renewed Dash Cams']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new RenewedDashCamPage(driver);
}
public AddToCart click322GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-7d616493-9509-47bc-91fc-ae02e45a7b84']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public AddToCart click222GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-9ad9ab3a-609d-4cc1-915e-adf4fd95d237']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}	

public AddToCart click122GWBuyButton() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-1b3f39d0-ca88-45fe-80b6-24b764262d9a']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new AddToCart(driver);
	}

public NextBaseukHomepage clickNextbaseHomepagebutton() {
	WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
	driver.executeScript("arguments[0].click();", findElement);
	return new NextBaseukHomepage(driver);
}

public FrontAndRearDashCamPage Click622GWGalleryButton() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-9ceab9b3-4b77-49ba-ae71-e810a43d83db']//img[1]"));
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
	WebElement ele1 = driver.findElement(By.xpath("//a[@class='shogun-image-link']//img[@class='shogun-image ']"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage622GW(driver);
}

public PDPPage322GW click322GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-da5077ca-b07c-40ba-a559-ad9774d68be6']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage322GW(driver);
	}

public PDPPage222GW click222GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-e75986c7-a012-497e-8517-4fd419261d5a']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage222GW(driver);
	}

public PDPPage122GW click122GWViewDetails() {
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-e5d24ee1-0d4b-4e66-8f9e-27992045ea79']"));
	driver.executeScript("arguments[0].click();", findElement);
	return new PDPPage122GW(driver);
	}

public PDPPage522GW Click522gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-786ed952-2f4e-4407-96d6-f82fe4c9716d']//div[@class='shg-c-lg-10 shg-c-md-10 shg-c-sm-10 shg-c-xs-12']//img[1]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage522GW(driver);
}
public PDPPage422GW Click422gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-997b8969-7677-43c5-b887-4c49cdb80ad1']//img[contains(@class,'shogun-lazyloaded')]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage422GW(driver);
}
public PDPPage322GW Click322gwimage() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-e08ff478-7d77-4ae3-bd5f-7229372fae63\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage322GW(driver);
}
public PDPPage222GW Click222gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-d44ec523-134d-4c5d-aa83-869cbc026327\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage222GW(driver);
}

public PDPPage122GW Click122gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-5256ae5a-5dfd-4fd9-92be-5f6e4b7755de\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage122GW(driver);
}








}
