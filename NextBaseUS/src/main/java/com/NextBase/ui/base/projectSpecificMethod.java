package com.NextBase.ui.base;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

import com.NextBase.ui.utility.ReadExcelData;

import io.github.bonigarcia.wdm.WebDriverManager;


public class projectSpecificMethod {
	public static RemoteWebDriver driver;
	public String ExcelFileName;
	
	@Parameters({"browserName","URL"})
	@BeforeMethod
public void StartBrowser( String browserName,String url) 
	{
	if(	browserName.equals("Chrome")){
			WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();}
	else if(browserName.equals("Edge")) {
		WebDriverManager.edgedriver().setup();
	    driver = new EdgeDriver();
	}
	driver.manage().window().maximize();
	driver.get(url);
    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
    driver.findElement(By.xpath("//button[text()='Accept All Cookies']")).click();
	}
	@AfterMethod
	public void EndBrowser() {	
		driver.close();
	}
@DataProvider(name="getData")
public String[][] getData() throws IOException {
	return ReadExcelData.readdata(ExcelFileName);
}

}
