package utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.File;

public class DriverFactory {

    // Имя файла драйвера Яндекс-Браузера при использовании в resources
    private static final String YANDEX_BINARY_RELATIVE = "src/main/resources/yandexdriver.exe";

    public static WebDriver create(String browser) {
        if (browser == null) browser = "chrome";
        switch (browser.toLowerCase()) {
            case "yandex":
                WebDriverManager.chromedriver().setup();
                ChromeOptions yandexOptions = new ChromeOptions();
                // Формируем абсолютный путь относительно корня проекта
                File yandexBinary = new File(YANDEX_BINARY_RELATIVE);
                yandexOptions.setBinary(yandexBinary.getAbsolutePath());
                return new ChromeDriver(yandexOptions);
            default:
                WebDriverManager.chromedriver().setup();
                return new ChromeDriver();
        }
    }
}
