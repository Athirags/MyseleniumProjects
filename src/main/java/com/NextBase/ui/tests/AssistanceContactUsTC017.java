package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseGlobalNZHomepage;

public class AssistanceContactUsTC017 extends projectSpecificMethod {
	@Test
	public void runAssistanceContactUs() throws InterruptedException{
		
		new NextBaseGlobalNZHomepage(driver).ClickAssistance().ClickContactUs().VerifyContactUSPageisdisplayed();
}
}