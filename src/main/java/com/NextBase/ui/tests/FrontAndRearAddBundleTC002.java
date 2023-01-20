package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class FrontAndRearAddBundleTC002 extends projectSpecificMethod{
	@Test
	public void runFrontAndRearAddBundleTC002() throws InterruptedException{
		new NextBaseukHomepage(driver).ClickFrontAndRearDashCamMenu().click522GWBuyButton().clickRearwindowCamAddToBundle().click128GBSDCardAddToBundle().clickAddTocartButton().clickCheckoutButton();
		
	}
}
