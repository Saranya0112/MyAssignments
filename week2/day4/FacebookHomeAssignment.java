package week2.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class FacebookHomeAssignment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("Guest");
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://en-gb.facebook.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@data-testid='open-registration-form-button']")).click();
		
		WebElement firstName = driver.findElement(By.xpath("//input[@name='firstname']"));
		firstName.sendKeys("Saranya");
		
		WebElement LastName = driver.findElement(By.xpath("//input[@name='lastname']"));
		LastName.sendKeys("M");
		
		WebElement eMailOrNumber = driver.findElement(By.xpath("//input[@name='reg_email__']"));
		eMailOrNumber.sendKeys("1234567890");
		
		WebElement password = driver.findElement(By.xpath("//input[@name='reg_passwd__']"));
		password.sendKeys("Test@123");
		
		WebElement birthDay = driver.findElement(By.xpath("//select[@id='day']"));
		Select dayOption = new Select(birthDay);
		dayOption.selectByValue("1");
		
		WebElement birthMonth = driver.findElement(By.xpath("//select[@id='month']"));
		Select monthOption = new Select(birthMonth);
		monthOption.selectByValue("12");
		
		WebElement birthYear = driver.findElement(By.xpath("//select[@id='year']"));
		Select YearOption = new Select(birthYear);
		YearOption.selectByValue("1995");
		
		driver.findElement(By.xpath("(//input[@name='sex'])[1]")).click();
		
	}

}
