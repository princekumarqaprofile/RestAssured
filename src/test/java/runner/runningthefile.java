package runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Feature",
    glue = {"stepDefination"},   // must match your package name
    plugin = {"pretty", "html:target/cucumber-reports"},
    monochrome = true
)
public class runningthefile {
}
