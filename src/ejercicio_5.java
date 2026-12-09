import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio_5 {

    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        driver.get("https://demoqa.com/progress-bar");
        driver.manage().window().maximize();

        By barra = By.id("progressBar");
        By porcentaje = By.cssSelector("#progressBar .progress-bar");
        By start = By.id("startStopButton");
        By reset = By.id("resetButton");

        WebElement barraInicial = wait.until(ExpectedConditions.visibilityOfElementLocated(barra));
        String textoInicial = barraInicial.getText().replace("%", "").trim();
        int porcentajeInicial = textoInicial.isEmpty() ? 0 : Integer.parseInt(textoInicial);
        System.out.println("Porcentaje inicial: " + porcentajeInicial + "%");

        if (porcentajeInicial == 0) {
            System.out.println("La barra inicia en 0%.");
        } else {
            System.out.println("Validacion fallida, porcentaje actual " + porcentajeInicial + "%.");
        }

        WebElement botonStart = wait.until(ExpectedConditions.elementToBeClickable(start));
        botonStart.click();

        wait.until(dr -> {
            String valor = dr.findElement(barra).getText().replace("%", "").trim();
            return !valor.isEmpty() && Integer.parseInt(valor) >= 40;
        });

        botonStart = wait.until(ExpectedConditions.elementToBeClickable(start));
        botonStart.click();

        int porcentajeDetenido = Integer.parseInt(
                driver.findElement(barra).getText().replace("%", "").trim()
        );
        System.out.println("Porcentaje al detener: " + porcentajeDetenido + "%");

        if (porcentajeDetenido >= 40) {
            System.out.println("Se alcanzo al menos el 40%.");
        } else {
            System.out.println("Validacion de pausa no exitosa, porcentaje " + porcentajeDetenido + "%.");
        }

        botonStart = wait.until(ExpectedConditions.elementToBeClickable(start));
        botonStart.click();

        WebElement botonReset = wait.until(ExpectedConditions.elementToBeClickable(reset));
        int porcentajeFinal = Integer.parseInt(
                driver.findElement(porcentaje).getText().replace("%", "").trim()
        );
        System.out.println("Porcentaje final: " + porcentajeFinal + "%");

        if (porcentajeFinal == 100) {
            System.out.println("Validacion exitosa ");
        } else {
            System.out.println("Validacion fallida, porcentaje " + porcentajeFinal + "%.");
        }

        botonReset.click();

        wait.until(dr -> {
            String valor = dr.findElement(barra).getText().replace("%", "").trim();
            return valor.isEmpty() || Integer.parseInt(valor) == 0;
        });

        String textoReiniciado = driver.findElement(barra).getText().replace("%", "").trim();
        int porcentajeReiniciado = textoReiniciado.isEmpty() ? 0 : Integer.parseInt(textoReiniciado);
        System.out.println("Porcentaje despues de Reset: " + porcentajeReiniciado + "%");

        if (porcentajeReiniciado == 0) {
            System.out.println("La barra regreso a 0%.");
        } else {
            System.out.println("Validacion fallida, porcentaje " + porcentajeReiniciado + "%.");
        }

        driver.quit();
    }
}