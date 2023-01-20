package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ExclusiveOffers522GWFullPackageTC011 extends projectSpecificMethod {
	@Test
	public void runExclusiveOffers522GWFullPackageTC011() throws InterruptedException{
		new NextBaseukHomepage(driver).ClickExclusiveOffers()
		.Click522GWFullPackageViewDetails().verify522GWfullpackagePDPpageisDisplayed()
		.click522GWFullPackagepagebuybutton().clickadd().clickCheckoutButton().verifySummaryproduct();
		
		
		
		
		
	}
}
