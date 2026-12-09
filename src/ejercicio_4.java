import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio_4 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        driver.get("https://demoqa.com/dynamic-properties");
        driver.manage().window().maximize();

        By enable = By.id("enableAfter");
        WebElement botonHabilitar = wait.until(ExpectedConditions.presenceOfElementLocated(enable));

        if (!botonHabilitar.isEnabled()) {
            System.out.println("El estado esta deshabilitado ");
        } else {
            System.out.println("El estado se encuentra habilitado");
        }

        WebElement botonHabilitado = wait.until(ExpectedConditions.elementToBeClickable(enable));
        botonHabilitado.click();

        if (botonHabilitado.isEnabled()) {
            System.out.println("El boton esta habilitado");
        } else {
            System.out.println("El boton no esta habilitado");
        }

        By color = By.id("colorChange");
        WebElement botonColor = wait.until(ExpectedConditions.visibilityOfElementLocated(color));
        String claseInicial = botonColor.getAttribute("class");
        String colorInicial = botonColor.getCssValue("color");
        System.out.println("Clase CSS inicial: " + claseInicial + " // Color inicial: " + colorInicial);

        botonColor = wait.until(ExpectedConditions.visibilityOfElementLocated(color));
        String claseActual = botonColor.getAttribute("class");
        String colorActual = botonColor.getCssValue("color");

        if (!claseActual.equals(claseInicial) || !colorActual.equals(colorInicial)) {
            System.out.println("Hubo un cambio de estilo: " + claseActual + " // Color: " + colorActual);
        } else {
            System.out.println("No hubo cambio de estilo");
        }

        By visible = By.id("visibleAfter");
        WebElement botonVisible = wait.until(ExpectedConditions.visibilityOfElementLocated(visible));
        botonVisible.click();

        if (botonVisible.isDisplayed()) {
            System.out.println("El boton es visible");
        } else {
            System.out.println("El boton no es visible");
        }

        driver.quit();
    }
}