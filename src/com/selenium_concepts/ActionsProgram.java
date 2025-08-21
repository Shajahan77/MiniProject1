package com.selenium_concepts;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsProgram {

	public static void main(String[] args) throws AWTException {
		
		WebDriver driver = new ChromeDriver();

		driver.get("https://omayo.blogspot.com/#");

		driver.manage().window().maximize();
		
		WebElement blogs = driver.findElement(By.id("blogsmenu"));
		
		Actions ac = new Actions(driver);
		
		ac.moveToElement(blogs).perform();
		
		WebElement oneBy = driver.findElement(By.xpath("//span[text()='SeleniumOneByArun']"));
		
		ac.moveToElement(oneBy).click().perform();
		
		driver.navigate().back();
		
		WebElement dblClick = driver.findElement(By.xpath("//button[text()=' Double click Here   ']"));
		
		ac.doubleClick(dblClick).perform();
		
		driver.switchTo().alert().accept();
		
		driver.navigate().to("https://the-internet.herokuapp.com/drag_and_drop");
		
		WebElement colA = driver.findElement(By.id("column-a"));
		
		WebElement colB = driver.findElement(By.id("column-b"));
		
		ac.dragAndDrop(colA, colB).perform();
		
		driver.navigate().to("https://www.flipkart.com/");
		
		WebElement mobiles = driver.findElement(By.xpath("(//div[@class='YBLJE4'])[2]"));
		
		ac.contextClick(mobiles).perform();
		
		//Keyboard actions
		
		Robot r = new Robot();
		
		for(int i = 1; i <= 3; i++) {
			
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		}
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
	}

}
