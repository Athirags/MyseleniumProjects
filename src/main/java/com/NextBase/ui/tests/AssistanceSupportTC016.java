package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class AssistanceSupportTC016 extends projectSpecificMethod {
	@Test
	public void runAssistanceSupportTC016() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickAssistance().Clicksupport()
		.VerifyHelpandResourcePageisdisplayed().click622GWdashCamSupport()
		.verifyDashCam622gwSupportPageisDisplayed().ClickAssistance()
		.Clicksupport().click322GWdashCamSupport()
		.verifyDashCam322gwSupportPageisDisplayed()
		.ClickAssistance().Clicksupport().clickSeries2();
		
}
}