package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;

public class AssistanceContactUsTC017 extends projectSpecificMethod {
	@Test
	public void runAssistanceContactUsTC017() throws InterruptedException{
		
		new NextBaseukHomepage(driver).ClickAssistance().ClickContactUs().VerifyContactUSPageisdisplayed();
}
}