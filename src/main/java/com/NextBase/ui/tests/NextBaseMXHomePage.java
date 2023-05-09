package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.FrontAndRearDashCamPage;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;


public class NextBaseMXHomePage extends projectSpecificMethod {
	@Test
	public void runNextBaseMXHomePage() throws InterruptedException{
		
		new FrontAndRearDashCamPage(driver).clickNextbaseHomepagebutton().ClickSeeDashCam().clickNextbaseHomepagebutton().ClickLearnmore()
		.clickNextbaseHomepagebutton().ClickViewthedashcam().clicknextbaseukHomepage().ClickViewRearDashCam().clicknextbaseukHomepage()
		.ClickShareYourVideos();

				
}}

