package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class AccessoriesAddToCartTC015 extends projectSpecificMethod {
	@Test
	public void runAccessoriesAddToCartTC015() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickAccessories().ClickCabinViewCamAddToCart()
		.ClickAccessories().ClickRearWindowCamAddToCart().ClickAccessories()
		.ClickRearViewCamAddToCart().ClickAccessories().Click32GBMicroSDcardAddtoCart()
		.ClickAccessories().ClickgoandpromountAddtoCart().clickCheckoutButton().verifySummaryproduct();
	}
}
