package io.github.aortben.saucedemo.pages;

import java.math.BigDecimal;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/** Los tres pasos de la compra: datos, resumen y confirmación. */
public class CheckoutPage extends BasePage {

    private static final By FIRST_NAME = dataTest("firstName");
    private static final By LAST_NAME = dataTest("lastName");
    private static final By POSTAL_CODE = dataTest("postalCode");
    private static final By CONTINUE = dataTest("continue");
    private static final By ERROR = dataTest("error");
    private static final By SUBTOTAL = dataTest("subtotal-label");
    private static final By TAX = dataTest("tax-label");
    private static final By TOTAL = dataTest("total-label");
    private static final By FINISH = dataTest("finish");
    private static final By CONFIRMATION = dataTest("complete-header");

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    public CheckoutPage fillCustomer(String firstName, String lastName, String postalCode) {
        type(FIRST_NAME, firstName);
        type(LAST_NAME, lastName);
        type(POSTAL_CODE, postalCode);
        click(CONTINUE);
        return this;
    }

    public CheckoutPage finish() {
        click(FINISH);
        return this;
    }

    public String errorMessage() {
        return text(ERROR);
    }

    public BigDecimal subtotal() {
        return money(text(SUBTOTAL));
    }

    public BigDecimal tax() {
        return money(text(TAX));
    }

    public BigDecimal total() {
        return money(text(TOTAL));
    }

    public String confirmation() {
        return text(CONFIRMATION);
    }
}
