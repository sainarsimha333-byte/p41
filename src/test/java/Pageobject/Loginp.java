package Pageobject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginp {
    public static WebDriver driver;

    public Loginp(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@name='username']")WebElement username;
    @FindBy(xpath = "//input[@name='password']")WebElement password;
    @FindBy(xpath = "//button[@type='submit']")WebElement submit;
    
  
    
    public void Enter_UserName() {
    	username.sendKeys("Admin");
    	
    }
    public void Enter_Password() {
    	password.sendKeys("admin123");
    }
    public void Click() {
    	submit.click();
    }
}


