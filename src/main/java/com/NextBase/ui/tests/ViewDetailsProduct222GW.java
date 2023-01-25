package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ViewDetailsProduct222GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct222GW () throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).click222GWViewDetails().verifyPDPPage222GWPageisDisplayed().click222GWBuybutton().clickAddTocartButton().clickCheckoutButton();
		
	}
}
