package TestNG;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class AnnotationAndPriorities3 {
	
	WebDriver driver;
	@Test(priority=1)	
	void OpenApp()
	{
		driver= new EdgeDriver();
		driver.get("https://demo.guru99.com/V4/index.php");
		//Thread.sleep(3000);
		
		driver.manage().window().maximize();

	}
	
	@Test(priority=2,dependsOnMethods = {"OpenApp"},dataProvider="DP")
	void Login(String email,String Password) 
	{
		driver.findElement(By.name("uid")).sendKeys(email);
		driver.findElement(By.name("password")).sendKeys(Password);
		//Thread.sleep(3000);
		
		driver.findElement(By.name("btnLogin")).click();
	}
	
	@Test(priority=3)
	
	void Search()
	{
		System.out.println("I am an automation Tester");
		
	}
	
	@Test(priority=4,dependsOnMethods = {"Search"})
	void CloseApp()
	
	{
		driver.close();
	}
	
	@DataProvider(name="DP")
	String [][] Login()
	{
		String data[][]= {
				
				{"sharadachelu@gmail.com","Password"},
				
				{"sch82950@gmail,com","Password"},
				{ "mngr639230","mYhUbAb"}
				
		};
		return data;
	}

}
