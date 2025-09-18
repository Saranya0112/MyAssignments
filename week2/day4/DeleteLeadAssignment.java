package week2.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class DeleteLeadAssignment {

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
		driver.findElement(By.linkText("Leads")).click();
		
		driver.findElement(By.linkText("Find Leads")).click();
		driver.findElement(By.linkText("Phone")).click();
		
		WebElement countrycode = driver.findElement(By.name("phoneCountryCode"));
		countrycode.clear();
		countrycode.sendKeys(" ");
		
		WebElement areacode = driver.findElement(By.name("phoneAreaCode"));
		areacode.sendKeys(" ");
		
		WebElement phoneNumber = driver.findElement(By.name("phoneNumber"));
		phoneNumber.sendKeys("99");
		
		driver.findElement(By.id("ext-gen334")).click();
		
		WebElement leadID = driver.findElement(By.xpath("(//a[@class='linktext'])[4]"));
		String searchleadID = leadID.getText();
		
		System.out.println("Search Result of Lead Id is: "+searchleadID);
		
		leadID.click();
		//DeleteLead
		driver.findElement(By.className("subMenuButtonDangerous")).click();
		
		driver.findElement(By.linkText("Find Leads")).click();
		
		WebElement enterLeadID = driver.findElement(By.xpath("//input[@name='id']"));
		enterLeadID.sendKeys(searchleadID);
		
		driver.findElement(By.xpath("//a[@class='selected']")).click();
		
		WebElement noRecords = driver.findElement(By.className("x-paging-info"));
		String messageCheck = noRecords.getText();
		
		System.out.println(messageCheck);
		
		
	}

}
