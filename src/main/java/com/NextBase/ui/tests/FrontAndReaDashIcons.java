package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FrontAndReaDashIcons extends projectSpecificMethod {
	@Test
	public void runFrontAndReaDashIcons() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFrontAndRearDashCamMenu().click4KIC()
		.verify4kpopuppageisdisplayed().close4kpopup().Clickresolution720picon().verifyresolution720piconpageisdisplayed();
		
	}}