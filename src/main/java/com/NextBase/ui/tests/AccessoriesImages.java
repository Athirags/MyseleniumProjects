package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class AccessoriesImages extends projectSpecificMethod {

	@Test
	public void runAccessoriesImages() throws InterruptedException{
		new NextBaseGlobalNZHomepage(driver).ClickAccessories().ClickRearViewCameraImage()
		.VerifyRearViewCameraPDPageisdisplayed().clickAccessories().ClickRearWindowCamImage()
		.VerifyRearWindowCamPDPPageisdisplayed().clickrearwindowcameraimages().Verifyrearwindowcameraimagesisdisplayed().clickAccessories().ClickCabinviewCameraImage()
		.VerifyCabinviewCamPDPPageisdisplayed().clickAccessories().Click64GBMicroSDCardImages().verifyMicroSDcard64GBPDPPageisDisplayed();
}}