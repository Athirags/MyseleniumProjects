package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class SpecificationPageTC005 extends projectSpecificMethod{
	@Test
	public void runFrontAndRearSpecificationTC005() throws InterruptedException{
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click522GWViewDetails().clickSpecificationof522GW()
		.verify522GWSpecificationpageisDisplayed().click522GWHowtoBuybuttoninPDPpage();
	}
}
