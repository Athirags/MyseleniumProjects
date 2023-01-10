package com.NextBase.ui.tests;

import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseusHomepage;

public class RegisterTC008  extends projectSpecificMethod{
	@Test
	public void runRegisterTC008() throws InterruptedException{
		
		new NextBaseusHomepage(driver).ClickLoginSymbol().ClickRegister().EnterName().EnterLastName().EnterEmail().EnterPassword().Clicktickbutton1().Clicktickbutton2().Clicktickbutton3();
		
		
		

}}
