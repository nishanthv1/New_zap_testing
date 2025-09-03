package pdfCompare;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class testing_01 {

    public static void main(String[] args) throws InterruptedException {
        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Launch Chrome browser
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        
        
        //OrangeHRM login Page
        
        // Navigate to OrangeHRM
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
        
        //Type in the username in the username field
        WebElement usernameField = driver.findElement(By.xpath("//*[@name='username']"));
        
        usernameField.sendKeys("Admin");

        // types password in password field
        WebElement passwordField = driver.findElement(By.xpath("//*[@type='password']"));
        passwordField.sendKeys("admin123");
        
        WebElement LoginButton = driver.findElement(By.xpath("//*[text()=' Login ']"));
        LoginButton.click();
        
        //Create User in OrangeHRM
        WebElement AdminButton = driver.findElement(By.xpath("//*[@href='/web/index.php/admin/viewAdminModule']"));
        AdminButton.click();

      //Click Add button in Create user page
        WebElement AddButton = driver.findElement(By.xpath("//*[text()=' Add ']"));
        AddButton.click();
        
        //click on user role drop down
        WebElement UserRole = driver.findElement(By.xpath("//*[text()='-- Select --']"));
        UserRole.click();
        
        WebElement AdminRole = driver.findElement(By.xpath("(//*[text()='Admin'])[3]"));
        AdminRole.click();
        
        WebElement EmpName = driver.findElement(By.xpath("//*[@placeholder='Type for hints...']"));
        EmpName.sendKeys("joh");
        
        Thread.sleep(4000);
        WebElement EmployeeName = driver.findElement(By.xpath("//div[@class='oxd-autocomplete-option'][1]"));
        EmployeeName.click();
        
        //click on user status drop down
        WebElement UserStatus = driver.findElement(By.xpath("//*[text()='-- Select --']"));
        UserStatus.click();
        Thread.sleep(4000);
        WebElement EmployeeStatus = driver.findElement(By.xpath("//*[text()='Enabled']"));
        EmployeeStatus.click();
        
      //Type in the username in the username field
        WebElement username = driver.findElement(By.xpath("(//*[@class=\"oxd-input oxd-input--active\"])[2]")); 
        username.sendKeys("JohnDoe");

        // First Password
        WebElement password = driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        password.sendKeys("Password@123");
        
     // confirm Password
        WebElement passwordconfirm = driver.findElement(By.xpath("(//*[@class='oxd-input oxd-input--active'])[2]"));
        passwordconfirm.sendKeys("Password@123");
        
        WebElement SaveButton = driver.findElement(By.xpath("//*[text()=' Save ']"));
        SaveButton.click();
      
      //*[@class='oxd-input oxd-input--active oxd-input--error']
      
        // Print the title of the page
        System.out.println("Page Title: " + driver.getTitle());
        
        
        
        

        // Close the browser
        //driver.quit();
    }
}
