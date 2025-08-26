package cucumber;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/test/resources/features",    // path to feature files
        glue = "stepDefinitions",                     // package with step definitions
        plugin = {"pretty", "html:target/cucumber-reports.html"}, // reports
        monochrome = true,                            // readable console output
        dryRun = false                                // true = check steps without execution
)
public class cukesRunner {
    // Empty class; annotations handle everything
}



