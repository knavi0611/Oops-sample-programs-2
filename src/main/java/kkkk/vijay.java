package kkkk;



import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
public class vijay {
	
	WebDriver s=new ChromeDriver();
	
	@Test(enabled=false)
	
		public void like()
		{
       s.get("https://www.google.com");
		}
	
	/*@Test
	    public void form() throws InterruptedException {
	 	
		s.get("https://demoqa.com/automation-practice-form");
		s.findElement(By.id("firstName")).sendKeys("Neelambigai");
		s.findElement(By.id("lastName")).sendKeys("Kumar");
		s.findElement(By.id("userEmail")).sendKeys("k.navi0611@gmail.com");
		}*/
	
	@Test(priority=1)
	
	public void share()
	{
s.get("https://www.youtube.com");
	}

@Test(priority=2)
	public void select()
	{
s.get("https://www.facebook.com");
	}

@Test(priority=3)
public void click()
{
s.get("https://www.instagram.com");
}
}
