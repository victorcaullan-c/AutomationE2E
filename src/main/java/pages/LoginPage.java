package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class LoginPage extends BasePage{

public LoginPage(WebDriver driver){
    super(driver);

}
    private final By usernameInput = By.id("user-name");
    private final By passwordInput = By.id("password");
    private final By loginButton = By.id("login-button");
    private final By cartButton = By.id("add-to-cart");
    private final By buttonCarWithProduct= By.xpath("/span[@class='shopping_cart_badge' ]");
    private final By clickToCart= By.xpath("//a[@class='shopping_cart_link' ]");
    private final By checkoutbutton= By.id("checkout");
    private final By inputSendFirtName= By.name("firstName");
    private final By inputSendLastName= By.id("last-name");
    private final By inputSendPostalCode= By.id("postal-code");
    private final By buttonClickFinish= By.id("finish");


    private static final String XPATH_SELECCION_PRODUCTO = "//div[contains(text(),'%s')]";
    private static final String XPATH_CLICBUTTON_VALUE = "//input[@value='%s']";
    private static final String XPATH_H2_MESSAGE="//h2[contains(text(),'%s')]";
    private static final String XPATH_BUTTON_TEXT="//button[contains(text(),'%s')]";
    private static final String XPATH_H3_MESSAGE="//h3[contains(text(),'%s')]";
    private static final String XPATH_SPAN_TEXT="//span[contains(text(),'%s')]";




    public void open(String url) {
        driver.get(url);
    }

    public void login(String username, String password) {
        type(usernameInput, username);
        type(passwordInput, password);
        click(loginButton);

    }

    public void clickProduct(String nombreProducto){
       By selector = By.xpath(String.format(XPATH_SELECCION_PRODUCTO, nombreProducto));
       driver.findElement(selector).click();
    }
    public void clickButtonText(String textButton){
        By selector = By.xpath(String.format(XPATH_BUTTON_TEXT, textButton));
        driver.findElement(selector).click();
    }

    public void clickButtonValue(String valueInput){
        By selector = By.xpath(String.format(XPATH_CLICBUTTON_VALUE, valueInput));
        driver.findElement(selector).click();
    }

    public void addCart() {
    click(cartButton);
    }

    public void clickEnElCarrito(){
        isVisible(buttonCarWithProduct);
        click(clickToCart);
    }

    public void clickCheckoutButton(){
        isVisible(checkoutbutton);
        click(checkoutbutton);
    }

    public void sendFirstName(String firtName){
       sendKeys(inputSendFirtName, firtName);
    }

    public void sendLastName(String lastName){
        sendKeys(inputSendLastName, lastName);
    }

    public void sendPostaCode(String postalCode){
        sendKeys(inputSendPostalCode, postalCode);
    }

    public void clickButtonFinish(){
        click(buttonClickFinish);
    }

    public boolean isVisibleMessageHDos(String message){
        By selector = By.xpath(String.format(XPATH_H2_MESSAGE, message));
       return isVisible(selector);

    }

    public boolean isVisibleMessageLogin(String message){
        By selector = By.xpath(String.format(XPATH_H3_MESSAGE, message));
        return isVisible(selector);

    }

    public boolean isVisibleSpanText(String text){
        By selector = By.xpath(String.format(XPATH_SPAN_TEXT, text));
        return isVisible(selector);

    }


}
