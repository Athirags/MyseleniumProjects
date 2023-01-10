package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class AccessoriesAddToCartTC015 extends projectSpecificMethod {
	@Test
	public void runAccessoriesAddToCartTC015() throws InterruptedException{
		
		new NextBaseusHomepage().ClickAccessoriesAndParts().ClickCabinViewCamAddToCart()
		.ClickAccessoriesAndParts().ClickRearWindowCamAddToCart().ClickAccessoriesAndParts()
		.ClickRearViewCamAddToCart().ClickAccessoriesAndParts().Click32GBMicroSDcardAddtoCart()
		.ClickAccessoriesAndParts().Click32GBU3GOPackAddtoCart().ClickAccessoriesAndParts()
		.ClickAdhesivePlateAddtoCart().ClickAccessoriesAndParts().ClickPryingtoolAddtoCart().clickCheckoutButton();
	}
}
