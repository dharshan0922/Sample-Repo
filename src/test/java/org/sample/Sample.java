package org.sample;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Sample {

	public static void main(String[] args)
	{
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(20, TimeUnit.SECONDS);
	
		//getcurrentUrl
		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		//getTitle
		String title = driver.getTitle();
		System.out.println(title);
		
		//LoginPage
		WebElement txtuser = driver.findElement(By.id("email"));
		txtuser.sendKeys("Dharshan");
		WebElement txtpass = driver.findElement(By.id("pass"));
		txtpass.sendKeys("dharshan22513");
		WebElement btn = driver.findElement(By.name("login"));
		btn.click();
		
		driver.close();
	
	
	
	
	
	
	
	
	}
	
}
