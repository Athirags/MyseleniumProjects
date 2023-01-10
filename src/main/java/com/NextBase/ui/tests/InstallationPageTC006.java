package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class InstallationPageTC006 extends projectSpecificMethod {
	@Test
	public void runInstallationPageTC006() throws InterruptedException{
		new NextBaseusHomepage(driver).ClickFrontAndRearDashCamMenu()
		.click622GWViewDetails().clickInstallation()
		.verify622GWinstallationpageisDisplayed();

}}
