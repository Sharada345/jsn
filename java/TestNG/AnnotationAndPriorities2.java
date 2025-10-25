package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Test;

public class AnnotationAndPriorities2 {
	
	
	
	WebDriver driver;
	@Test(priority=1)	
	void OpenApp()
	{
		driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/index.php");
		//Thread.sleep(3000);
		
		driver.manage().window().maximize();

	}
	
	@Test(priority=2,dependsOnMethods = {"OpenApp"})
	void Login() 
	{
		driver.findElement(By.name("uid")).sendKeys("mngr63923");
		driver.findElement(By.name("password")).sendKeys("mYhUbAb");
		//Thread.sleep(3000);
		
		driver.findElement(By.name("btnLogin")).click();
	}
	
	@Test(priority=3,dependsOnMethods = {"Login"})
	
	void Search()
	{
		System.out.println("I am an automation Tester");
		
	}
	
	@Test(priority=4,dependsOnMethods = {"Search"})
	void CloseApp()
	
	{
		driver.close();
	}
	

}
