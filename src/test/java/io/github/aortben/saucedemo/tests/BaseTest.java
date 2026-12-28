package io.github.aortben.saucedemo.tests;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import io.github.aortben.saucedemo.pages.LoginPage;

/** Abre un navegador limpio para cada prueba, así ninguna depende de otra. */
abstract class BaseTest {

    /** Usuarios y contraseña públicos: la propia web los muestra en el login. */
    static final String STANDARD_USER = "standard_user";
    static final String PASSWORD = "secret_sauce";

    protected WebDriver driver;
    protected LoginPage loginPage;

    @BeforeEach
    void openBrowser() {
        ChromeOptions options = new ChromeOptions();
        // Con -Dheadless=false se ve el navegador trabajando.
        if (Boolean.parseBoolean(System.getProperty("headless", "true"))) {
            options.addArguments("--headless=new");
        }
        // Sesión de invitado: evita el aviso de contraseña filtrada de Chrome.
        options.addArguments("--guest", "--window-size=1366,900");
        driver = new ChromeDriver(options);
        loginPage = new LoginPage(driver).open();
    }

    @AfterEach
    void closeBrowser() {
        if (driver != null) {
            driver.quit();
        }
    }
}
