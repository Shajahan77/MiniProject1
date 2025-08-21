package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorsDemo {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();   //--> Ctrl+shift+o
		
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		
		//To find out the element --> email
		WebElement email = driver.findElement(By.id("email"));
		//To perform some action
		email.sendKeys("Shajahan77@gmail.com");
		
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("123456789");
		
		WebElement login = driver.findElement(By.name("login"));
		login.click();
		
	}
}
