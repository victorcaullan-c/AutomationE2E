package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitUtils {
    private static final Duration TIMEOUT= Duration.ofSeconds(10);

    public static WebElement waitForVisible(WebDriver driver, By locator){
        return new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.visibilityOfElementLocated(locator));

    }

    public static WebElement waitForClickable(WebDriver driver, By locator){
        return new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.elementToBeClickable(locator));
    }

    public static boolean waitForElementVisible(WebDriver driver, WebElement element){
        return new WebDriverWait(driver, TIMEOUT).until(ExpectedConditions.visibilityOf(element)).isDisplayed();
    }

}
