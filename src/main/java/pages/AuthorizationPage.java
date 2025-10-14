package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AuthorizationPage extends BasePage {

    private final By emailInput = By.xpath("//input[@name='name']");
    private final By passwordInput = By.xpath("//input[@name='Пароль']");
    private final By loginButton = By.xpath("//button[text()='Войти']");
    private final By recoveryLink = By.xpath("//a[text()='Восстановить пароль']");
    private final By loginFromRecovery = By.xpath("//a[text()='Войти']");

    public AuthorizationPage(WebDriver driver) {
        super(driver);
    }

    @Step("Ввести email: {email}")
    public void setEmail(String email) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));
        field.clear();
        field.sendKeys(email);
        wait.until(d -> email.equals(field.getAttribute("value")));
    }

    @Step("Ввести пароль: {password}")
    public void setPassword(String password) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        field.clear();
        field.sendKeys(password);
        wait.until(d -> password.equals(field.getAttribute("value")));
    }

    @Step("Нажать кнопку 'Войти'")
    public void clickLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    @Step("Выполнить вход с данными")
    public void login(String email, String password) {
        setEmail(email);
        setPassword(password);
        clickLogin();
    }

    @Step("Перейти к восстановлению пароля")
    public void goToRecovery() {
        wait.until(ExpectedConditions.elementToBeClickable(recoveryLink)).click();
    }

    @Step("Вернуться на страницу входа из формы восстановления")
    public void backToLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(loginFromRecovery)).click();
    }
}