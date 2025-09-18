package week2.day4;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

public class CreateAcountAssignment {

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
		accountName.sendKeys("Kalainilan11");
		
		WebElement accountDiscription = driver.findElement(By.name("description"));
		accountDiscription.sendKeys("Selenium Automation Tester");
		
		WebElement industry = driver.findElement(By.name("industryEnumId"));
		Select industryOptions = new Select(industry);
		industryOptions.selectByIndex(3);
		
		WebElement ownership = driver.findElement(By.name("ownershipEnumId"));
		Select ownershipOptions = new Select(ownership);
		ownershipOptions.selectByVisibleText("S-Corporation");
		
		WebElement source = driver.findElement(By.name("dataSourceId"));
		Select sourceOptions = new Select(source);
		sourceOptions.selectByValue("LEAD_EMPLOYEE");
		
		WebElement marketingCampaign = driver.findElement(By.name("marketingCampaignId"));
		Select marketingCampOptions = new Select(marketingCampaign);
		marketingCampOptions.selectByIndex(6);
		
		WebElement state = driver.findElement(By.name("generalStateProvinceGeoId"));
		Select stateOptions = new Select(state);
		stateOptions.selectByValue("TX");
		
		driver.findElement(By.className("smallSubmit")).click();
		
		WebElement verifyAccName = driver.findElement(By.className("tabletext"));
		//String accName = ((Object) driver).getText(verifyAccName);
	
		if(verifyAccName.equals(accountName))
		{
			System.out.println("The account name is displayed correctly"+accountName);
		}
		driver.close();
	}

}
