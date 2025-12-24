package com.NextBase.ui.pages;

import org.apache.xmlbeans.impl.xb.xsdschema.Public;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class FrontAndRearDashCamPage extends projectSpecificMethod {
	
	public FrontAndRearDashCamPage click4KIC() {
		WebElement findElement = driver.findElement(By.xpath("//div[@id='s-e575cb93-ded5-4a82-8ee4-54ed9c843c83']//div//img[@class='shogun-image shogun-lazyloaded']"));
		driver.executeScript("arguments[0].click();", findElement);
		return this;
		}
	
	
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
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-b3194964-5c19-4802-bc5c-6f769334d16a']"));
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
	WebElement findElement = driver.findElement(By.xpath("//a[@id='s-353a1bb2-e51a-423d-bdfb-259dd4cc2fa3']"));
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

public NextBaseGlobalNZHomepage clickNextbaseHomepagebutton() {
	WebElement findElement = driver.findElement(By.xpath("//div[@class='header-logo1 header-logo--center headerlogosection']//a"));
	driver.executeScript("arguments[0].click();", findElement);
	return new NextBaseGlobalNZHomepage(driver);
}

public FrontAndRearDashCamPage Click622GWGalleryButton() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-9ceab9b3-4b77-49ba-ae71-e810a43d83db\"]/div/span/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}

public FrontAndRearDashCamPage VerifyC622GalleryImageIsDisplayed() throws InterruptedException {
	Thread.sleep(2000);
	 boolean displayed = driver.findElement(By.xpath("//*[@id=\"s-a6b6f90a-26c9-4cf8-accb-53719ba8c29e\"]/img")).isDisplayed();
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
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-07a3d616-1f4e-4fdc-be8f-3f268d1145fe\"]/a/img"));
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
	WebElement ele1 = driver.findElement(By.xpath("//div[@id='s-02d7ac17-bac0-4322-81fe-312e015238c0']//div[@class='shg-c-lg-10 shg-c-md-10 shg-c-sm-10 shg-c-xs-12']//img[1]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage422GW(driver);
}
public PDPPage322GW Click322gwimage() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-e08ff478-7d77-4ae3-bd5f-7229372fae63\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage322GW(driver);
}
public PDPPage222GW Click222gwimage() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-d44ec523-134d-4c5d-aa83-869cbc026327\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage222GW(driver);
}

public PDPPage122GW Click122gwimage() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-5256ae5a-5dfd-4fd9-92be-5f6e4b7755de\"]/a/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return new PDPPage122GW(driver);
}

public CartPage ClickRearWindowCam() {
	WebElement ele1 = driver.findElement(By.xpath("(//a[@class=\"shg-btn shg-cse \"])[23]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new CartPage(driver);
}



public FrontAndRearDashCamPage verify4kpopuppageisdisplayed() throws InterruptedException {
	
	 boolean displayed = driver.findElement(By.xpath("//p[@class='popup-cnts']")).isDisplayed();
	if (displayed) {
		System.out.println("4kpopuppageisdisplayed");
	}
	return this;
	}




public FrontAndRearDashCamPage Clickresolution720picon() {
	WebElement ele1 = driver.findElement(By.xpath("//*[@id=\"s-fb30c054-b471-46d3-9585-6e4cdca68ab4\"]/div/button/img"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}
public FrontAndRearDashCamPage verifyresolution720piconpageisdisplayed() throws InterruptedException {
	
	 boolean displayed = driver.findElement(By.xpath("//p[contains(@class,'popup-cnts')]")).isDisplayed();
	if (displayed) {
		System.out.println("resolution720piconpageisdisplayed");
	}
	return this;
	}


public FrontAndRearDashCamPage close4kpopup() {
	WebElement ele1 = driver.findElement(By.xpath("//span[@aria-label='Close']//i[@class='fa fa-times']"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}


public FrontAndRearDashCamPage clickstartButtonresultpage() {
	WebElement ele1 = driver.findElement(By.xpath("//i[@class='fa fa-angle-right']"));
	driver.executeScript("arguments[0].click();", ele1);
	return this;
}


public AccessoriesCollectionPage clickFooterAccessories() throws InterruptedException {
	Thread.sleep(3000);
	WebElement ele1 = driver.findElement(By.xpath("//a[text()=\"Accesorios\"]"));
	driver.executeScript("arguments[0].click();", ele1);
	return new AccessoriesCollectionPage(driver);
}






}
