package week2.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class EditLeadAssignment {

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
		driver.findElement(By.linkText("Create Lead")).click();
		
		//Using Xpath entering the below fields
		WebElement valueOfCompanyName = driver.findElement(By.xpath("(//input[@name='companyName'])[2]"));
		valueOfCompanyName.sendKeys("TestLeaf");
		
		WebElement valueOfFirstName = driver.findElement(By.xpath("(//input[@id='createLeadForm_firstName'])[1]"));
		valueOfFirstName.sendKeys("Testing111");
		
		WebElement valueOfLastName = driver.findElement(By.xpath("//input[@id='createLeadForm_lastName']"));
		valueOfLastName.sendKeys("Test");
		
		WebElement valueOfFirstNamelocal = driver.findElement(By.xpath("//input[@id='createLeadForm_firstNameLocal']"));
		valueOfFirstNamelocal.sendKeys("TestLocalName");
		
		//any Locator of Your Choice.
		WebElement department = driver.findElement(By.id("createLeadForm_departmentName"));
		department.sendKeys("Software Tester");
		
		WebElement description = driver.findElement(By.id("createLeadForm_description"));
		description.sendKeys("I am a Software Tester");
		
		WebElement eMail = driver.findElement(By.id("createLeadForm_description"));
		eMail.sendKeys("Test123@gmail.com");
		
		WebElement state = driver.findElement(By.id("createLeadForm_generalStateProvinceGeoId"));
		Select stateValue = new Select(state);
		stateValue.selectByVisibleText("New York");
		
		driver.findElement(By.className("smallSubmit")).click();
		
		driver.findElement(By.xpath("(//a[@class='subMenuButton'])[3]")).click();
		
		driver.findElement(By.id("updateLeadForm_description")).clear();
		
		WebElement importantNote = driver.findElement(By.id("updateLeadForm_importantNote"));
		importantNote.sendKeys("added text by tester");
		
		driver.findElement(By.xpath("(//input[@class='smallSubmit'])[1]")).click();
		
		String title = driver.getTitle();
		
		System.out.println("The Title is: " +title);
		
		if(title.contains("Open"))
		{
			System.out.println("The Title is: " +title);
		}
		else
		{
			System.out.println("The Title is not same as "+title);
		}
		driver.close();
	}

}
