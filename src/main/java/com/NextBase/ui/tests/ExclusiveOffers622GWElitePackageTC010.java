package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ExclusiveOffers622GWElitePackageTC010 extends projectSpecificMethod {
	@Test
	public void runExclusiveOffers622GWElitePackageTC010() throws InterruptedException{
		new NextBaseukHomepage(driver).ClickExclusiveOffers().Click622GWElitePackageViewDetails().verify622ElitePackageisDisplayed().click622GWElitepagebuybutton().clickadd().clickCheckoutButton().verifySummaryproduct();
		
		
		
		
		
	}
}
