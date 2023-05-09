package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class ViewDetailsProduct322GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct322GW () throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click322GWViewDetails().VerifyPDPPage322GWDisplayed().click322GWHOWToBuyButton();
		
	}
}
