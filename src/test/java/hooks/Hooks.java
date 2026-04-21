package hooks;

import base.BasePage;
import io.cucumber.java.*;

public class Hooks {

    @Before
    public void setup() {
    	BasePage.getDriver();
    }

    @After
    public void tearDown() {
    	BasePage.getDriver().quit();
    }
}