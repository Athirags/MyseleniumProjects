package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class ExclusiveOffersImages extends projectSpecificMethod{
	@Test
	public void runExclusiveOffersImages() throws InterruptedException{
		new NextBaseukHomepage(driver).ClickExclusiveOffers().Click622GWElitePackageImage()
		.verify622ElitePackageisDisplayed().clickexclusiveOffersPage().Click522GWdashcamfullpackageImage()
		.verify522GWfullpackagePDPpageisDisplayed().clickexclusiveOffersPage().Click422GWFullPackageImage()
		.verify422GWfullpackagePDPpageisDisplayed().clickexclusiveOffersPage()
		.Click322GWFullPackageImage().Verify322GWFullPackagePageisDisplayed();
}

}