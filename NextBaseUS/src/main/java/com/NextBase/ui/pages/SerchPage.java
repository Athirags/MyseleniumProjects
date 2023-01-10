package com.NextBase.ui.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.NextBase.ui.base.projectSpecificMethod;

public class SerchPage extends projectSpecificMethod {
	public SerchPage () {
		
	}
	
public SerchPage verifyserchoption()
{
	boolean displayed = driver.findElement(By.xpath("//h1[normalize-space()='Search']")).isDisplayed();
	if (displayed) {
		System.out.println("Serched item is displayed");
	}
	return this;



}}