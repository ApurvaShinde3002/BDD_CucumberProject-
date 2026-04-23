package TestRunner;




//import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

//@RunWith(Cucumber.class)
@CucumberOptions(
		
		features = {"C:/Users/apush/eclipse-workspace/cucumber_project/Featuresnew/tags.feature"},
		
		glue= {"Swaglab"},
		//tags = "@UnitTest",
		tags= "@UnitTest or @SystemTest",
		//tags="@UnitTest and @SystemTest",
		//tags="@UnitTest and not @SystemTest",
		dryRun=false,
		
		monochrome = true,
		
		plugin= {"pretty","html:tags-reports.html"}
		)

public class TagFun extends AbstractTestNGCucumberTests  {

}
