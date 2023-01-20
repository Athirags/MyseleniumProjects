package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class FrontAndRear122GWCheckout extends projectSpecificMethod {
	@Test
	public void runFrontAndRear122GWCheckout() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickFrontAndRearDashCamMenu().click122GWBuyButton().clickAddTocartButton().clickCheckoutButton().verifySummaryproduct();
		}
}
