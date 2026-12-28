package io.github.aortben.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InventoryPage extends BasePage {

    private static final By TITLE = dataTest("title");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT = dataTest("logout-sidebar-link");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return text(TITLE);
    }

    public LoginPage logout() {
        click(MENU_BUTTON);
        click(LOGOUT);
        return new LoginPage(driver);
    }
}
