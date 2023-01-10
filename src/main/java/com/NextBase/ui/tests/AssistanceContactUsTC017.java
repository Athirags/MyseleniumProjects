package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class AssistanceContactUsTC017 extends projectSpecificMethod {
	@Test
	public void runAssistanceContactUsTC017() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickAssistance().ClickContactUs().VerifyContactUSPageisdisplayed();
}
}