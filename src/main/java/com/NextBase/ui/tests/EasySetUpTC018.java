package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class EasySetUpTC018 extends projectSpecificMethod {
	@Test
	public void runEasySetUpTC018() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickAssistance().ClickEasySetUpinstallguideGuide().VerifySetUpandInstallGuidePage();
}
}