

package testrunners;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
		  features = "src/test/resources/features",
		  glue = {"stepdefinitions", "hooks"},
		  plugin = {"pretty", "html:reports/cucumber-html-report.html",
				  
			        "json:reports/cucumber-report.json",
			         "io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm"
				  
				  },
		  monochrome = true
		)
public class TestRunner {}



