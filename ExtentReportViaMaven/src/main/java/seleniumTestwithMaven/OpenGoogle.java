package seleniumTestwithMaven;

import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class OpenGoogle {

	public static void main(String[] args) {
		ExtentReports extentReports=new ExtentReports();
		ExtentSparkReporter extentSparkReporter=new ExtentSparkReporter("OpenGoogle.html");
		extentReports.attachReporter(extentSparkReporter);
		ExtentTest TestCase=extentReports.createTest("Verfy whether the google is opened in chrome browser");
		
	//	System.setProperty("webdriver.chrome.driver","C:\\chrome Driver\\chromedriver-win32\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		TestCase.info("driver launch without Sysytem.setproperty");
		TestCase.info("chrome driver is launched");
		driver.get("https://www.google.co.in/");
		TestCase.info("google is launched");
		WebElement SearchBox=driver.findElement(By.id("APjFqb"));
		SearchBox.sendKeys("Ready",Keys.ENTER);
		TestCase.info("Ready is given in google and searched");
		driver.quit();
		TestCase.info("Chrome browser is closed");
		extentReports.flush();


	}

}
