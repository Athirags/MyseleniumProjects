package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ViewDetailsProduct422GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct422GW() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).click422GWViewDetails()
		.verify422GWPDPpageidDisplayed().click422GWBuybuttoninPDPpage()
		.clickAddTocartButton().clickCheckoutButton();
	}
}
