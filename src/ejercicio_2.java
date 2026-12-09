import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ejercicio_2 {

    public static void main(String[] args){

        WebDriver driver = new ChromeDriver();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        driver.get("https://the-internet.herokuapp.com/dynamic_loading");
        driver.manage().window().maximize();

        boolean validacion1 = false;
        boolean validacion2 = false;

        WebElement ejemplo1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/dynamic_loading/1']")));
        ejemplo1.click();
        WebElement start1 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#start button")));
        start1.click();
        WebElement texto1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        String hello1 = texto1.getText();
        if (hello1.equals("Hello World!")) {
            validacion1 = true;
            System.out.println("Es correcto: " + hello1);
        }else{
            System.out.println("No es correcta");
        }
        driver.navigate().back();

        WebElement ejemplo2 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href='/dynamic_loading/2']")));
        ejemplo2.click();
        WebElement start2 = wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#start button")));
        start2.click();
        WebElement texto2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish")));
        String hello2 = texto2.getText();
        if (hello2.equals("Hello World!")) {
            validacion2 = true;
            System.out.println("Es correcto: " + hello2);
        }else {
            System.out.println("Es incorrecto");
        }
        if (validacion1 && validacion2){
            System.out.println("Ambas validaciones fueron exitosas");
        }else {
            System.out.println("Alguna validación fallo ");
        }
        driver.quit();
    }
}
