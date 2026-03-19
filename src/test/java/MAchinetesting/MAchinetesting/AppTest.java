package MAchinetesting.MAchinetesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class AppTest {

	@Test 
	public void reqFormTest() throws Throwable {
	WebDriver driver=new ChromeDriver();
	driver.get("https://demo.automationtesting.in/Register.html");
	driver.manage().window().maximize();

	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[1]/div[1]/input")).sendKeys("John");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[1]/div[2]/input")).sendKeys("David");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[2]/div/textarea")).sendKeys("Kochi,Kerala");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[3]/div[1]/input")).sendKeys("john@test.com");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[4]/div/input")).sendKeys("9876543210");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[5]/div/label[1]")).click();
	driver.findElement(By.id("checkbox1")).click();
	driver.findElement(By.id("checkbox2")).click();
	driver.findElement(By.id("msdd")).click();
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[7]/div/multi-select/div[2]/ul/li[16]/a")).click();
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[7]/div/multi-select/div[2]/ul/li[8]")).click();
	Thread.sleep(2000);
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[8]/div/select/option[39]")).click();
	driver.findElement(By.id("country")).sendKeys("India");
	driver.findElement(By.id("yearbox")).sendKeys("1998");
	driver.findElement(By.xpath("/html/body/section/div/div/div[2]/form/div[11]/div[2]/select/option[6]")).click();  
	driver.findElement(By.id("daybox")).sendKeys("15");
	driver.findElement(By.id("firstpassword")).sendKeys("Test@123");
    driver.findElement(By.id("secondpassword")).sendKeys("Test@123");
    driver.findElement(By.id("imagesrc")).sendKeys("C:\\Users\\iamab\\Desktop\\sample.jpg");
    driver.findElement(By.id("Button1")).click();

    
    
    driver.quit();
    }
}
