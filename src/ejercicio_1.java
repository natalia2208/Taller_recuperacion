import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio_1 {

        public static void main(String[] args){
            WebDriver driver = new ChromeDriver();
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            driver.get("https://playwrightlab.github.io/index.html");
            driver.manage().window().maximize();
            WebElement texto = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toggleInput")));
            WebElement enable = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("enableBtn")));
            WebElement disable = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("disableBtn")));

            if (texto.isEnabled()) {
                System.out.println("El campo esta habilitado");
            }else{
                System.out.println("El campo esta deshabilitado");
            }
            wait.until(ExpectedConditions.elementToBeClickable(By.id("toggleInput")));
            String primertexto = "Taller integrador ADSO";
            texto.sendKeys(primertexto);
            String valorActual = texto.getAttribute("value");
            if (valorActual.equals(primertexto)) {
                System.out.println("El texto fue ingresado correctamente: " + valorActual);
            } else {
                System.out.println("El texto que se ingreso no coincide" + valorActual);
            }
            disable.click();
            wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(By.id("toggleInput"))));
            if (!texto.isEnabled()) {
                System.out.println("El campo esta deshabilitado");
            } else {
                System.out.println("El campo esta habilitado");
            }
            enable.click();
            wait.until(ExpectedConditions.elementToBeClickable(By.id("toggleInput")));
            System.out.println("El campo esta habilitado.");
            texto.clear();
            String segundoTexto = "Prueba automatizada final";
            texto.sendKeys(segundoTexto);
            String valorFinal = texto.getAttribute("value");
            if (valorFinal.equals(segundoTexto)) {
                System.out.println("La prueba exitosa " + valorFinal);
            } else {
                System.out.println("La prueba no fue exitosa " + valorFinal);
            }
            driver.quit();
        }
    }
