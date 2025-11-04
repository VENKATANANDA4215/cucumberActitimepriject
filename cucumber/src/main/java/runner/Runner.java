package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
		features = "featureFiles/Actitime.feature",
		glue = "stepdefination"
		)
public class Runner extends AbstractTestNGCucumberTests{
	
}
