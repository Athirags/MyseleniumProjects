package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class EasySetUpTC018 extends projectSpecificMethod {
	@Test
	public void runEasySetUpTC018() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickAssistance().ClickEasySetUpinstallguideGuide().VerifySetUpandInstallGuidePage();
}
}