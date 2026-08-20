package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import utilities.TestContext;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context)
    {
        this.context=context;
    }

    @Before
    public void setUp(Scenario scenario)
    {
        System.out.println("Before starting the scenario :"+scenario.getName());
    }

    @After
    public void tearDown(Scenario scenario)
    {
        if (scenario.isFailed())
        {
            byte[] failedscreenshot=((TakesScreenshot)context.driver).getScreenshotAs(OutputType.BYTES);
            scenario.attach(failedscreenshot,"image/png","failed screenshot");
        }
        context.quitDriver();

    }

}
