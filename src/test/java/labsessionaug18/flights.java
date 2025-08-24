package labsessionaug18;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class flights {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions chromeOptions=new ChromeOptions();
		WebDriverManager.chromedriver().setup();
		WebDriver driver=new ChromeDriver(chromeOptions);
		driver.get("https://phptravels.net/");
		driver.manage().window().maximize();
		
		//select the way
		WebElement oneway=driver.findElement(By.xpath("//select[@class='flight_way form-select form-select-sm px-3 rounded-2 border']"));
		oneway.click();
		
		
		//select the economy
		WebElement economy=driver.findElement(By.xpath("//select[@id='flight_type']"));
		economy.click();
		
		//select the from
		WebElement from=driver.findElement(By.xpath("//input[@name='from']"));
		from.click();
		
		//select the to
		WebElement to=driver.findElement(By.xpath("//input[@name='to']"));
		to.click();
				
		//select the date
		WebElement date=driver.findElement(By.xpath("//input[@id='departure']"));
		date.click();
		
		//select the travellers
		WebElement travellers=driver.findElement(By.xpath("//div[@id='tab-flights']//p[1]"));
		travellers.click();
		
		//select the search
		WebElement search=driver.findElement(By.xpath("//button[@id='flights-search']//*[name()='svg']"));
		search.click();
	}
					

}
