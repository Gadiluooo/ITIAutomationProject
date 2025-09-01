import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.*;

import java.io.File;
import java.time.Duration;

public class TestBase {
    protected WebDriver driver;

    @BeforeClass
    public void setUp()
    {
        ChromeOptions options = new ChromeOptions();
        options.addExtensions(new File("D:\\ITI\\ITIAutomationProject\\AdBlocker Stands 1.570.0.0.crx"));
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get("https://automationexercise.com/");
    }

    @AfterClass
    public void quit()
    {
        driver.quit();
    }
}
