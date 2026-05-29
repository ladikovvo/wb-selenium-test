package by.wildberries.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By productTitle = By.xpath("//h2[contains(@class, 'productTitle')]");
    private final By addToCartButton = By.xpath("//div[contains(@class, 'mainButtonWrapper')]//button[@aria-label='Добавить в корзину']");
    private final By goToCartButton = By.xpath("//div[contains(@class, 'mainButtonWrapper')]//button[@aria-label='В корзине']");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public ProductPage open(String productUrl) {
        driver.get(productUrl);
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
        return this;
    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle)).getText();
    }

    public ProductPage addProductToCart() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        button.click();
        return this;
    }

    public CartPage goToCart() {
        WebElement button = wait.until(ExpectedConditions.elementToBeClickable(goToCartButton));
        button.click();
        return new CartPage(driver);
    }
}
