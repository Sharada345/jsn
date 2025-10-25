package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class Groups {
	
	WebDriver driver;
	@Test(priority=1,groups= {"sanity","regression"})	
	void OpenApp()
	{
		driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/index.php");
		//Thread.sleep(3000);
		
		driver.manage().window().maximize();

	}
	
	@Test(priority=2,groups= {"regression"})
	void Login() 
	{
		driver.findElement(By.name("uid")).sendKeys("mngr639230");
		driver.findElement(By.name("password")).sendKeys("mYhUbAb");
		//Thread.sleep(3000);
		
		driver.findElement(By.name("btnLogin")).click();
	}
	
	@Test(priority=3,groups= {"sanity","regression"})
	
	void Search()
	{
		System.out.println("I am an automation Tester");
		
	}
	
	@Test(priority=4, groups= {"sanity"})
	void CloseApp()
	
	{
		driver.close();
	}
	
	
	
	
	
	
	
	

}
