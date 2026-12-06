package pompackage;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class pomclass {

	
	private WebDriver driver;
	private WebDriverWait wait;
	public pomclass(WebDriver driver) {
	this.driver=driver;
	wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	private By clickbrowseMenu                    = By.cssSelector("button[onclick='proceed_order(1);']");
	private By clickLoginOption                   = By.xpath("*//div[@onclick='javascript:login_pop();']");
	private By enteremail                         = By.xpath("*//input[@id='wo_hdr_ident_email']");
	private By clickContinue                      = By.cssSelector("button[id='woHdrIdentContinueBtn']");
	private By enterpassword                      = By.xpath("*//input[@id='user_pwd1']");
	private By clickLogingButton                  = By.xpath("*//button[@id='userLoginBtn']");
	private By loginiconvisibility                = By.cssSelector("span[id='custName']");
	public void clickbowsemenu() {
	wait.until(ExpectedConditions.elementToBeClickable(clickbrowseMenu)).click();
	}
	public void clickloginoption() {
	wait.until(ExpectedConditions.elementToBeClickable(clickLoginOption)).click();
	}
	public void enteremail(String email) {
	WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(enteremail));
	emailField.click();
	emailField.clear();
	emailField.sendKeys(email);
	}
	public void clickcontinue() {
	wait.until(ExpectedConditions.elementToBeClickable(clickContinue)).click();
	}
	public void enterpassword(String pass) {
	WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(enterpassword));
	passwordField.click();
	passwordField.clear();
	passwordField.sendKeys(pass);
	}
	public void clickloginbutton() {
	wait.until(ExpectedConditions.elementToBeClickable(clickLogingButton)).click();
	}
	public boolean isloginiconvisible() {
	try {
	wait.until(ExpectedConditions.invisibilityOfElementLocated(loginiconvisibility));
	return true;
	}catch(Exception e){
	return false;
	
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

	}

}
