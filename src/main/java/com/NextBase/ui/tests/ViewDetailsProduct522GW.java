package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class ViewDetailsProduct522GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct522GW() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click522GWViewDetails().verify522GWPDPpageisDisplayed().click522GWHOWTobuybutton();
		
	}
}
