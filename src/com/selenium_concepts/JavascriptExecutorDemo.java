package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class JavascriptExecutorDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.amazon.in/");

		driver.manage().window().maximize();

		// JavascriptExecutor

		JavascriptExecutor js = (JavascriptExecutor) driver;

		Thread.sleep(3000);

		js.executeScript("window.scrollBy(0,500);"); // ---> Scroll down

		Thread.sleep(3000);

		js.executeScript("window.scrollBy(0,-300);"); // --> Scroll Up

		Thread.sleep(3000);

		WebElement webServices = driver.findElement(By.xpath("//h5[contains(text(),'Amazon Web')]"));

		js.executeScript("arguments[0].scrollIntoView();", webServices);

	}

}
