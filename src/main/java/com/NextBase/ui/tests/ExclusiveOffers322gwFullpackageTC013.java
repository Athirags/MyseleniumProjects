package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class ExclusiveOffers322gwFullpackageTC013 extends projectSpecificMethod {
	@Test
	public void runExclusiveOffers322gwFullpackageTC013 () throws InterruptedException{
		
		
		new NextBaseusHomepage(driver).ClickExclusiveOffers().Click322GWFullPackageViewDetails().Verify322GWFullPackagePageisDisplayed().click322GWfullpackagepagebuybutton().clickadd().clickCheckoutButton().verifySummaryproduct();
		
		
	}
}
