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
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;


public class InterviewPracticeextent {

	WebDriver driver;
	ExtentReports extentReportsObj;
	ExtentSparkReporter extentSparkReporterObj;
	ExtentTest TestCase;

	@Test(priority = 1)
	public void GoogleTitle() throws IOException
	{
		TestCase=extentReportsObj.createTest("Google Title Check");
		driver.get("https://www.google.com/");
		TestCase.log(com.aventstack.extentreports.Status.INFO, "Launch a google");
		String Title=driver.getTitle();
		TestCase.log(com.aventstack.extentreports.Status.INFO, "Get the title");
		if(Title.equals("Google"))
		{
			TestCase.log(com.aventstack.extentreports.Status.PASS, "Google title is matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File Source=screenshot.getScreenshotAs(OutputType.FILE);
			File destination=new File("extentScreenShots/GoogleShot Matched.png");
			FileHandler.copy(Source, destination);
			TestCase.log(com.aventstack.extentreports.Status.INFO, "Take the screen shot");
			TestCase.addScreenCaptureFromPath("extentScreenShots/GoogleShot Matched.png","Google Title Matched ScreenShot");
			System.out.println("Google title is matched");
		}
		else
		{
			TestCase.log(com.aventstack.extentreports.Status.FAIL, "Google title is not matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File Source=screenshot.getScreenshotAs(OutputType.FILE);
			File destination=new File("extentScreenShots/GoogleShot not Matched.png");
			FileHandler.copy(Source, destination);
			TestCase.log(com.aventstack.extentreports.Status.INFO, "Take the screen shot");
			TestCase.addScreenCaptureFromPath("extentScreenShots/GoogleShot not Matched.png", "Google Title is not Matched ScreenShot");
			System.out.println("Google title is not matched");
		}	
	}

	@Test(priority = 2)
	public void YahooTitle() throws IOException, AWTException
	{
		TestCase=extentReportsObj.createTest("Yahoo Title Check");
		
		driver.get("https://in.search.yahoo.com/");
		TestCase.log(com.aventstack.extentreports.Status.INFO, "Launch a yahoo");
		String Title=driver.getTitle();
		TestCase.log(com.aventstack.extentreports.Status.INFO, "Get the title");
		if(Title.equals("Yahoo Search - Web Searchz"))
		{
			TestCase.log(com.aventstack.extentreports.Status.PASS, "Yahoo title is matched");
			Robot robot=new Robot();
			Dimension dimention=Toolkit.getDefaultToolkit().getScreenSize();
			Rectangle rectangle=new Rectangle(dimention);
			BufferedImage source=robot.createScreenCapture(rectangle);
			File destination=new File("extentScreenShots/YahooShot Matched.png");
			ImageIO.write(source, "png", destination);
			TestCase.log(com.aventstack.extentreports.Status.INFO, "Take the screen shot");
			TestCase.addScreenCaptureFromPath("extentScreenShots/YahooShot Matched.png", "Yahoo Title Matched ScreenShot");
			System.out.println("Yahoo title is matched");
		}
		else
		{
			TestCase.log(com.aventstack.extentreports.Status.FAIL, "Yahoo title is not matched");
			TakesScreenshot screenshot=(TakesScreenshot) driver;
			File Source=screenshot.getScreenshotAs(OutputType.FILE);
			File destination=new File("extentScreenShots/YahooShot not Matched.png");
			FileUtils.copyFile(Source, destination);
			TestCase.log(com.aventstack.extentreports.Status.INFO, "Take the screen shot");
			TestCase.addScreenCaptureFromPath("extentScreenShots/YahooShot not Matched.png", "Yahoo Title is not Matched ScreenShot");
			System.out.println("Yahoo title is not matched");
		}
	}

	@BeforeSuite
	public void startbroswer()
	{
		extentReportsObj=new ExtentReports();
		extentSparkReporterObj=new ExtentSparkReporter("Title Match Check.html");
		extentReportsObj.attachReporter(extentSparkReporterObj);
		System.setProperty("webdriver.chrome.driver", "C:\\chrome Driver\\chromedriver-win32\\chromedriver.exe");
		driver=new ChromeDriver();
	}
	@AfterSuite
	public void exitbrowser()
	{
		driver.quit();
		extentReportsObj.flush();
	}
}
