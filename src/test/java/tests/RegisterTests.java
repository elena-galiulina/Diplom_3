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

@Epic("Регистрация")
@Feature("Создание аккаунта")
public class RegisterTests {

    private WebDriver driver;
    private HomePage homePage;
    private AuthorizationPage authPage;
    private RegistrationPage regPage;
    private AccountSteps accountSteps;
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
    @DisplayName("Успешная регистрация нового пользователя")
    public void successfulRegistration() {
        Account user = TestAccountBuilder.createRandomAccount();

        homePage.clickLoginOnMain();          // → страница входа
        regPage.goToRegistration();           // → страница регистрации
        regPage.fillForm(user.getName(), user.getEmail(), user.getPassword()); // регистрация

        // Добавляем небольшую задержку, чтобы страница входа успела загрузиться
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        // После регистрации — попадаем на страницу входа → логинимся
        authPage.login(user.getEmail(), user.getPassword());

        // Проверка входа: появление кнопки "Оформить заказ"
        assertTrue(homePage.isOrderButtonVisible(), "Вход после регистрации не выполнен");

        // Получаем токен для удаления
        var response = accountSteps.login(user);
        accessToken = response.jsonPath().getString("accessToken");
    }

    @Test
    @DisplayName("Ошибка при регистрации с паролем короче 6 символов")
    public void registrationFailsWithShortPassword() {
        Account user = TestAccountBuilder.createRandomAccount();

        homePage.clickLoginOnMain();
        regPage.goToRegistration();
        regPage.fillForm(user.getName(), user.getEmail(), "12345"); // 5 символов

        assertTrue(regPage.isPasswordErrorVisible(), "Не отображается сообщение об ошибке некорректного пароля");
    }
}