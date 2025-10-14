package tests;

import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.HomePage;
import utils.DriverFactory;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Конструктор")
@Feature("Переход по разделам")
public class SectionTests {

    private WebDriver driver;
    private HomePage homePage;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.create(browser);
        driver.get("https://stellarburgers.education-services.ru/");
        homePage = new HomePage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход к разделу 'Булки'")
    public void switchToBunsSection() {
        homePage.switchToSection("Соусы"); // сначала уйдём из "Булок"
        homePage.switchToSection("Булки");
        assertTrue(homePage.isSectionActive("Булки"), "Раздел 'Булки' не активен");
    }

    @Test
    @DisplayName("Переход к разделу 'Соусы'")
    public void switchToSaucesSection() {
        homePage.switchToSection("Соусы");
        assertTrue(homePage.isSectionActive("Соусы"), "Раздел 'Соусы' не активен");
    }

    @Test
    @DisplayName("Переход к разделу 'Начинки'")
    public void switchToFillingsSection() {
        homePage.switchToSection("Начинки");
        assertTrue(homePage.isSectionActive("Начинки"), "Раздел 'Начинки' не активен");
    }
}