package tests;

import api.Account;
import api.AccountSteps;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import pages.AuthorizationPage;
import pages.HomePage;
import utils.DriverFactory;
import utils.TestAccountBuilder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Личный кабинет")
@Feature("Навигация")
public class ProfileTests {

    private WebDriver driver;
    private HomePage homePage;
    private AuthorizationPage authPage;
    private AccountSteps accountSteps;
    private String accessToken;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.create(browser);
        driver.get("https://stellarburgers.education-services.ru/");

        homePage = new HomePage(driver);
        authPage = new AuthorizationPage(driver);
        accountSteps = new AccountSteps();

        Account user = TestAccountBuilder.createRandomAccount();
        accountSteps.register(user);
        homePage.clickLoginOnMain();
        authPage.login(user.getEmail(), user.getPassword());

        var response = accountSteps.login(user);
        accessToken = response.jsonPath().getString("accessToken");
    }

    @AfterEach
    public void tearDown() {
        if (accessToken != null) {
            try {
                accountSteps.delete(accessToken);
            } catch (Exception e) {
                System.out.println("Не удалось удалить пользователя: " + e.getMessage());
            }
        }
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    @DisplayName("Переход в личный кабинет по кнопке 'Личный кабинет'")
    public void navigateToProfile() {
        homePage.clickAccountButton();
        assertTrue(homePage.isProfilePageOpened(), "URL не содержит '/account' — переход не выполнен");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по кнопке 'Конструктор'")
    public void navigateFromProfileToConstructorViaButton() {
        homePage.clickAccountButton();

        // Клик по "Конструктор" в хедере
        WebElement constructorLink = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//p[text()='Конструктор']")));
        constructorLink.click();

        assertTrue(homePage.isOrderButtonVisible(), "Не удалось вернуться в конструктор через кнопку 'Конструктор'");
    }

    @Test
    @DisplayName("Переход из личного кабинета в конструктор по логотипу Stellar Burgers")
    public void navigateFromProfileToConstructorViaLogo() {
        homePage.clickAccountButton();

        // Клик по логотипу
        WebElement logo = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='AppHeader_header__logo__2D0X2']")));
        logo.click();

        assertTrue(homePage.isOrderButtonVisible(), "Не удалось вернуться в конструктор через логотип");
    }
}