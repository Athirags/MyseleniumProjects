package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class AssistanceSetUpAndInstallguide extends projectSpecificMethod {
	@Test
	public void runAssistanceSetUpAndInstallguide() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickAssistance().ClickEasySetUpinstallguideGuide().VerifySetUpandInstallGuidePage();
}
}