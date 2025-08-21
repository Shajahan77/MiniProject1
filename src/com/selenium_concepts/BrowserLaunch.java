package com.selenium_concepts;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class BrowserLaunch {

	public static void main (String[]args) {
		
		//Step 1 --> To launch the browser
		
	// Parent                   Child	
	//  Interface	            Class      --> Upcasting
		WebDriver driver = new EdgeDriver();
		
		//Step 2 --> To launch the Url
		//get ---> Launch the particular url
		driver.get("https://www.flipkart.com/");
		
		//getTitle ---> to get the current title of the site

		String title = driver.getTitle();
		System.out.println(title);
		
		//getCurrentUrl---> to get the current url of the site

		String currentUrl = driver.getCurrentUrl();
		System.out.println(currentUrl);
		
		//Maximize the window
		
		driver.manage().window().maximize();
		
		//Navigation methods
		//to --> It will navigate to the next Url
		
		driver.navigate().to("https://www.makemytrip.com/");

		String title1 = driver.getTitle();
		System.out.println(title1);
		
		//back  -> it back from the current page.
		
		driver.navigate().back();
		
		//forward  -> it forward to the next page.
		driver.navigate().forward();
		
		String currentUrl1 = driver.getCurrentUrl();
		System.out.println(currentUrl1);
		
		//refresh -> it refresh the site.
		driver.navigate().refresh();
		
		//quit: it will terminate the entire browser session
		driver.quit();
	}
}