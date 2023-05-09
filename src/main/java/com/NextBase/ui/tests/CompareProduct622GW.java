package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class CompareProduct622GW extends projectSpecificMethod {
	@Test
	public void runCompareProductTC003() throws InterruptedException{
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click622GWcompareButton().Verify622GwCompareisdisplayed()
		.click522GwCompareButton().Verify522GwCompareisdisplayed()
		.click322GwCompareButton().Verify322GwCompareisdisplayed().click322GwcloseButton()
		.click622GwLearnMore().click622GWHowtoBuybutton().clickRepcoRetailerframe().clickRepcoRetailerButton();
		
		
	}

}
