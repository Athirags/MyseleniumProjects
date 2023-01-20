package com.NextBase.ui.tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.NextBase.ui.base.projectSpecificMethod;
import com.NextBase.ui.pages.NextBaseukHomepage;



public class LoginAndAddAddressLogout extends projectSpecificMethod {
	@BeforeTest
	public void setData() {
		ExcelFileName="tc001";
	}
	
	@Test(dataProvider="getData")
	public void tc001(String EmailID ,String Password,String Name,String LastName,String CompanyName,String PhoneNumber,String Addressline1,String Addressline2,String city,String pincode) throws InterruptedException {
		//NextBaseusHomepage hp=new NextBaseusHomepage();
new NextBaseukHomepage(driver).ClickLoginSymbol().EnterUserName(EmailID).EnterPassword(Password).ClickLogin().clickOnAddresses().clickOnPlusButton().EnterFirstName(Name).EnterLastName(LastName).EnterCompanyName(CompanyName).EnterPhoneNumber(PhoneNumber).EnterAddressLine1(Addressline1).EnterAddressLine2(Addressline2).EnterCity(city).SelectCountry().SelectState().EnterPostCode(pincode).ClickSave();
	}

	

	
}
