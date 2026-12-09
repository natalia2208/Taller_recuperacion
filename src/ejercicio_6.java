import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ejercicio_6 {

    static WebDriver driver;

    public static File capturar(String nombreBase) throws IOException {
        File carpeta = new File("evidencias");
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }
        String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS"));
        TakesScreenshot screenshot = (TakesScreenshot) driver;
        File origen = screenshot.getScreenshotAs(OutputType.FILE);
        File destino = new File(carpeta, nombreBase + "_" + fecha + ".png");
        FileHandler.copy(origen, destino);
        return destino;
    }

    public static void main(String[] args) throws IOException {
        driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();

        driver.get("https://www.demoblaze.com/");
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("tbodyid")));
        File captura1 = capturar("01_inicio");

        String nombreProducto = "Nokia lumia 1520";
        WebElement producto = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'" + nombreProducto + "')]")));
        producto.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[contains(text(),'" + nombreProducto + "')]")));
        File captura2 = capturar("02_detalle_producto");

        WebElement botonAgregar = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(text(),'Add to cart')]")));
        botonAgregar.click();

        Alert alerta = wait.until(ExpectedConditions.alertIsPresent());
        System.out.println("Mensaje de alerta: " + alerta.getText());
        alerta.accept();

        File captura3 = capturar("03_producto_agregado");

        if (captura1.exists() && captura2.exists() && captura3.exists()) {
            System.out.println("Las tres capturas se guardaron correctamente en la carpeta evidencias:");
            System.out.println(" - " + captura1.getName());
            System.out.println(" - " + captura2.getName());
            System.out.println(" - " + captura3.getName());
        } else {
            System.out.println("Faltan una o mas capturas en la carpeta evidencias.");
        }
        driver.quit();
    }
}