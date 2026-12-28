package io.github.aortben.saucedemo.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Comparator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import io.github.aortben.saucedemo.pages.InventoryPage;

@DisplayName("Catálogo y carrito")
class InventoryTest extends BaseTest {

    private InventoryPage inventory;

    @BeforeEach
    void login() {
        inventory = loginPage.loginAs(STANDARD_USER, PASSWORD);
    }

    @Test
    @DisplayName("Ordena los productos por nombre de la Z a la A")
    void sortsByNameDescending() {
        inventory.sortBy("Name (Z to A)");

        assertThat(inventory.productNames()).hasSize(6).isSortedAccordingTo(Comparator.reverseOrder());
    }

    @Test
    @DisplayName("Ordena los productos por precio ascendente")
    void sortsByPriceAscending() {
        inventory.sortBy("Price (low to high)");

        assertThat(inventory.productPrices()).hasSize(6).isSorted();
    }

    @Test
    @DisplayName("Cada producto tiene su propia imagen")
    void productsHaveDifferentImages() {
        assertThat(inventory.productImages()).hasSize(6).doesNotHaveDuplicates();
    }

    @Test
    @DisplayName("El carrito guarda los productos añadidos")
    void cartKeepsAddedProducts() {
        inventory.addToCart("Sauce Labs Backpack").addToCart("Sauce Labs Bike Light");

        assertThat(inventory.cartCount()).isEqualTo(2);
        assertThat(inventory.openCart().productNames())
                .containsExactlyInAnyOrder("Sauce Labs Backpack", "Sauce Labs Bike Light");
    }

    @Test
    @DisplayName("Quitar un producto lo saca del carrito")
    void removedProductLeavesCart() {
        inventory.addToCart("Sauce Labs Backpack").removeFromCart("Sauce Labs Backpack");

        assertThat(inventory.cartCount()).isZero();
        assertThat(inventory.openCart().productNames()).isEmpty();
    }
}
