package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.Map;

public class HomePage extends BasePage {

    private final By loginButtonOnMain = By.xpath("//button[text()='Войти в аккаунт']");
    private final By accountButton = By.xpath("//p[text()='Личный Кабинет']");
    private final By orderButton = By.xpath("//button[text()='Оформить заказ']");

    private final Map<String, By> sections = Map.of(
            "Булки", By.xpath("//span[text()='Булки']"),
            "Соусы", By.xpath("//span[text()='Соусы']"),
            "Начинки", By.xpath("//span[text()='Начинки']")
    );

    private final Map<String, By> selectedSections = Map.of(
            "Булки", By.xpath("//div[contains(@class, 'tab_tab_type_current')]//span[text()='Булки']"),
            "Соусы", By.xpath("//div[contains(@class, 'tab_tab_type_current')]//span[text()='Соусы']"),
            "Начинки", By.xpath("//div[contains(@class, 'tab_tab_type_current')]//span[text()='Начинки']")
    );

    public HomePage(WebDriver driver) {
        super(driver);
    }

    @Step("Клик по кнопке 'Войти в аккаунт' на главной")
    public void clickLoginOnMain() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonOnMain)).click();
    }

    @Step("Клик по 'Личный кабинет'")
    public void clickAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(accountButton)).click();
    }

    @Step("Проверка видимости кнопки 'Оформить заказ'")
    public boolean isOrderButtonVisible() {
        WebElement el = wait.until(ExpectedConditions.visibilityOfElementLocated(orderButton));
        return el.isDisplayed();
    }

    @Step("Клик по разделу: {section}")
    public void clickSection(String section) {
        wait.until(ExpectedConditions.elementToBeClickable(sections.get(section))).click();
    }

    @Step("Проверка активности раздела: {section}")
    public boolean isSectionActive(String section) {
        try {
            WebElement el = driver.findElement(selectedSections.get(section));
            return el.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    @Step("Переключиться на раздел: {section}")
    public void switchToSection(String section) {
        clickSection(section);
        // Ждём, пока раздел станет активным
        wait.until(d -> isSectionActive(section));
    }

    @Step("Проверить, что открыта страница личного кабинета")
    public boolean isProfilePageOpened() {
        return wait.until(ExpectedConditions.urlContains("/account"));
    }
}