package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FrontAndReaDashCamImages extends projectSpecificMethod {
	@Test
	public void runFrontAndReaDashCamImages() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().Click522gwimage()
		.verify522GWPDPpageisDisplayed().clickfrontandrearbutton().Click422gwimage()
		.verify422GWPDPpageidDisplayed().clickfrontandrearbutton().Click322gwimage()
		.VerifyPDPPage322GWDisplayed().clickfrontandrearbutton().Click222gwimage()
		.verifyPDPPage222GWPageisDisplayed().clickfrontandrearbutton().Click122gwimage()
		.verifyPDPPage122GWPageisDisplayed();
	}}