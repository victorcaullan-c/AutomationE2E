package drivers;


import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {
//    public static void createDriver(){
//        WebDriverManager.chromedriver().setup();
//        WebDriver driver = new ChromeDriver();
//        driver.manage().window().maximize();
//        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
//        DriverManager.setDriver(driver);
//    }
    public static void createDriver() {
        WebDriverManager.chromedriver().setup();

        // Configuraciones para desactivar completamente el gestor de contraseñas
        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        // AGREGAR estas nuevas configuraciones:
        prefs.put("password_manager_enabled", false);
        prefs.put("profile.password_manager_leak_detection", false); // Desactiva detección de violaciones

        ChromeOptions options = new ChromeOptions();
        options.setExperimentalOption("prefs", prefs);
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        // AGREGAR estos argumentos para desactivar el gestor de contraseñas:
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.addArguments("--disable-save-password-bubble"); // Desactiva popup de guardar contraseña

        // Excluir switches de automatización que Chrome usa
        // options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});

        WebDriver driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(20));
        DriverManager.setDriver(driver);
    }

    public static void quitDriver(){
        WebDriver driver= DriverManager.getDriver();
        if(driver!= null){
            driver.quit();
            DriverManager.unload();        }
    }

}
