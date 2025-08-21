package pages;

import com.microsoft.playwright.ElementHandle;
import com.microsoft.playwright.Page;

import java.util.List;

public class LoginPage {

    private final Page page;
    private final String username = "//input[@id='user-name']";
    private final String password = "//input[@id='password']";
    private final String loginButton = "//input[@id='login-button']";

    public LoginPage(Page page) {
        this.page = page;
    }
    public void enterUsername(String Username){
        page.locator(username).fill(Username);
    }
    public void enterPassword(String Password){
        page.locator(password).fill(Password);
    }
    public HomePage LoginToSwagLabs(String Username, String Password){
        enterUsername(Username);
        enterPassword(Password);
        page.locator(loginButton).click();
        return new HomePage(page);
    }

    public void addToCart(String productName){

    }
//    List<ElementHandle> elements = page.locator("css-selector-or-xpath").elementHandles();
//
//    for (ElementHandle element : elements) {
//        // Perform actions on each element
//        System.out.println(element.textContent());
//    }

}
