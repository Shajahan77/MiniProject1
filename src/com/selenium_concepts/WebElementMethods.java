package com.selenium_concepts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.amazon.in/");
		
		driver.manage().window().maximize();
		
		WebElement searchOpt = driver.findElement(By.id("twotabsearchtextbox"));
		
		boolean displayed = searchOpt.isDisplayed();
		System.out.println(displayed);
		
		boolean enabled = searchOpt.isEnabled();
		System.out.println(enabled);
		
		searchOpt.sendKeys("Mobiles");
		
		searchOpt.clear();
		
		searchOpt.sendKeys("Laptops");
		
		WebElement searchBtn = driver.findElement(By.id("nav-search-submit-button"));
		
		boolean selected = searchBtn.isSelected();
		System.out.println(selected);
		
		String value = searchBtn.getAttribute("id");
		System.out.println(value);
		
		searchBtn.click();
		
		WebElement sellers = driver.findElement(By.linkText("Bestsellers"));
		String text = sellers.getText();
		System.out.println(text);
	}
}
