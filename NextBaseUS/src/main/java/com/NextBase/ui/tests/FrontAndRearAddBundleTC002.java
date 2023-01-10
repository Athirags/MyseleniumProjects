package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRearAddBundleTC002 extends projectSpecificMethod{
	@Test
	public void runFrontAndRearTC002() throws InterruptedException{
		new NextBaseusHomepage().ClickFrontAndRearDashCamMenu().click522GWBuyButton().clickRearwindowCamAddToBundle().click128GBSDCardAddToBundle().clickCarryCase().clickAddTocartButton().clickCheckoutButton();
		
	}
}
