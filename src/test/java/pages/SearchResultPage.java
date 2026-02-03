package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultPage {

    WebDriver driver;

    By results = By.cssSelector("div.s-main-slot");
    By firstProduct = By.cssSelector("h2 a");

    public SearchResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean resultsDisplayed() {
        return driver.findElement(results).isDisplayed();
    }

    public void clickFirstProduct() {
        driver.findElement(firstProduct).click();
    }
}
