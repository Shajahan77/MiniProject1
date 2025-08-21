package com.selenium_concepts;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownTest {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver(); // --> Ctrl+shift+o

		driver.get("https://letcode.in/dropdowns");

		driver.manage().window().maximize();
		
		//Single dropdown
		
		WebElement fruits = driver.findElement(By.id("fruits"));
		
		Select s = new Select(fruits);
		
		boolean m = s.isMultiple();
		System.out.println(m);
		
		s.selectByValue("0");
		
		// Multiple dropdown
		
		WebElement superheros = driver.findElement(By.id("superheros"));
		
		Select s1 = new Select(superheros);
		
		boolean m2 = s1.isMultiple();
		System.out.println(m2);
		
		s1.selectByIndex(0);
		s1.selectByValue("bt");
		s1.selectByVisibleText("The Avengers");
		s1.deselectByVisibleText("Batman");
		s1.selectByValue("ca");
		
		List<WebElement> options = s1.getOptions();
		
		for(WebElement allOptions : options) {
			
			String text = allOptions.getText();
			System.out.println(text);
			
		}

	}

}
