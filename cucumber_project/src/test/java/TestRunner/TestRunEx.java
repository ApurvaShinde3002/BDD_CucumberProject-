package TestRunner;

import org.junit.runner.RunWith;

//import io.cucumber.junit.Cucumber;
//import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		features={"Features//SwagLab.feature"},
		
		glue= {"Swaglab"},
		
		dryRun=false,
		
		monochrome=true,
		plugin= {"pretty","html:target/cucumber-reports"}
			
		)

public class TestRunEx extends AbstractTestNGCucumberTests {

}
