package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class FrontAndRearProductAddTC001 extends projectSpecificMethod{
	
	@Test
	public void runFrontAndRearProductAddTC001() throws InterruptedException {
		new NextBaseukHomepage(driver).ClickFrontAndRearDashCamMenu().click622GWBuyButton()
		.clickAddTocartButton()
		.clickplusbutton().
		clickCheckoutButton();
		
		
	}

}

