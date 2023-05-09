package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FrontAndRear622gwGalleryAndImage extends projectSpecificMethod {
	@Test
	public void runFrontAndRear622gwGalleryAndImage() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().Click622GWGalleryButton()
		.VerifyC622GalleryImageIsDisplayed().Clickclosebutton().Click622gwimage().verifyPDPPage622GWisDisplayed();
}
}