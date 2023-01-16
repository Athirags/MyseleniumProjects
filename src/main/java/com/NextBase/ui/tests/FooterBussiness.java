package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FooterBussiness extends projectSpecificMethod {
	@Test
	public void runFooterBussiness() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickFooterFleet().Verifybussinessandfleetpageisdisplayed().clickAutomotiveDealership().VerifyAutomativedealershippageisdisplayed();
		
		
	}
}
