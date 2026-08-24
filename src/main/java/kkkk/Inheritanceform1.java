package kkkk;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Inheritanceform1 {
	WebDriver uma=new ChromeDriver();
	
	// launch browser
	public void launchBrowser() {
		uma.manage().window().maximize();
		uma.get("https://qavalidation.com/demo-form/");
	}
	
	//Fill form
	public void fillform()throws InterruptedException {
		
        JavascriptExecutor js = (JavascriptExecutor) uma;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);
	
        uma.findElement(By.id("g4072-fullname")).sendKeys("Neelambigai");
		uma.findElement(By.id("g4072-email")).sendKeys("k.navi0611@gmail.com");
		uma.findElement(By.id("g4072-phonenumber")).sendKeys("8270169909");
		
		Select gender=new Select(uma.findElement(By.id("g4072-gender")));
		gender.selectByVisibleText("Female");
		
		uma.findElement(By.xpath("//*[@id=\"g4072-yearsofexperience-2\"]")).click();
		uma.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[6]/fieldset/p[1]/input")).click();
		uma.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[6]/fieldset/p[3]/input")).click();
		
		Select Tools=new Select(uma.findElement(By.id("g4072-qatools")));
		Tools.selectByVisibleText("Appium");
		
		uma.findElement(By.xpath("/html/body/div[1]/div[5]/div[2]/div/div/div/form/div[8]/textarea")).sendKeys("Nothing");
		uma.findElement(By.xpath("//*[@id=\"contact-form-4072\"]/form/div[9]/button")).click();
	}
	
	//close Browser
	public void closeBrowser() {
		uma.quit();
	}
	
	
	// main method
	public static void main(String[] args) throws InterruptedException {
		Inheritanceform1 navi1=new Inheritanceform1();
		navi1.launchBrowser();
		navi1.fillform();
		Thread.sleep(3000);
		navi1.closeBrowser();
	}
}
