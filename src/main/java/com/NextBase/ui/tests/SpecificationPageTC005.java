package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class SpecificationPageTC005 extends projectSpecificMethod{
	@Test
	public void runFrontAndRearSpecificationTC005() throws InterruptedException{
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click522GWViewDetails().clickSpecificationof522GW()
		.verify522GWSpecificationpageisDisplayed().click522GWBuybuttoninPDPpage().clickAddTocartButton().clickCheckoutButton().verifyproduct();
	}
}
