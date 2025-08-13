package runner;



import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import io.cucumber.testng.AbstractTestNGCucumberTests;


@RunWith(Cucumber.class)
@CucumberOptions(
    features = {"src//test//resources//FeatureFiles"}, // path to your feature files
    glue = {"superclass","stepdefination","utilityclasses"},                 // package containing step defs
    dryRun = false,
    tags="@searchjob",
    monochrome = true,
    plugin= {"pretty"}
)
public class Run extends AbstractTestNGCucumberTests  
{
	
}
