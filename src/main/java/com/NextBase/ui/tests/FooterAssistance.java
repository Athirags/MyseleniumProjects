package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FooterAssistance extends projectSpecificMethod {
	@Test
	public void runFooterAssistance() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFooterProductsupport()
		.VerifyHelpandResourcePageisdisplayed().clickfootersetupinstallguide()
		.VerifySetUpandInstallGuidePage().clickfootercontact().VerifyContactUSPageisdisplayed()
		
		.clickFooterWarrantyInformation().VerifyWarrantyInformationPageisdisplayed()
		.clickFooterRegisterwarranty().VerifyRegisterWarrantyPageisdisplayed();
	
		
	}
}
