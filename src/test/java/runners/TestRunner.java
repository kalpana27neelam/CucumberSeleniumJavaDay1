package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;
@CucumberOptions(
        features = "./src/test/resources/features",
        glue={"stepDefinitions","hooks"},
        monochrome=true,
        dryRun=false,
        plugin={"pretty","html:test-output/cucumber-report.html"}
)
public class TestRunner extends AbstractTestNGCucumberTests {


    @Override
    @DataProvider(parallel=true)
    public Object[][] scenarios()
    {
        return super.scenarios();
    }
}
