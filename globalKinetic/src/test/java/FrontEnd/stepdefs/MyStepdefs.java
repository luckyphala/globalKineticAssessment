package FrontEnd.stepdefs;

import io.cucumber.java.en.Given;
import FrontEnd.pages.HomePage;

public class MyStepdefs extends HomePage{

//    private Page page;
//    HomePage homePage = new HomePage(page);

    public MyStepdefs() {
        super();
    }

    @Given("iAmOnTheGame")
    public void iamonthegame() throws InterruptedException {

        setup();
        clickButton();


    }
}
