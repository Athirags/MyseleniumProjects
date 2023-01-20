package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.ExclusiveOffersPage;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ExclusiveOffersAddtoBundleTC009 extends projectSpecificMethod{
	@Test
	public void runExclusiveOffersAddtoBundleTC009() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickExclusiveOffers()
		.ClickStartBuildingButton().click622GBDashCamAddToBundle()
		.clickMainfeaturesoff622GW().clickHidefeaturesoff622GW().clickRemove622GW()
		.click522GBDashCamAddToBundle().clickRearviewCamAddToBundle()
		.click256GBSDCardAddToBundle()
		.clickLearnMore128GBSD()
		.Verifyfeaturesoff128GBSDPOPUPisDisplayed().click128GBSDCloseButton().clickHardwareKitAddtoBundle()
		.clickAddTocartButton().clickremoveButton().clickConfirmOkButton().clickCheckoutButton();	
	
		
	}
}
