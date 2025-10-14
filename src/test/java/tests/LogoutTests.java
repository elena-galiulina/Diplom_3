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
@Feature("Выход из аккаунта")
public class LogoutTests {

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
        // После выхода пользователь уже не авторизован, но всё равно удалим через токен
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
    @DisplayName("Выход из аккаунта через кнопку 'Выход' в личном кабинете")
    public void logoutFromProfile() {
        homePage.clickAccountButton();

        // Нажимаем "Выйти"
        WebElement logoutButton = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[text()='Выход']")));
        logoutButton.click();

        // После выхода должна появиться кнопка "Войти"
        WebElement loginButton = new org.openqa.selenium.support.ui.WebDriverWait(driver, java.time.Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[text()='Войти']")));
        assertTrue(loginButton.isDisplayed(), "После выхода не отображается кнопка входа — выход не выполнен");
    }
}