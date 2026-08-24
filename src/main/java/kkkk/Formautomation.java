package kkkk;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Formautomation {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver neela=new ChromeDriver();
		neela.get("https://proleed.academy/exercises/selenium/automate-the-signup-form-using-selenium-webdriver.php");
	JavascriptExecutor js=(JavascriptExecutor) neela;
	js.executeScript("window.scrollBy(0,500)");
	Thread.sleep(2000);

		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[1]/div/input")).sendKeys("Neelambigai");
		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[2]/div/input")).sendKeys("Kumar");
	    neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[5]/div/input")).sendKeys("11/06/2002");
		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[3]/div/div[1]/label/input")).click();
		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[6]/div/div[1]/input")).click();
		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[7]/div/div[3]/input")).click();
		neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[7]/div/div[4]/input")).click();
		
		Select navee=new Select(neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[4]/div/select")));
		navee.selectByIndex(1);
		navee.selectByVisibleText("2");
		
		Select navee1=new Select(neela.findElement(By.xpath("/html/body/div[3]/div/div[2]/div/form/div[8]/div/select")));
		navee1.selectByIndex(2);
		navee1.selectByVisibleText("Albania");
		
		neela.findElement(By.id("photo")).sendKeys("C:\\Users\\azeel\\OneDrive\\Desktop\\cartoon.jpeg");
	}

}
