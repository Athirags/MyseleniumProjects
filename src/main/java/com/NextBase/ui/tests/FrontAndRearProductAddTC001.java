package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRearProductAddTC001 extends projectSpecificMethod{
	
	@Test
	public void runFrontAndRearProductAddTC001() throws InterruptedException {
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu().click622GWBuyButton()
		.clickAddTocartButton()
		.clickplusbutton().
		clickCheckoutButton();
		
		
	}

}

