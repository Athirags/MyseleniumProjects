package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class InstallationPageTC006 extends projectSpecificMethod {
	@Test
	public void runFrontAndRearInstallationTC006() throws InterruptedException{
		new NextBaseusHomepage().ClickFrontAndRearDashCamMenu()
		.click622GWViewDetails().clickInstallation()
		.verify622GWinstallationpageisDisplayed();

}}
