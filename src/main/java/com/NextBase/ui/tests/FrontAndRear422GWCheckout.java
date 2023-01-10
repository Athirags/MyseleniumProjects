package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRear422GWCheckout extends projectSpecificMethod {
	@Test
	public void runFrontAndRear422GWCheckout() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu().click422GWBuyButton().clickAddTocartButton().clickCheckoutButton().verifySummaryproduct();
		}
}
