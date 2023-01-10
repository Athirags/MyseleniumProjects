package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRear222GWCheckout extends projectSpecificMethod {
	@Test
	public void runFrontAndRear222GWCheckout() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu().click222GWBuyButton().clickAddTocartButton().clickCheckoutButton().verifySummaryproduct();
		}
}
