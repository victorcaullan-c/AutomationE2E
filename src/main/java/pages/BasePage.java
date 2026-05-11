package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public abstract class BasePage {
    protected final WebDriver driver;

    protected BasePage(WebDriver driver){
        this.driver= driver;
    }

    protected void type(By locator, String text){
        WaitUtils.waitForVisible(driver, locator).clear();
        WaitUtils.waitForVisible(driver,locator).sendKeys(text);
    }

    protected void click(By locator){
        WaitUtils.waitForClickable(driver, locator).click();
    }

    protected void sendKeys(By locator, String text){
        WaitUtils.waitForVisible(driver, locator).sendKeys(text);
    }

    protected String getText(By locator){
        return WaitUtils.waitForVisible(driver, locator).getText();
    }

    protected boolean isVisible(By locator) {
        try {
            return WaitUtils.waitForVisible(driver, locator).isDisplayed();
        } catch (Exception exception) {
            return false;
        }
    }



}
