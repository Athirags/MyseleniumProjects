package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class SerchTC014 extends projectSpecificMethod{
	@Test
	public void runSerchTC0TC014() throws InterruptedException
	{
		
		new NextBaseusHomepage(driver).ClickSerchButton().Enteritem().verifyserchoption();
		
	}

}
