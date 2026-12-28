package io.github.aortben.saucedemo.pages;

import java.math.BigDecimal;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class InventoryPage extends BasePage {

    private static final By TITLE = dataTest("title");
    private static final By MENU_BUTTON = By.id("react-burger-menu-btn");
    private static final By LOGOUT = dataTest("logout-sidebar-link");
    private static final By SORT = dataTest("product-sort-container");
    private static final By NAMES = dataTest("inventory-item-name");
    private static final By PRICES = dataTest("inventory-item-price");
    private static final By IMAGES = By.cssSelector(".inventory_item_img img");
    private static final By CART_LINK = dataTest("shopping-cart-link");
    private static final By CART_BADGE = dataTest("shopping-cart-badge");

    public InventoryPage(WebDriver driver) {
        super(driver);
    }

    public String title() {
        return text(TITLE);
    }

    public InventoryPage sortBy(String visibleOption) {
        new Select(visible(SORT)).selectByVisibleText(visibleOption);
        return this;
    }

    public List<String> productNames() {
        visible(NAMES);
        return driver.findElements(NAMES).stream().map(WebElement::getText).toList();
    }

    public List<BigDecimal> productPrices() {
        visible(PRICES);
        return driver.findElements(PRICES).stream().map(price -> money(price.getText())).toList();
    }

    public List<String> productImages() {
        visible(IMAGES);
        return driver.findElements(IMAGES).stream().map(image -> image.getDomProperty("src")).toList();
    }

    public InventoryPage addToCart(String product) {
        click(dataTest("add-to-cart-" + slug(product)));
        return this;
    }

    public InventoryPage removeFromCart(String product) {
        click(dataTest("remove-" + slug(product)));
        return this;
    }

    /** El contador desaparece con el carrito vacío, y eso equivale a cero. */
    public int cartCount() {
        List<WebElement> badge = driver.findElements(CART_BADGE);
        return badge.isEmpty() ? 0 : Integer.parseInt(badge.getFirst().getText());
    }

    public CartPage openCart() {
        click(CART_LINK);
        return new CartPage(driver);
    }

    public LoginPage logout() {
        click(MENU_BUTTON);
        click(LOGOUT);
        return new LoginPage(driver);
    }

    /** "Sauce Labs Backpack" pasa a "sauce-labs-backpack", como en los botones de la web. */
    private static String slug(String product) {
        return product.toLowerCase().replace(' ', '-');
    }
}
