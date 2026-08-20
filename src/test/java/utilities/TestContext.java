package utilities;

import org.openqa.selenium.WebDriver;

import java.time.Duration;

/*
One TestContext object is created per scenario — PicoContainer handles that automatically,
which is what makes this safe for parallel execution later (each scenario/thread gets its own isolated driver,
no shared static state).
 */
public class TestContext {

    public WebDriver driver;

    public TestContext()
    {
        String browser=ConfigReader.getPropertyValue("browser");
        Boolean headless=Boolean.parseBoolean(ConfigReader.getPropertyValue("headless"));
        // one driver will be created for one scenario.
        driver=DriverFactory.createDriver(browser,headless);

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        //driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(Long.parseLong(ConfigReader.getPropertyValue("implicitlyWait"))));

    }

    public void quitDriver()
    {
        if (driver!=null)
        {
            driver.quit();
        }
    }
}
