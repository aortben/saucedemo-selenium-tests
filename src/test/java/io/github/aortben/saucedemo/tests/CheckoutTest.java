package io.github.aortben.saucedemo.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import io.github.aortben.saucedemo.pages.CheckoutPage;

@DisplayName("Proceso de compra")
class CheckoutTest extends BaseTest {

    private CheckoutPage checkout;

    @BeforeEach
    void startCheckout() {
        checkout = loginPage.loginAs(STANDARD_USER, PASSWORD)
                .addToCart("Sauce Labs Backpack")
                .addToCart("Sauce Labs Bike Light")
                .openCart()
                .checkout();
    }

    @Test
    @DisplayName("Una compra completa termina con la confirmación")
    void completesOrder() {
        checkout.fillCustomer("Ana", "Prueba", "41001").finish();

        assertThat(checkout.confirmation()).isEqualTo("Thank you for your order!");
    }

    @Test
    @DisplayName("El total es la suma de los productos más los impuestos")
    void totalAddsUp() {
        checkout.fillCustomer("Ana", "Prueba", "41001");

        // Mochila (29.99) + luz de bicicleta (9.99)
        assertThat(checkout.subtotal()).isEqualByComparingTo(new BigDecimal("39.98"));
        assertThat(checkout.tax()).isPositive();
        assertThat(checkout.total()).isEqualByComparingTo(checkout.subtotal().add(checkout.tax()));
    }

    @ParameterizedTest(name = "{3}")
    @DisplayName("Los datos del cliente son obligatorios")
    @CsvSource({
        "'', Prueba, 41001, First Name is required",
        "Ana, '', 41001, Last Name is required",
        "Ana, Prueba, '', Postal Code is required"
    })
    void customerDataIsRequired(String firstName, String lastName, String postalCode, String expectedError) {
        checkout.fillCustomer(firstName, lastName, postalCode);

        assertThat(checkout.errorMessage()).contains(expectedError);
    }
}
