import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UnsuccessfulAuthorizationParameterizedTest {
    private WebDriver driver;
    private static final Logger logger = LoggerFactory.getLogger(UnsuccessfulAuthorizationParameterizedTest.class);

    @BeforeEach
    public void startTest() {
        logger.info(() -> "Запуск теста...");
        // Выбор браузера Chrome или Firefox
        //driver = new ChromeDriver();
        driver = new FirefoxDriver();
        driver.manage().window().maximize();
        driver.get(UrlConstants.LOGIN_PAGE);
        logger.info(() -> "Открыта страница авторизации: " + UrlConstants.LOGIN_PAGE);
    }

    @ParameterizedTest
    @CsvSource({
            "Anna, 1q2w3e", // неверный логин и верный пароль
            "default, 34323f3" // неверный пароль и верный логин
    })
    @DisplayName("Unsuccessful authorization")
    @Description("Incorrect user data")
    public void testUnsuccessfulAuthorization(String login, String password) {
        logger.info(() -> "Попытка авторизации с логином: " + login + " и паролем: " + password);
        LoginForm loginForm = new LoginForm(driver);
        loginForm.authorization(login, password);
        WebElement notificationElement = driver.findElement(loginForm.loginErrorNotification);
        assertTrue(notificationElement.isDisplayed(), "Сообщение об ошибке не отображается.");
        String currentUrl = driver.getCurrentUrl();
        assertEquals(UrlConstants.LOGIN_PAGE, currentUrl, "Пользователь не остался на странице логина.");
    }

    @AfterEach
    public void afterTest() {
        logger.info(() -> "Завершение теста...");
        if (driver != null) {
            driver.quit();
            logger.info(() -> "Браузер закрыт.");
        }
    }
}
