package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RegistrationPage extends BasePage {

    private final By nameInput = By.xpath("//label[text()='Имя']/following-sibling::input");
    private final By emailInput = By.xpath("//label[text()='Email']/following-sibling::input");
    private final By passwordInput = By.xpath("//label[text()='Пароль']/following-sibling::input");
    private final By registerButton = By.xpath("//button[text()='Зарегистрироваться']");
    private final By loginLink = By.xpath("//a[text()='Войти']");
    private final By passwordError = By.xpath("//p[text()='Некорректный пароль']");

    public RegistrationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Перейти на страницу регистрации")
    public void goToRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Зарегистрироваться']"))).click();
    }

    @Step("Ввести имя: {name}")
    public void provideFirstName(String name) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(nameInput));
        field.clear();
        field.sendKeys(name);
        wait.until(d -> name.equals(field.getAttribute("value")));
    }

    @Step("Ввести email: {email}")
    public void provideEmailAddress(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        field.clear();
        field.sendKeys(email);
        wait.until(d -> email.equals(field.getAttribute("value")));
    }

    @Step("Ввести пароль: {password}")
    public void providePassword(String password) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        field.clear();
        field.sendKeys(password);
        wait.until(d -> password.equals(field.getAttribute("value")));
    }

    @Step("Заполнить форму регистрации")
    public void fillForm(String name, String email, String password) {
        provideFirstName(name);
        provideEmailAddress(email);
        providePassword(password);
        wait.until(ExpectedConditions.elementToBeClickable(registerButton)).click();
    }

    @Step("Проверить отображение ошибки некорректного пароля")
    public boolean isPasswordErrorVisible() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(passwordError)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Вернуться на страницу входа")
    public void backToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
}