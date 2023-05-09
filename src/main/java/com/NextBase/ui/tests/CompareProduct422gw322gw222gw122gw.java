package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class CompareProduct422gw322gw222gw122gw extends projectSpecificMethod {
	
	@Test
	public void runCompareProduct422gw322gw222gw122gw() throws InterruptedException{
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click422GWcompareButton()
		.Verify422GwCompareisdisplayed().clickFrontAndRearDashcam().click322GWcompareButton().Verify322GwCompareisdisplayed().clickFrontAndRearDashcam()
		.click222GWcompareButton().Verify222GwCompareisdisplayed().clickFrontAndRearDashcam().click122GWcompareButton();
		
	}
}
