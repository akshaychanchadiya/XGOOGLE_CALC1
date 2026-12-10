package demo;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

public class TestCases {
    ChromeDriver driver;
    public TestCases()
    {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest()
    {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    
    public void testCase01() throws InterruptedException{
        System.out.println("Start Test case: testCase01");
        driver.get("https://www.google.com");
        driver.findElement(By.xpath("//textarea[@aria-label='Search']")).sendKeys("calculator",Keys.ENTER);
        Thread.sleep(20000);
        String url = driver.getCurrentUrl();
        if(url.contains("calculator"))
        {
            System.out.println("Google Calculator loads successfully");
        } else {
            System.out.println("Google Calculator does not load successfully");
        }

        String initialValue = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
        if (initialValue.equals("0")) {
            System.out.println("Initial display is zero");
        } else {
            System.out.println("Initial display is not zero: " + initialValue);
}

        System.out.println("end Test case: testCase01");
    }

    public void testCase02() throws InterruptedException{
        System.out.println("Start Test case: testCase02");
        driver.get("https://www.google.com");
        driver.findElement(By.xpath("//textarea[@aria-label='Search']")).sendKeys("calculator",Keys.ENTER);
        Thread.sleep(20000);

        driver.findElement(By.xpath("//div[@jsname='Ax5wH']")).click(); // Click on 5
        driver.findElement(By.xpath("//div[@jsname='XSr6wc']")).click(); // Click on +
        driver.findElement(By.xpath("//div[@jsname='rk7bOd']")).click(); // Click on 7
        driver.findElement(By.xpath("//div[@jsname='Pt8tGc']")).click(); // Click on =

        String addResult = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
        if(addResult.equals("12")) {
            System.out.println("Addition result is correct: " + addResult);
        } else {
            System.out.println("Addition result is incorrect: " + addResult);
        }

        driver.findElement(By.xpath("//div[@jsname='SLn8gc']")).click();

        driver.findElement(By.xpath("//div[@jsname='N10B9']")).click(); // Click on 1
        driver.findElement(By.xpath("//div[@jsname='Ax5wH']")).click(); // Click on 5
        driver.findElement(By.xpath("//div[@jsname='pPHzQc']")).click(); // Click on -
        driver.findElement(By.xpath("//div[@jsname='T7PMFe']")).click(); // Click on 8
        driver.findElement(By.xpath("//div[@jsname='Pt8tGc']")).click(); // Click on =

        String subResult = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
        if(subResult.equals("7")) {
            System.out.println("Subtraction result is correct: " + subResult);
        } else {
            System.out.println("Subtraction result is incorrect: " + subResult);
        }

        System.out.println("end Test case: testCase02");

    }


    public void testCase03() throws InterruptedException{
        System.out.println("Start Test case: testCase03");
        driver.get("https://www.google.com");
        driver.findElement(By.xpath("//textarea[@aria-label='Search']")).sendKeys("calculator",Keys.ENTER);
        Thread.sleep(20000);

        driver.findElement(By.xpath("//div[@jsname='N10B9']")).click(); // Click on 1
        driver.findElement(By.xpath("//div[@jsname='bkEvMb']")).click(); // Click on 0
        driver.findElement(By.xpath("//div[@jsname='YovRWb']")).click(); // Click on *
        driver.findElement(By.xpath("//div[@jsname='KN1kY']")).click(); // Click on 3
        driver.findElement(By.xpath("//div[@jsname='Pt8tGc']")).click(); // Click on =

        String mulResult = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
        if(mulResult.equals("30")) {
            System.out.println("Multiplication result is correct: " + mulResult);
        } else {
            System.out.println("Multiplication result is incorrect: " + mulResult);
        }

        driver.findElement(By.xpath("//div[@jsname='SLn8gc']")).click();
        String clrValue = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
         if (clrValue.equals("0")) {
            System.out.println("Display is clear");
        } else {
            System.out.println("Display is not clear and displayed value is: " + clrValue);
        }


        System.out.println("end Test case: testCase03");
    }

    public void testCase04() throws InterruptedException{
        System.out.println("Start Test case: testCase04");
        driver.get("https://www.google.com");
        driver.findElement(By.xpath("//textarea[@aria-label='Search']")).sendKeys("calculator",Keys.ENTER);
        Thread.sleep(20000);

        driver.findElement(By.xpath("//div[@jsname='lVjWed']")).click(); // Click on 2
        driver.findElement(By.xpath("//div[@jsname='bkEvMb']")).click(); // Click on 0
        driver.findElement(By.xpath("//div[@jsname='WxTTNd']")).click(); // Click on /
        driver.findElement(By.xpath("//div[@jsname='xAP7E']")).click(); // Click on 4
        driver.findElement(By.xpath("//div[@jsname='Pt8tGc']")).click(); // Click on =

        String divResult = driver.findElement(By.xpath("//span[@jsname='VssY5c']")).getText();
        if(divResult.equals("5")) {
            System.out.println("Division  result is correct: " + divResult);
        } else {
            System.out.println("Division  result is incorrect: " + divResult);
        }



        System.out.println("end Test case: testCase04");
    }

}
