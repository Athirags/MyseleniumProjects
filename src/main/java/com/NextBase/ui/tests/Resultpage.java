package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class Resultpage extends projectSpecificMethod {
	@Test
	public void runAssistanceSupportTC016() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().clickstartButtonresultpage();
		
}

}