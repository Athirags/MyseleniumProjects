package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class FooterCompany extends projectSpecificMethod {
	@Test
	public void runFooterCompany() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickFooterAboutus().VerifyAboutuspageisdisplayed().clickFooterNews().Verifynewspageisdisplayed()
		.clickFooterpressandmedia().VerifyPressandmediaisdisplayed().clickDriversClub().VerifyDriversClubpageisdisplayed()
		.clickFooterPrivacyPolicy()
		.Verifyprivacypolicypageisdisplayed().clickFooterCookiePolicy()
		.Verifycookiepolicypageisdisplayed().clickFooterManageCookie().Verifywebsitedatacollectionpopup().clickcancel1().clickcancel2().clickFooterTermsAndCondition().VerifyTermsandconditionpageisdisplayed();
		
	}
}

