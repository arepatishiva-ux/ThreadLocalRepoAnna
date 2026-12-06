package testpackage;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import baseclasspackage.baseclass;
import pompackage.invalidpom;
import pompackage.pomclass;

        public class testclass extends baseclass{
        @Test(priority=1,groups= {"smoke"})
        public void verifyLoginTest() {
		pomclass login = new pomclass(getDriver());
		login.clickbowsemenu();
		login.clickloginoption();
		login.enteremail("arepatishiva@gmail.com");
		login.clickcontinue();
		login.enterpassword("12345678");
		login.clickloginbutton();
		boolean actualResult =login.isloginiconvisible();
		Reporter.log("loginiconvisibility:"+actualResult,true);
		Assert.assertTrue(actualResult,"login Icon is not visibile Login got Failed");
        }
        @Test(priority=2,groups= {"sanity"})
        public void testInvalidCredentials() {
        invalidpom invalid = new invalidpom(getDriver());
        invalid.clickbowsemenu();
        invalid.clickloginoption();
        invalid.enteremail("arepatishiva@gmail.com");
        invalid.clickcontinue();
        invalid.enterpassword("123456");
        invalid.clickloginbutton();
        boolean actualResult =invalid.isloginiconvisible();
        Reporter.log("loginiconvisibility:"+actualResult,true);
        Assert.assertTrue(actualResult,"Login Icon not visible Login got Failed Yaar");
        
        	
        
			
			
			
			
			
		
		


	
	
	
	
        }
	
	
	
	
        }
	
	
	
        
	
	


