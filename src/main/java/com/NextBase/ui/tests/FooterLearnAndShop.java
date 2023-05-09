package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FooterLearnAndShop extends projectSpecificMethod {
	@Test
	public void runFooterLearnAndShop() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFooterDashcam().clickFooterAccessories()
		.verifyAccessoriesCollectionPageisDisplayed().ClickonFooterCompareProducts()
		.verifyCompareProductPageisDisplayed().ClickOnfeatures()
		.verifyDashCamFeaturesPageisDisplayed();
		
	}
}
