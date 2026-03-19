package com.ng.practice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import groovyjarjarantlr4.v4.parse.ANTLRParser.action_return;
import jdk.jfr.Description;

public class JumiyaAddToCard {
	@Description("Jumiya Add To Card")
	@Test
	public void test001_Jumiya_AddToCard() throws InterruptedException {
		// Opening ChromeBrower for automation
		WebDriver driver = new ChromeDriver();
		// apply wait for page load and element to be load on execution time
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
		// Maximize Browser
		driver.manage().window().maximize();

		// Launching URL
		driver.get("https://www.jumia.com.ng/");
		// Accept All Cookies
		driver.findElement(By.xpath("//button[@value='all']")).click();
		// Search
		Thread.sleep(3000);
		try {
			WebElement weSearchBox = driver.findElement(By.xpath("//input[@id='fi-q']"));
			Thread.sleep(3000);
			weSearchBox.clear();
			Thread.sleep(3000);
			weSearchBox.sendKeys("Iphone 17 pro max");
		} catch (StaleElementReferenceException e) {
			Thread.sleep(3000);
			WebElement weSearchBox = driver.findElement(By.xpath("//input[@id='fi-q']"));
			Thread.sleep(3000);
			weSearchBox.clear();
			Thread.sleep(3000);
			weSearchBox.sendKeys("Iphone 17 pro max");
		}
		// Click on Search Button
		Thread.sleep(3000);
		try {
			driver.findElement(By.xpath("//button[@class='btn _prim _md -mls -fsh0']")).click();
		} catch (StaleElementReferenceException e) {
			Thread.sleep(3000);
			driver.findElement(By.xpath("//button[@class='btn _prim _md -mls -fsh0']")).click();
		}
		// click on searched phone and do add to card
		driver.findElement(By.xpath("(//div[text()='₦ 2,800,000'])[1]")).click();
		String strExpPhone = driver.findElement(By.xpath("//h1[@class='-fs20 -pts -pbxs']")).getText();
		// click on add to card
		driver.findElement(By.xpath("//form[@id='add-to-cart']//span[text()='Add to cart']")).click();
		// now check whether phone is added in add to card
		driver.findElement(By.xpath("//span[@id='ci']")).click();
		String strActualPhone = driver.findElement(By.xpath("//h3[@class='name']")).getText();
		WebElement weCountItem = driver.findElement(By.xpath("//h2[text()='Cart (1)']"));
		if (weCountItem.getText().contains("1") & strExpPhone.equalsIgnoreCase(strActualPhone)) {
			System.out.println("Phone added to add card history");
		} else {
			System.out.println("Empty Add To Card History");
		}
		driver.quit();
	}

}
