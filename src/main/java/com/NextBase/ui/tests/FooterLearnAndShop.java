package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class FooterLearnAndShop extends projectSpecificMethod {
	@Test
	public void runFooterLearnAndShop() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickFooterDashcam().ClickrenewedDashcam().verifyRenewedDashCampageisDisplayed().clickFooterAccessories().verifyAccessoriesCollectionPageisDisplayed().ClickonFooterCompareProducts().verifyCompareProductPageisDisplayed().clickFooterExclusiveOffers().verifyExclusiveOffersPageisDisplayed()
		.ClickOnfeatures().verifyDashCamFeaturesPageisDisplayed().clickFooterInsurance().verifyDashCaminsurancePageisDisplayed().ClickfooterGiftCard().verifygiftcardpageisDisplayed();
		
	}
}
