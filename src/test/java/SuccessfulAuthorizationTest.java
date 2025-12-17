import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class SuccessfulAuthorizationTest {
    private WebDriver driver;
    private static final Logger logger = LoggerFactory.getLogger(SuccessfulAuthorizationTest.class);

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

    @Test
    @DisplayName("Successful authorization")
    @Description("Correct user data")
    public void testSuccessfulAuthorization() {
        LoginForm loginForm = new LoginForm(driver);
        logger.info(() -> "Вход с корректным логином и паролем.");
        loginForm.authorization("default", "1q2w3e");
        logger.info(() -> "Загрузка главной страницы после авторизации.");
        String currentUrl = driver.getCurrentUrl();
        assertEquals(UrlConstants.PUBLIC_ACCOUNT_PAGE, currentUrl, "Пользователь не был авторизован.");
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

