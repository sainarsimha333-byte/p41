package Task1;



import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.*;

public class Task {
 
	public static WebDriver driver;
	Actions ac;
	@BeforeClass
	public void OpenURL() {
		driver=new ChromeDriver();
		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/admin/viewSystemUsers");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	@Test(priority=1)
	public void login() {
		driver.findElement(By.xpath("//input[@name='username']")).sendKeys("Admin");
		driver.findElement(By.xpath("//input[@name='password']")).sendKeys("admin123");
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Test(priority=2)
	public void AddUser() throws InterruptedException {
		ac=new Actions(driver);
		driver.findElement(By.xpath("//button[text()=' Add ']")).click();
		Thread.sleep(5000);
		driver.findElement(By.xpath("(//div[text()='-- Select --'])[1]")).click();
		ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ENTER).perform();
        Thread.sleep(6000);
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ENTER).perform();
		driver.findElement(By.xpath("(//div[text()='-- Select --'])")).click();
		Thread.sleep(3000);
		ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ENTER).perform();
		Thread.sleep(2000);
		String password="Sai@123";
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("Bruce Wills");
		Thread.sleep(3000);
		WebElement e1=driver.findElement(By.xpath("(//input[@type='password'])[1]"));
		WebElement e2=driver.findElement(By.xpath("(//input[@type='password'])[2]"));
		Thread.sleep(3000);
		e1.sendKeys(password);
		Thread.sleep(3000);
		e2.sendKeys(password);
		driver.findElement(By.xpath("//button[@type='submit']")).click();
	}
	@Test(priority=3)
	public void SearchUser() throws InterruptedException {
		Thread.sleep(20000);
		driver.findElement(By.xpath("(//input[@class='oxd-input oxd-input--active'])[2]")).sendKeys("Bruce Wills");
		Thread.sleep(3000);
		driver.findElement(By.xpath("(//div[text()='-- Select --'])[1]")).click();
		ac.sendKeys(Keys.ARROW_DOWN).perform();
		ac.sendKeys(Keys.ENTER).perform();
		driver.findElement(By.xpath("//input[@placeholder='Type for hints...']")).sendKeys("li");
		Thread.sleep(6000);
		ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ENTER).perform();
        driver.findElement(By.xpath("//div[text()='-- Select --']")).click();
        ac.sendKeys(Keys.ARROW_DOWN).perform();
        ac.sendKeys(Keys.ENTER).perform();
        driver.findElement(By.xpath("//button[@type='submit']")).click();
        Thread.sleep(15000);
	}
	
	@AfterClass
	public void CloseURL() {
		driver.close();
	}
}


