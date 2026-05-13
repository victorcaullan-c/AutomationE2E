package runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

import java.util.Locale;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",
        glue = {
                "steps",
                "config"
        },plugin = {
                "pretty",
        "html:reports/cucumber-reports/cucumber.html"


}, monochrome = true,
        tags = "@LoginCase3"

)

public class RunnerTest {
}
