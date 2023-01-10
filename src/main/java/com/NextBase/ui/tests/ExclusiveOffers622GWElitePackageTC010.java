package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class ExclusiveOffers622GWElitePackageTC010 extends projectSpecificMethod {
	@Test
	public void runExclusiveOffers622GWElitePackageTC010() throws InterruptedException{
		new NextBaseusHomepage(driver).ClickExclusiveOffers().Click622GWElitePackageViewDetails().verifyElitePackageisDisplayed().click622GWElitepagebuybutton().clickadd().clickCheckoutButton().verifySummaryproduct();
		
		
		
		
		
	}
}
