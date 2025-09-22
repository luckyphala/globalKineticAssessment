package FrontEnd.pages;

import FrontEnd.base.BaseTest;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Step;
import org.junit.jupiter.api.Test;


import java.util.regex.Pattern;

public class HomePage extends BaseTest{




//    public HomePage()
//    {
//        this.page = page;
//    }

//@BeforeEach
public void setup() throws InterruptedException {
    super.setup("chromium");  // call BaseTest's setup to initialize page
}
//    public void setup() throws InterruptedException
//    {
//
//        baseTest.setup("chromium");
//    }

    @Step("click button when color match")
    @Test
    public void clickButton()
    {
                page.locator("[data-test=\"username\"]").click();
                page.locator("[data-test=\"username\"]").fill("laki");
                page.locator("[data-test=\"password\"]").click();
                page.locator("[data-test=\"password\"]").fill("pswd123");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("LOGIN")).click();
                page.locator("[data-test=\"username\"]").click();
                page.locator("[data-test=\"username\"]").fill("standard_user");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("LOGIN")).click();
                page.locator("[data-test=\"password\"]").click();
                page.locator("[data-test=\"password\"]").fill("secret_sauce");
                page.locator("[data-test=\"error\"]").click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("LOGIN")).click();
                page.locator("#inventory_container").nth(1).click();
//                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("<- Back")).click();
                page.getByRole(AriaRole.COMBOBOX).selectOption("za");
                page.getByRole(AriaRole.COMBOBOX).selectOption("lohi");
                page.getByRole(AriaRole.COMBOBOX).selectOption("hilo");
                page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^\\$29\\.99ADD TO CART$"))).getByRole(AriaRole.BUTTON).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("1")).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Sauce Labs Backpack")).click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("REMOVE")).click();
                page.getByRole(AriaRole.LINK).filter(new Locator.FilterOptions().setHasText(Pattern.compile("^$"))).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("CHECKOUT")).click();
                page.locator("[data-test=\"firstName\"]").click();
                page.locator("[data-test=\"firstName\"]").fill("motho");
                page.locator("[data-test=\"lastName\"]").click();
                page.locator("[data-test=\"lastName\"]").fill("wabatho");
                page.locator("[data-test=\"postalCode\"]").click();
                page.locator("[data-test=\"postalCode\"]").fill("1975");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("CONTINUE")).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FINISH")).click();
                page.getByText("THANK YOU FOR YOUR ORDER Your").click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Open Menu")).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("All Items")).click();
                page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^\\$29\\.99ADD TO CART$"))).getByRole(AriaRole.BUTTON).click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("ADD TO CART")).nth(1).click();
                page.locator("div").filter(new Locator.FilterOptions().setHasText(Pattern.compile("^\\$7\\.99ADD TO CART$"))).getByRole(AriaRole.BUTTON).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("3")).click();
                page.getByText("1").nth(1).click();
                page.getByText("1").nth(1).click();
                page.getByText("1").nth(4).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Continue Shopping")).click();
                page.locator("#item_2_img_link").getByRole(AriaRole.IMG).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("3")).click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("CHECKOUT")).click();
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("CONTINUE")).click();
                page.locator("[data-test=\"error\"]").click();
                page.locator("[data-test=\"firstName\"]").click();
                page.locator("[data-test=\"firstName\"]").fill("pool");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("CONTINUE")).click();
                page.locator("[data-test=\"error\"]").click();
                page.locator("[data-test=\"lastName\"]").click();
                page.locator("[data-test=\"lastName\"]").fill("loop");
                page.locator("[data-test=\"postalCode\"]").click();
                page.locator("[data-test=\"postalCode\"]").fill("900");
                page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("CONTINUE")).click();
                page.getByText("SauceCard #").click();
                page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FINISH")).click();
                page.locator("#header_container div").first().click();
                page.locator("#login_button_container").click();
            }








}


