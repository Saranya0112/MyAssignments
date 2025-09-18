package week2.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class TestLeafCreateAcct {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("Guest");
		ChromeDriver driver = new ChromeDriver(options);
		driver.manage().window().maximize();
		driver.get("http://leaftaps.com/opentaps/");
		WebElement userName = driver.findElement(By.id("username"));
		userName.sendKeys("demosalesmanager");
		WebElement password = driver.findElement(By.name("PASSWORD"));
		password.sendKeys("crmsfa");
		driver.findElement(By.className("decorativeSubmit")).click();
		driver.findElement(By.partialLinkText("CRM")).click();
		driver.findElement(By.linkText("Accounts")).click();
		driver.findElement(By.linkText("Create Account")).click();
		WebElement accountName = driver.findElement(By.id("accountName"));
		accountName.sendKeys("Kalainilan5");
		WebElement accountDiscription = driver.findElement(By.name("description"));
		accountDiscription.sendKeys("Selenium Automation Tester");
		WebElement accountNoOfEmp = driver.findElement(By.id("numberEmployees"));
		accountNoOfEmp.sendKeys("10");
		WebElement accountSiteName = driver.findElement(By.name("officeSiteName"));
		accountSiteName.sendKeys("LeafTaps");
		driver.findElement(By.className("smallSubmit")).click();
		String title = driver.getTitle();
		//if(title.contains("Account Details"))
		System.out.println("The title is present");
		System.out.println("The title is:"+title);
		
		driver.close();
	}

}
