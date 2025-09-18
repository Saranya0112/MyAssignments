package week2.day3;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class FacebookLogin {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("Guest");
		ChromeDriver driver=new ChromeDriver(options);
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement eMail = driver.findElement(By.id("email"));
		eMail.sendKeys("testleaf.2023@gamil.com");
		WebElement password = driver.findElement(By.name("pass"));
		password.sendKeys("Tuna@321");
		driver.findElement(By.name("login")).click();
		driver.findElement(By.partialLinkText("account")).click();
		String title = driver.getTitle();
		System.out.println(title);
		String expectedTitle = "Forgotten Password | Can't Log In | Facebook";
		if(title.equals(expectedTitle))
		{
			System.out.println("Title is same");
		}
		driver.close();
	}

}
