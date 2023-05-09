package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class ViewDetailsProduct122GW extends projectSpecificMethod {
	@Test
	public void runViewDetailsProduc122GW () throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click122GWViewDetails().verifyPDPPage122GWPageisDisplayed().click122GWHowtoBuybutton().clickRepcoRetailerframe().clickAmazonRetailerButton();	
		
	}
}
