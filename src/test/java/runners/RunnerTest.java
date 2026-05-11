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
        "html:target/cucumber-reports/cucumber.html"
//        "json:target/cucumber-reports/cucumber.json",
//        "junit:target/cucumber-reports/cucumber.xml"

}, monochrome = true,
        tags = "@LoginCase3"

)

public class RunnerTest {
}
