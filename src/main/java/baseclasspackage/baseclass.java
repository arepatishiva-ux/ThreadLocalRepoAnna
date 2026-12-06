package baseclasspackage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;

public class baseclass {

	
	private static ThreadLocal<WebDriver>driver = new ThreadLocal<>();
	@BeforeMethod
	public void setup(){
	WebDriverManager.chromedriver().setup();
	WebDriver webDriver = new ChromeDriver();
	driver.set(webDriver);
	getDriver().manage().window().maximize();
	getDriver().get("https://www.food-order.net/index.php/web_orders/home/WUZNUlZO?uid=66fa54f5d8ecd");
	}
	public WebDriver getDriver() {
	return driver.get(); 
	}
	@AfterMethod
	public void teardown() {
	if(getDriver()!=null) {
	getDriver().quit();
	driver.remove();
	}
	}

}
