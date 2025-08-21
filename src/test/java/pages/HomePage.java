package pages;

import com.microsoft.playwright.Page;

public class HomePage {

    private final Page page;
    private final String productName = "//a[@id='item_4_title_link']/div";
    private final String addToCartButton = "//button[@id='add-to-cart-sauce-labs-backpack']";
    private final String cartButton = ".shopping_cart_link";
    private final String menuIcon = "//button[@id='react-burger-menu-btn']";
    private final String logoutButton = "#logout_sidebar_link";

    public HomePage(Page page) {
        this.page = page;
    }
    public String getProductName() {
        return page.locator(productName).textContent();
    }

    public void logout(){
        page.locator(menuIcon).click();
        page.locator(logoutButton).click();
    }




}
