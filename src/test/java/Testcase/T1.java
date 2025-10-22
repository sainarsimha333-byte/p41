package Testcase;

import org.testng.annotations.Test;

import Base.Base1;
import Pageobject.Loginp;



public class T1 extends Base1 {
	@Test
	
	public void login() throws InterruptedException {
		Loginp lp= new Loginp(driver);
		lp.Enter_UserName();
		lp.Enter_Password();
		lp.Click();
		Thread.sleep(7000);
	}
}
