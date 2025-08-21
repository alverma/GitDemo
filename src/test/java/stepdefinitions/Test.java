package stepdefinitions;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.HomePage;
import pages.LoginPage;

public class Test {

    Playwright playwright = Playwright.create();
    BrowserType chrome = playwright.chromium();
    Browser browser = chrome.launch(new BrowserType.LaunchOptions().setHeadless(false));
    Page page = browser.newPage();
    LoginPage login;
    HomePage home;

//    @Given("user opens {string}")
//    public void user_opens(String url){
//        page.navigate(url);
//
//    }
//    @Then("user search with {string} in searchbox")
//    public void user_search_with_in_searchbox(String text) throws InterruptedException {
//
//        page.fill("//textarea[@title='Search']",text);
//        Thread.sleep(2000);
//    }
    @Given("User launched SwagLabs application.")
    public void user_launched_swag_labs_application() {
    page.navigate("https://www.saucedemo.com/");
    }
    @When("User verifies the Page title.")
    public void user_verifies_the_page_title() {
    String title = page.title();
        Assert.assertEquals("Swag Labs", title);
    }

    @When("User logged in to the app using the username {string} and password {string}")
    public void LoggInToSwagLabApp(String username, String password) {
        login = new LoginPage(page);
        home = login.LoginToSwagLabs(username, password);
    }
    @Then("User verifies the product name {string}")
    public void userVerifiesTheProductName(String productName) {
        String actualProductName =  home.getProductName();
        Assert.assertEquals(productName,actualProductName);
    }

    @Then("User logout from the application.")
    public void user_logout_from_the_application() {
        home.logout();
    }
}
