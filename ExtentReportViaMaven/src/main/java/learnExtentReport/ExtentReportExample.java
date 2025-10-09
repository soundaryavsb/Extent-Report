package learnExtentReport;

import java.awt.AWTException;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class ExtentReportExample {

	WebDriver driver;
	ExtentReports extentReportsObj;
	ExtentSparkReporter SparkReporterObj;
	ExtentTest TestCases;
	
	
	//Get title code
	@Test(priority = 1)
	public void GoogleTitle() throws IOException
	{
		TestCases=extentReportsObj.createTest("Google Title Check");
		driver.get("https://www.google.com/");
		TestCases.log(Status.INFO, "Google browser is launched");
		String TitleName=driver.getTitle();
		TestCases.log(Status.INFO, "Google Title Name from Browser: "+TitleName);
		TestCases.log(Status.INFO, "Match the Title name with 'Google'");
	
		if(TitleName.equals("Google"))
		{
			TestCases.log(Status.PASS, "Google Title is matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
			File destinationFile=new File("GooglePass.png");
			FileHandler.copy(sourceFile, destinationFile);
			TestCases.addScreenCaptureFromPath("GooglePass.png","Google Passed Image");
			TestCases.log(Status.INFO, "Takes screen shot using TakesScreenShot and FileHandler");
		}
		else
		{
			TestCases.log(Status.FAIL, "Google Title is not matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
			File destinationFile=new File("google.png");
			FileHandler.copy(sourceFile, destinationFile);
			TestCases.addScreenCaptureFromPath("google.png","Google Failed Image");
		}
			
	}
	
	@Test(priority=2)
	public void BingTitle() throws IOException
	{
		TestCases=extentReportsObj.createTest("Bing Title Check");
		
		driver.get("https://www.bing.com");
		TestCases.log(Status.INFO, "Bing browser is launched");
		String TitleName=driver.getTitle();
		TestCases.log(Status.INFO, "Bing Title Name from Browser: "+TitleName);
		TestCases.log(Status.INFO, "Match the Title name with 'Search - Microsoft Bing Fail'");
		if(TitleName.equals("Search - Microsoft Bing Fail"))
		{
			TestCases.log(Status.PASS, "Bing Title is matched");	
		}
		else
		{
			TestCases.log(Status.FAIL, "Bing Title is not matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
			File destinationFile=new File("bing.png");
//			FileHandler.copy(sourceFile, destinationFile);
			TestCases.log(Status.INFO, "Takes screen shot using TakesScreenShot and FileUtils");
			FileUtils.copyFile(sourceFile, destinationFile);
			TestCases.addScreenCaptureFromPath("bing.png","Bing failed Image");

		}
		
	}
	@Test(priority=3)
	public void YahooTitle() throws IOException, AWTException
	{
		TestCases=extentReportsObj.createTest("Yahoo Title Check");
		driver.get("https://www.yahoo.co.in");
		TestCases.log(Status.INFO, "Yahoo browser is launched");
		String TitleName=driver.getTitle();
		TestCases.log(Status.INFO, "Yahoo Title Name from Browser: "+TitleName);
		TestCases.log(Status.INFO, "Match the Title name with 'Yahoo Search - Web Search'");
		if(TitleName.equals("Yahoo Search - Web Search"))
		{
			TestCases.log(Status.PASS, "Yahoo Title is matched");
			
			//Capture screen by using Robot class
			
			Robot robot=new Robot();
			
			Dimension screenshot=Toolkit.getDefaultToolkit().getScreenSize();
			Rectangle rectangle=new Rectangle(screenshot);
			BufferedImage source=robot.createScreenCapture(rectangle);
			
			File destination=new File("YahooPassed.png");
			
			ImageIO.write(source, "png", destination);
			
			TestCases.log(Status.INFO, "Capture screen using Robot class and ImageIO");
			TestCases.addScreenCaptureFromPath("YahooPassed.png", "Yahoo Passed Image");
			
			
		}
		else
		{
			TestCases.log(Status.FAIL, "Yahoo Title is not matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File sourceFile=screenshot.getScreenshotAs(OutputType.FILE);
			File destinationFile=new File("Yahoo.png");
			FileHandler.copy(sourceFile, destinationFile);
			TestCases.addScreenCaptureFromPath("Yahoo.png","Yahoo failed Image");

		}
		
	}
	@BeforeSuite
	public void LaunchBrowser()
	{
		extentReportsObj=new ExtentReports();
		SparkReporterObj=new ExtentSparkReporter("extentReportFile.html");
		extentReportsObj.attachReporter(SparkReporterObj);
		System.setProperty("webdriver.chrome.driver", "C:\\WebDriver\\chrome Driver\\chromedriver-win32\\chromedriver.exe");
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--headless");
		driver=new ChromeDriver(options);	
	}	
	
	@AfterSuite
	public void CloseBrowser()
	{
		driver.close();
		extentReportsObj.flush();
	}

}
