package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathTest {
	
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.instagram.com/");
		
		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		//Basic xpath
		WebElement email = driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
		
		email.sendKeys("arun77@gmail.com");
		
		Thread.sleep(3000);
		
		WebElement pwd = driver.findElement(By.xpath("//input[@type='password']"));
		
		pwd.sendKeys("13345678");
		
		Thread.sleep(3000);
		
		// xpath with text
		WebElement login = driver.findElement(By.xpath("//div[text()='Log in']"));
		
		login.click();
		
		driver.navigate().to("https://www.flipkart.com/");
		
		WebElement flight = driver.findElement(By.xpath("(//div[@class='YBLJE4'])[7]"));
		
		flight.click();
		
	}

}
