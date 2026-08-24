package kkkk;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Formautomation3 {
	public static void main(String[]args) throws InterruptedException {
			
			WebDriver practice=new ChromeDriver();
			practice.get("https://qavalidation.com/demo-form/");
			
		JavascriptExecutor js=(JavascriptExecutor) practice;
		js.executeScript("window.scrollBy(0,1000)");
		Thread.sleep(2000);
		practice.findElement(By.id("g4072-fullname")).sendKeys("Neelambigai");
		practice.findElement(By.id("g4072-email")).sendKeys("k.navi0611@gmail.com");
		
		practice.findElement(By.id("g4072-phonenumber")).sendKeys("8270169909");
		Select gender=new Select(practice.findElement(By.id("g4072-gender")));
		gender.selectByVisibleText("Female");
		
		practice.findElement(By.xpath("//*[@id=\"g4072-yearsofexperience-2\"]")).click();
		practice.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[6]/fieldset/p[1]/input")).click();
		practice.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[6]/fieldset/p[3]/input")).click();
		
		Select Tools=new Select(practice.findElement(By.id("g4072-qatools")));
		Tools.selectByVisibleText("Appium");
		
		practice.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[8]/textarea")).sendKeys("Nothing");
		practice.findElement(By.xpath("//*[@id=\"contact-form-4072\"]/form/div[9]/button")).click();
	}
	

}
