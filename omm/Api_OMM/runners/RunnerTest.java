package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {
                "pretty",
                "html:target/default-cucumber-reports.html",
                "json:target/json-reports/cucumber.json",
                "junit:target/xml-report/cucumber.xml",
                "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm", // Allure raporları için plugin
                "rerun:target/failedRerun.txt"
        },
        features = {"src/test/java/Api_OMM/resources/features/api"},
        glue = {"Api_OMM.stepdefinitions","Api_OMM.hooks","Api_OMM.utilities"},
        tags = "@API123",
        dryRun =false



)
public class RunnerTest {
}
