package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class RenewedDashCamCheckout extends projectSpecificMethod {
	@Test
	public void runRenewedDashCamCheckout() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).clickNextbaseHomepagebutton().ClickseeRenewdDashCam().click522DashcamRenewed().clickCheckoutButton().verifySummaryproduct();
}}