package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class AccessoriesAndViewDetailsTC014 extends projectSpecificMethod {
	@Test
	public void runAccessoriesAndViewDetailsTC014() throws InterruptedException{
		
		new NextBaseusHomepage().ClickAccessoriesAndParts().ClickCabinViewCameraViewDetails()
		.VerifyCabinviewCamPDPPageisdisplayed().clickCabinViewCamAddToCart()
		.ClickAccessoriesAndParts().ClickRearViewCameraViewDetails()
		.VerifyRearViewCameraPDPageisdisplayed().clickRearViewCamAddToCart()
		.ClickAccessoriesAndParts().ClickRearWindowCamViewDetails().VerifyRearWindowCamPDPPageisdisplayed()
		.clickRearWindowCamAddToCart().clickCheckoutButton();
	}
}
