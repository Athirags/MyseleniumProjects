package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRear322GWCheckout extends projectSpecificMethod {
	@Test
	public void runFrontAndRear322GWCheckout() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu().click322GWBuyButton().clickAddTocartButton().clickCheckoutButton().verifySummaryproduct();
		}
}
