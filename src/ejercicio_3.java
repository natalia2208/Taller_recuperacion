import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio_3 {

    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        driver.get("https://qaplayground.vercel.app/");
        driver.manage().window().maximize();

        By Listadesplegable = By.id("sel-dynamic");
        By boton =   By.xpath("//button[contains(text(),'Load Options') or contains(text(),'Load')]");
        WebElement Lista = wait.until(ExpectedConditions.visibilityOfElementLocated(Listadesplegable));
        Select opciones = new Select(Lista);
        int cantidadLista = opciones.getOptions().size();
        System.out.println("Cantidad inicial de opciones: " + cantidadLista);

        WebElement LoadOptions = wait.until(ExpectedConditions.elementToBeClickable(boton));
        LoadOptions.click();

        wait.until(dr -> new Select(dr.findElement(Listadesplegable)).getOptions().size() > cantidadLista);

        opciones = new Select(wait.until(ExpectedConditions.presenceOfElementLocated(Listadesplegable)));
        int cantidadFinal = opciones.getOptions().size();
        System.out.println("Cantidad final de opciones: " + cantidadFinal);

        opciones.selectByIndex(1);
        String seleccion1 = opciones.getFirstSelectedOption().getText();
        System.out.println("Primera opción seleccionada: " + seleccion1);

        opciones.selectByIndex(2);
        String seleccion2 = opciones.getFirstSelectedOption().getText();
        System.out.println("Segunda opción seleccionada " + seleccion2);

        if (!seleccion1.equals(seleccion2)){
            System.out.println("La opción seleccionada cambio");
        }else {
            System.out.println("La opción seleccionada no cambio");
        }

    }
}
