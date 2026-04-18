package Runner;

import Base.baseClass;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.After;
import org.junit.Before;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(features ="src/test/java/feature/demo.feature",glue ="stepDef")


public class runnerClass extends baseClass {
    @Before
    public void start(){
        openTheBrowser();
        maximize();
        implWait();
    }
    @After
    public void end() throws InterruptedException {
//        quit();
    }
}
