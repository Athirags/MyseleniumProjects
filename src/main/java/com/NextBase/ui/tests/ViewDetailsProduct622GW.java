package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class ViewDetailsProduct622GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduct622GW() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click622GWViewDetails().verifyPDPPage622GWisDisplayed().click622GWHowtoBuybutton();
	
		
	}
}
