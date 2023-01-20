package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ExclusiveOffers422gwFullpackageTC012 extends projectSpecificMethod {
	@Test
	public void runExclusiveOffers422gwFullpackageTC012 () throws InterruptedException{
		
		
		new NextBaseukHomepage(driver).ClickExclusiveOffers().Click422GWFullPackageViewDetails().verify422GWfullpackagePDPpageisDisplayed().click422GWElitepagebuybutton().clickadd().clickCheckoutButton().verifySummaryproduct();	
		
		
		
	}
}
