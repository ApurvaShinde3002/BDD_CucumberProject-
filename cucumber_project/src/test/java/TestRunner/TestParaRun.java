package TestRunner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
 @CucumberOptions(
		
		features = {"C:/Users/apush/eclipse-workspace/cucumber_project/Featuresnew/ParaBankHook.feature"},
		
		glue= {"StepDefination"},
	
		dryRun=false,
		
		monochrome = true,
		
		plugin= {"pretty"}
		)





public class TestParaRun extends AbstractTestNGCucumberTests {
	
	

}
