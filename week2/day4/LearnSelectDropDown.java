package week2.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class LearnSelectDropDown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		ChromeOptions options = new ChromeOptions();
		options.addArguments("guest");
		ChromeDriver driver = new ChromeDriver(options);
		// step 2 : load the url using .get() and maximize the window
		driver.manage().window().maximize();
		driver.get("http://leaftaps.com/opentaps/control/login");
		// step 3 : locate the username field
		WebElement userName = driver.findElement(By.id("username"));
		// step 4 : Enter the valid username --> "demosalesmanager"
		userName.sendKeys("demosalesmanager");
		// step 5 : Locate the password field
		WebElement password = driver.findElement(By.name("PASSWORD"));
		// step 6 : Enter the valid password --> "crmsfa" for the given username
		password.sendKeys("crmsfa");
		// step 7 : Locate the login button then click it
		driver.findElement(By.className("decorativeSubmit")).click();
		// step 8 : Print the title of the page
		driver.findElement(By.partialLinkText("CRM")).click();
		String titleOfTheLeaftaps = driver.getTitle();
		System.out.println(titleOfTheLeaftaps);
		driver.findElement(By.linkText("Leads")).click();
		driver.findElement(By.linkText("Create Lead")).click();
		//Provide Values for Mandatory fields
		WebElement companyName = driver.findElement(By.id("createLeadForm_companyName"));
		companyName.sendKeys("TestLeaf");
		WebElement firstName = driver.findElement(By.id("createLeadForm_firstName"));
		firstName.sendKeys("Saranya");
		WebElement lastName = driver.findElement(By.id("createLeadForm_lastName"));
		lastName.sendKeys("Manoharan");
			
		// step 9 :  identify the element & instantiate the select class
		WebElement selectDropdown = driver.findElement(By.id("createLeadForm_dataSourceId"));
		Select option = new Select(selectDropdown);
		//option.selectByValue("LEAD_EMPLOYEE");
		option.selectByIndex(4);
		WebElement automobileCamp = driver.findElement(By.id("createLeadForm_marketingCampaignId"));
		Select automobileCampOption = new Select(automobileCamp);
		automobileCampOption.selectByVisibleText("Automobile");
		WebElement ownership = driver.findElement(By.id("createLeadForm_ownershipEnumId"));
		Select ownershipOption = new Select(ownership);
		ownershipOption.selectByValue("OWN_CCORP");
		Thread.sleep(4000);
		driver.findElement(By.name("submitButton")).click();
		String title = driver.getTitle();
		System.out.println("The title is:"+title);
		driver.close();
		
		
	}

}
