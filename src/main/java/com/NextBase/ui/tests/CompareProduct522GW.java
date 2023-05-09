package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class CompareProduct522GW extends projectSpecificMethod {
	@Test
	public void runCompareProduct() throws InterruptedException{
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click522GWcompareButton().Verify522GwCompareproductpageisdisplayed().click422GwCompareButton().Verify422GwCompareisdisplayed()
		.click222GwCompareButton().Verify222GwCompareisdisplayed().click222GwButtonclosebutton().click122GwComparebutton();
		
	}

}
