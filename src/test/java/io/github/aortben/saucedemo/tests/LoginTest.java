package io.github.aortben.saucedemo.tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

@DisplayName("Inicio de sesión")
class LoginTest extends BaseTest {

    @Test
    @DisplayName("Un usuario válido entra en el catálogo")
    void validUserReachesInventory() {
        var inventory = loginPage.loginAs(STANDARD_USER, PASSWORD);

        assertThat(inventory.title()).isEqualTo("Products");
    }

    @ParameterizedTest(name = "usuario \"{0}\" y contraseña \"{1}\"")
    @DisplayName("Los accesos incorrectos muestran su error")
    @CsvSource({
        "'', '', Username is required",
        "standard_user, '', Password is required",
        "standard_user, incorrecta, Username and password do not match",
        "locked_out_user, secret_sauce, this user has been locked out"
    })
    void invalidLoginShowsError(String username, String password, String expectedError) {
        loginPage.submit(username, password);

        assertThat(loginPage.errorMessage()).contains(expectedError);
    }

    @Test
    @DisplayName("Sin sesión no se puede abrir el catálogo por su URL")
    void inventoryRequiresLogin() {
        driver.get("https://www.saucedemo.com/inventory.html");

        assertThat(loginPage.errorMessage()).contains("You can only access '/inventory.html' when you are logged in");
    }

    @Test
    @DisplayName("Cerrar sesión impide volver al catálogo")
    void logoutEndsSession() {
        loginPage.loginAs(STANDARD_USER, PASSWORD).logout();
        driver.get("https://www.saucedemo.com/inventory.html");

        assertThat(loginPage.errorMessage()).contains("when you are logged in");
    }
}
