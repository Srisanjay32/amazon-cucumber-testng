package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductPage {

    WebDriver driver;

    By productTitle = By.id("productTitle");
    By price = By.cssSelector("span.a-price");
    By addToCart = By.id("add-to-cart-button");

    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean isTitleDisplayed() {
        return driver.findElement(productTitle).isDisplayed();
    }

    public boolean isPriceDisplayed() {
        return driver.findElement(price).isDisplayed();
    }

    public void addToCart() {
        driver.findElement(addToCart).click();
    }
}

