package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ViewDetailsProduct622GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct622GW() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).click622GWViewDetails().verifyPDPPage622GWisDisplayed().click622GWBuybuttoninPDPpage().clickAddTocartButton().clickCheckoutButton();
		
	}
}
