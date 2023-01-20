package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class AccessoriesAndViewDetailsTC014 extends projectSpecificMethod {
	@Test
	public void runAccessoriesAndViewDetailsTC014() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickAccessories().ClickCabinViewCameraViewDetails()
		.VerifyCabinviewCamPDPPageisdisplayed().clickCabinViewCamAddToCart()
		.ClickAccessories().ClickRearViewCameraViewDetails()
		.VerifyRearViewCameraPDPageisdisplayed().clickRearViewCamAddToCart()
		.ClickAccessories().ClickRearWindowCamViewDetails().VerifyRearWindowCamPDPPageisdisplayed()
		.clickRearWindowCamAddToCart().clickCheckoutButton();
	}
}
