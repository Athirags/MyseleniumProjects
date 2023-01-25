package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;


public class NextBaseUKHomePage extends projectSpecificMethod {
	@Test
	public void runNextBaseUKHomePage() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).clickNextbaseHomepagebutton().ClickSeeDashCam().clickNextbaseHomepagebutton()
		.ClickStartshopping().verifyExclusiveOffersPageisDisplayed().ClicknextBaseHomePage()
		.ClickseeRenewdDashCam().verifyRenewedDashCampageisDisplayed().clicknextbaseHomePage()
		.Clickshopnow().verify622ElitePackageisDisplayed().clicknextpagehomepage().Click222DashcamBuynow()
		.verifyPDPPage222GWPageisDisplayed().clicknextbaseukHomepage().Click622siennaDashcamBuynow()
		.verifyPDPPage622GWSiennaisDisplayed().clicknextbasehomepagebutton()
		.ClickLearnMore().verifyDashCaminsurancePageisDisplayed().clicknextbasehomepagebutton()
		.ClickShareYourVideos().VerifyVideoUploadPageisdisplayed().clicknextpagehomepage().ClickStartArrowButton();
		
}}

