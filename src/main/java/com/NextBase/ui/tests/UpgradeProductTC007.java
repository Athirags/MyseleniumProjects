package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class UpgradeProductTC007 extends projectSpecificMethod{
	@Test
	public void runUpgradeProductTC007() throws InterruptedException{
		new NextBaseukHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click422GWBuyButton().clickAddTocartButton().clickUpgradeButton().VerifyProductIsUpgrade().clickCheckoutButton();
		
	}
}
