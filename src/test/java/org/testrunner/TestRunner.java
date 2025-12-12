package org.testrunner;
import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
    features = "src/test/resources/Login.feature",
    glue = "org.stepdefinition",
    monochrome = true,
    plugin = {
        "pretty",
        "html:Report/HtmlReport.html",
        "json:Report/JsonReport.json",
        "junit:Report/JunitReport.xml"
    },
    dryRun = false
)

public class TestRunner {

}
