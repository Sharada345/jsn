package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class AnnotationAndPriroties {
	
	WebDriver driver;
	@Test(priority=1)	
	void OpenApp()
	{
		driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/index.php");
		//Thread.sleep(3000);
		
		driver.manage().window().maximize();

	}
	
	@Test(priority=3)
	void Login() 
	{
		driver.findElement(By.name("uid")).sendKeys("mngr639230");
		driver.findElement(By.name("password")).sendKeys("mYhUbAb");
		//Thread.sleep(3000);
		
		driver.findElement(By.name("btnLogin")).click();
	}
	
	@Test(priority=2)
	
	void Search()
	{
		System.out.println("I am an automation Tester");
		
	}
	
	@Test(priority=4)
	void CloseApp()
	
	{
		driver.close();
	}
	
	 
}
