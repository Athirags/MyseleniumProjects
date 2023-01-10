package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FrontAndRearProductAddTC001 extends projectSpecificMethod{
	
	@Test
	public void runFrontAndRearTC001() throws InterruptedException {
		new NextBaseusHomepage().ClickSeeDashCam().click622GWBuyButton().clickAddTocartButton().clickplusbutton().clickplusbutton().clickremoveButton().clickConfirmOkButton().clickCheckoutButton();
		
	}

}

