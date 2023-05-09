package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class ViewDetailsProduct222GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct222GW () throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click222GWViewDetails()
		.verifyPDPPage222GWPageisDisplayed().click222GWHOWToBuybutton().clickRepcoRetailerframe().clickmercadolibreButton();
		
	}
}
