package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class CompareProductTC003 extends projectSpecificMethod {
	@Test
	public void runFrontAndRearTC002() throws InterruptedException{
		new NextBaseusHomepage().ClickFrontAndRearDashCamMenu()
		.click622GWcompareButton().Verify622GwCompareisdisplayed()
		.click522GwCompareButton().Verify522GwCompareisdisplayed()
		.click322GwCompareButton().Verify322GwCompareisdisplayed().click322GwcloseButton()
		.click622GwLearnMore().click622GWBuybuttoninPDPpage().clickAddTocartButton().clickCheckoutButton();
		
		
	}

}
