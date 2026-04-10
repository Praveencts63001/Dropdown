package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Parameters;

import utils.ConfigReader;

public class BaseTest {

    public static WebDriver driver;

    @BeforeTest
    @Parameters({"browser"})
    public void setUp(String browser) {
        switch(browser.toLowerCase()) {
        case "chrome":driver=new ChromeDriver();
        break;
        case "edge":driver=new EdgeDriver();
        break;
        default:System.err.println("Invalid Browser");
        }
        driver.manage().window().maximize();
        driver.get(ConfigReader.getProperty("url"));
        driver.manage().deleteAllCookies();
        System.out.println("--------" + browser + "--------");
        
   }

    @AfterTest
    public void tearDown() {
    		if(driver != null) {
    			 driver.quit();
    		}
    		System.out.println("-------------------------------");       
    }
}
