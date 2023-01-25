package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ViewDetailsProduct322GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct322GW () throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).click322GWViewDetails().VerifyPDPPage322GWDisplayed().click322GWBuyButton().clickAddTocartButton().clickCheckoutButton();
		
	}
}
