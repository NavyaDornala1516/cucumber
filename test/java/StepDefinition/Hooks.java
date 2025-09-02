package StepDefinition;


import org.example.Base.BaseClass;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks extends BaseClass {


    @Before
    public void setUp() {
        launchApp();
    }

    @After
    public void tearDown() {
        driver.quit();
    }
}
