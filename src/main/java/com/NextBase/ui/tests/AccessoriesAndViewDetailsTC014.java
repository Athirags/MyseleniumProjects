package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class AccessoriesAndViewDetailsTC014 extends projectSpecificMethod {
	@Test
	public void runAccessoriesAndViewDetailsTC014() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickAccessories().ClickCabinViewCameraViewDetails()
		.VerifyCabinviewCamPDPPageisdisplayed().
		ClickAccessories().ClickRearViewCameraViewDetails()
		.VerifyRearViewCameraPDPageisdisplayed()
		.ClickAccessories().ClickRearWindowCamViewDetails().VerifyRearWindowCamPDPPageisdisplayed();
		
	}
}
