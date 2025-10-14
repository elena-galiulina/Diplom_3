package tests;

import api.Account;
import api.AccountSteps;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import pages.AuthorizationPage;
import pages.HomePage;
import pages.RegistrationPage;
import utils.DriverFactory;
import utils.TestAccountBuilder;

import static org.junit.jupiter.api.Assertions.assertTrue;

@Epic("Авторизация")
@Feature("Вход в систему")
public class LoginTests {

    private WebDriver driver;
    private HomePage homePage;
    private AuthorizationPage authPage;
    private RegistrationPage regPage;
    private AccountSteps accountSteps;
    private Account testUser;
    private String accessToken;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        driver = DriverFactory.create(browser);
        driver.get("https://stellarburgers.education-services.ru/");

        homePage = new HomePage(driver);
        authPage = new AuthorizationPage(driver);
        regPage = new RegistrationPage(driver);
        accountSteps = new AccountSteps();

        testUser = TestAccountBuilder.createRandomAccount();
        accountSteps.register(testUser);

        // Получаем токен для последующего удаления
        var response = accountSteps.login(testUser);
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
    @DisplayName("Вход через кнопку 'Войти в аккаунт' на главной странице")
    public void loginViaMainLoginButton() {
        homePage.clickLoginOnMain();
        authPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(homePage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' не отображается — вход не выполнен");
    }

    @Test
    @DisplayName("Вход через кнопку 'Личный кабинет'")
    public void loginViaAccountButton() {
        homePage.clickAccountButton();
        authPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(homePage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' не отображается — вход не выполнен");
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    public void loginViaRegistrationFormLink() {
        homePage.clickLoginOnMain();
        authPage.clickLogin(); // убедимся, что находимся на странице входа
        regPage.goToRegistration();
        regPage.backToLogin();
        authPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(homePage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' не отображается — вход не выполнен");
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    public void loginViaPasswordRecoveryFormLink() {
        homePage.clickLoginOnMain();
        authPage.goToRecovery();
        authPage.backToLogin();
        authPage.login(testUser.getEmail(), testUser.getPassword());

        assertTrue(homePage.isOrderButtonVisible(), "Кнопка 'Оформить заказ' не отображается — вход не выполнен");
    }
}