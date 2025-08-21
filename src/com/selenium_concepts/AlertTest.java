package com.selenium_concepts;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertTest {
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver(); // --> Ctrl+shift+o

		driver.get("https://letcode.in/alert");

		driver.manage().window().maximize();
		
		//Simple alert
		
		WebElement simple = driver.findElement(By.id("accept"));
		
		simple.click();
		
		Alert a = driver.switchTo().alert();
		String text = a.getText();
		System.out.println(text);
		a.accept();
		
	}

}
