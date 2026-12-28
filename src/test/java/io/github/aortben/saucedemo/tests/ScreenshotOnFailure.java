package io.github.aortben.saucedemo.tests;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Guarda una captura cuando falla una prueba.
 * Se ejecuta antes de @AfterEach, así que el navegador sigue abierto.
 */
class ScreenshotOnFailure implements AfterTestExecutionCallback {

    private static final Path FOLDER = Path.of("target", "screenshots");

    @Override
    public void afterTestExecution(ExtensionContext context) throws IOException {
        if (context.getExecutionException().isEmpty()) {
            return;
        }
        BaseTest test = (BaseTest) context.getRequiredTestInstance();
        byte[] image = ((TakesScreenshot) test.driver).getScreenshotAs(OutputType.BYTES);
        String name = context.getRequiredTestClass().getSimpleName() + "-"
                + context.getRequiredTestMethod().getName() + "-" + System.currentTimeMillis() + ".png";
        Files.createDirectories(FOLDER);
        Files.write(FOLDER.resolve(name), image);
    }
}
