package hooks;

import DriverSetup.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utility.ScreenshotUtility;

import java.io.IOException;

public class CoreHooks extends DriverFactory {

//        // if driver in DriverFactory is private
//        private WebDriver driver ;
//    private void Setup() {}
//
//    @Before
//    public void beforeScenario(Scenario scenario) {
//        try
//        {
//            Setup();
//            this.driver = getDriver();
//            System.out.println("Browser launch for Scenario : " + scenario.getName());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//
//    @After
//        public void afterScenario(Scenario scenario) throws IOException {
//
//            // isFailed => TRUE - if Scenario is Failed | FALSE - if Scenario is Passed
//            if( scenario.isFailed() ) {
//                System.out.println("Scenario Failed : " + scenario.getName());
//                ScreenshotUtility.captureScreenshot(driver, scenario.getName());
//            }
//
//            tearDown() ; // Browser closed
//            System.out.println("Browser closed after Scenario : " + scenario.getName());
//        }
//    }


//if driver in DriverFactory is private
private WebDriver driver;

@Before
public void beforeScenario(Scenario scenario) {
    try {
        setup();
        this.driver = getDriver();
        System.out.println("Browser launch for Scenario : " + scenario.getName());
    } catch (Exception e) {
        e.printStackTrace();
    }
}

@After
public void afterScenario(Scenario scenario) throws IOException{

    //isFailed => TRUE - if Scenario is falied | FALSE - if Scenario is passed
    if(scenario.isFailed()){
        System.out.println("Scenario Failed : " + scenario.getName());
        ScreenshotUtility.captureScreenshot(driver, scenario.getName());
    }

    tearDown(); //browser closed
    System.out.println("Browser closed after Scenario : " + scenario.getName());
}}

