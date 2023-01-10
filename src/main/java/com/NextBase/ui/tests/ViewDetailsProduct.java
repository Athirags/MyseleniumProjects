package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class ViewDetailsProduct extends projectSpecificMethod {
	@Test
	public void runFrontAndRearViewDetailsTC004() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).click422GWViewDetails()
		.verify422GWPDPpageidDisplayed().click422GWBuybuttoninPDPpage()
		.clickAddTocartButton().clickCheckoutButton();
	}
}
