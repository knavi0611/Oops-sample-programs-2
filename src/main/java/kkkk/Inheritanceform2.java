package kkkk;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Inheritanceform2 {
	WebDriver Apple=new ChromeDriver();
	
	//launch browser
	public void launchbrowser() {
		Apple.manage().window().maximize();
		Apple.get("https://demoqa.com/automation-practice-form");
	}
	
	//fill form
	
 public void fillform() throws InterruptedException {
	
	Apple.findElement(By.id("firstName")).sendKeys("Neelambigai");
	Apple.findElement(By.id("lastName")).sendKeys("Kumar");
	Apple.findElement(By.id("userEmail")).sendKeys("k.navi0611@gmail.com");
	Apple.findElement(By.xpath("/html/body/div[1]/div/div/div/div[2]/div[1]/form/div[3]/div[2]/div[2]/input")).click();
	Apple.findElement(By.id("userNumber")).sendKeys("8270169909");
		JavascriptExecutor js=(JavascriptExecutor) Apple;
		js.executeScript("window.scrollBy(0,300)");
	Thread.sleep(500);
	
	Apple.findElement(By.id("dateOfBirthInput")).click();
	
	Select month = new Select(
	        Apple.findElement(By.className("react-datepicker__month-select")));
	month.selectByVisibleText("November");

	Select year = new Select(
	        Apple.findElement(By.className("react-datepicker__year-select")));
	year.selectByVisibleText("2002");
	
	Apple.findElement(By.xpath("//*[@id=\"dateOfBirth\"]/div[2]/div[2]/div/div/div/div/div[2]/div[2]/div[2]/div[4]")).click();
		
	WebElement subject = Apple.findElement(By.id("subjectsInput"));
	subject.sendKeys("Computer Science");
	subject.sendKeys(Keys.ENTER);
	
	WebElement subject1 = Apple.findElement(By.id("subjectsInput"));
	subject1.sendKeys("Maths");
	subject1.sendKeys(Keys.ENTER);
	
		Apple.findElement(By.id("hobbies-checkbox-1")).click();
		Apple.findElement(By.id("hobbies-checkbox-2")).click();
		Apple.findElement(By.id("uploadPicture")).sendKeys("C:\\Users\\azeel\\OneDrive\\Desktop\\cartoon.jpeg");
		Apple.findElement(By.id("currentAddress")).sendKeys("plot:164,Anna nagar,Madurai.");
		
		WebElement state=Apple.findElement(By.id("react-select-3-input"));
		state.sendKeys("Haryana");
		state.sendKeys(Keys.ENTER);
		
		WebElement city = Apple.findElement(By.id("react-select-4-input"));
		city.sendKeys("Karnal");
		city.sendKeys(Keys.ENTER);
		
		Apple.findElement(By.id("submit")).click();
		Apple.findElement(By.id("closeLargeModal")).click();
 }
 
		
		//close browser
		public void closebrowser() {
			Apple.quit();
		}
		
		//main method
		
		public static void main(String[]args)throws InterruptedException {
			Inheritanceform2 navi2=new Inheritanceform2();
			navi2.launchbrowser();
			navi2.fillform();
			Thread.sleep(3000);
			navi2.closebrowser();
			
		}
	
}
