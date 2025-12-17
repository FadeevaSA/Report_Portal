import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginForm {
    private final WebDriver driver;

    //Локатор поля Логин
    private final By fieldLogin = By.xpath(".//input[@name='login' and @placeholder='Login']");
    //Локатор поля Пароль
    private final By fieldPassword = By.xpath(".//input[@placeholder='Password']");
    //Локатор кнопки Login
    private final By buttonLogin = By.className("bigButton__color-organish--gj0Mz");
    //Локатор нотификации об ошибке входа
    public final By loginErrorNotification = By.xpath(".//div[contains(@class, 'notificationList__notification-item-wrapper--jwChc') and contains(@class, 'notification-transition-enter-done')]");

    public LoginForm(WebDriver driver) {
        this.driver = driver;
    }

    public void setLogin(String login) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(fieldLogin));
        //Найти поле Логин
        WebElement loginField = driver.findElement(fieldLogin);
        // Очистить поле
        loginField.clear();
        // Заполнить поле Логин новым значением
        loginField.sendKeys(login);
    }

    public void setPassword(String password) {
        //Найти поле Пароль
        WebElement loginField = driver.findElement(fieldPassword);
        // Очистить поле
        loginField.clear();
        // Заполнить поле Пароль новым значением
        loginField.sendKeys(password);
    }

    public void clickButtonLogin() {
        //Нажать на кнопку Login
        driver.findElement(buttonLogin).click();
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.or(
                        ExpectedConditions.visibilityOfElementLocated(loginErrorNotification),
                        ExpectedConditions.urlToBe(UrlConstants.PUBLIC_ACCOUNT_PAGE)
                ));

    }

    //Авторизация пользователя
    public void authorization(String login, String password) {
        setLogin(login);
        setPassword(password);
        clickButtonLogin();
    }
}
