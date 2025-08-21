package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FrameDemo {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://letcode.in/frame");

		driver.manage().window().maximize();
		
		Thread.sleep(3000);
		
		driver.switchTo().frame("firstFr");
		
		WebElement fName = driver.findElement(By.xpath("//input[@placeholder='Enter name']"));
		fName.sendKeys("Shajahan");
		
		WebElement lName = driver.findElement(By.xpath("//input[@name='lname']"));
		lName.sendKeys("A");
		
		WebElement innerFrame = driver.findElement(By.xpath("//iframe[@src='innerframe']"));
		
		driver.switchTo().frame(innerFrame);
		
		WebElement email = driver.findElement(By.xpath("//input[@name='email']"));
		email.sendKeys("shajahan@gmail.com");
		
		driver.switchTo().defaultContent();
		
		WebElement contact = driver.findElement(By.linkText("Contact"));
		contact.click();
		
	}
	
	
}
