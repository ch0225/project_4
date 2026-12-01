import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.List;

public class Shopping_cart_test {
    WebDriver driver;

    @BeforeEach
    public void startDriver() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
        driver.findElement(By.id("user-name")).sendKeys("standard_user");
        driver.findElement(By.id("password")).sendKeys("secret_sauce");
        driver.findElement(By.id("login-button")).click();
    }

    @AfterEach
    public void closeDriver() {
        driver.quit();
    }


    @DisplayName("test1")
    @Test
    public void bying_3_items() {
        driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();
        driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
        driver.findElement(By.className("shopping_cart_link")).click();
        List<WebElement> count_items_in_shopping_cart = driver.findElements(By.xpath("//button[@class='btn btn_secondary btn_small cart_button']"));
        if (count_items_in_shopping_cart.size() == 2)
            System.out.println("ther are 2 items in shopping cart");
        else
            System.out.println("error, ther are " + count_items_in_shopping_cart.size() + "items in shopping cart");

        if (count_items_in_shopping_cart.size() != 0)
            System.out.println("the shopping cart is not empty");
        else
            System.out.println("error,the shopping cart is empty, ther are " + count_items_in_shopping_cart.size() + "items in shopping cart");
    }

    @DisplayName("test2")
    @Test
    public void empty_sopping_cart() {
        driver.findElement(By.className("shopping_cart_link")).click();
        List<WebElement> count_items_in_shopping_cart = driver.findElements(By.xpath("//button[@class='btn btn_secondary btn_small cart_button']"));

        if (count_items_in_shopping_cart.size() == 0)
            System.out.println("the shopping cart is empty");
        else
            System.out.println("error,the shopping cart is not empty, ther are " + count_items_in_shopping_cart.size() + "items in shopping cart");
    }

}
