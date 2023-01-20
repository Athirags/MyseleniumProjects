package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class FooterAssistance extends projectSpecificMethod {
	@Test
	public void runFooterAssistance() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickFooterProductsupport()
		.VerifyHelpandResourcePageisdisplayed().clickfootersetupinstallguide()
		.VerifySetUpandInstallGuidePage().clickfootercontact().VerifyContactUSPageisdisplayed()
		
		.clickFooterDelivery().VerifyDeliveryPageisdisplayed().clickFooterWarrantyInformation()
		.VerifyWarrantyInformationPageisdisplayed()
		.clickFooterRegisterwarranty().VerifyRegisterWarrantyPageisdisplayed().clickklarnafaq().Verifyklarnafaqpageisdisplayed();
	
		
	}
}
