package com.selenium_concepts;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowTopic {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver(); // --> Ctrl+shift+o

		driver.get("https://letcode.in/window");

		driver.manage().window().maximize();

		String parentWindow = driver.getWindowHandle();
		System.out.println(parentWindow);

		WebElement homepage = driver.findElement(By.id("home"));
		homepage.click();

		// New tab is opened

		Set<String> windowHandles = driver.getWindowHandles();
		System.out.println(windowHandles);

		Thread.sleep(3000);

		List<String> windows = new ArrayList<String>(windowHandles);
		String childWindow = windows.get(1);
		driver.switchTo().window(childWindow);

		WebElement btn = driver.findElement(By.xpath("//a[text()=' Click ']"));
		btn.click();
		
		driver.close();

	}

}
