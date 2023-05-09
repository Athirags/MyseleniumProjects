package com.NextBase.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.NextBase.ui.base.projectSpecificMethod;

public class SerchPage extends projectSpecificMethod {
	public SerchPage (RemoteWebDriver inWardDriver) {
		this.driver=inWardDriver;}
	
public SerchPage verifyserchoption()
{
	boolean displayed = driver.findElement(By.xpath("//h1[@class='hero-heading mb-12 bank-font createcs classyunicodedone']")).isDisplayed();
	if (displayed) {
		System.out.println("Serched item is displayed");
	}
	return this;



}}