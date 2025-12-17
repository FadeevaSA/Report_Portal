import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.platform.commons.logging.Logger;
import org.junit.platform.commons.logging.LoggerFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateWidgetTest {
    private WebDriver driver;

    private static final Logger logger = LoggerFactory.getLogger(CreateWidgetTest.class);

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
    @DisplayName("Widget create")
    @Description("New widget create")
    public void testCreateNewWidget() {
        LoginForm loginForm = new LoginForm(driver);
        logger.info(() -> "Вход с корректным логином и паролем.");
        loginForm.authorization("default", "1q2w3e");
        logger.info(() -> "Переход на страницу дашборда.");
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.createWidget("Test Fadeeva");
        logger.info(() -> "Виджет создан.");
        WebElement newWidget = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(dashboardPage.testWidget));
        assertTrue(newWidget.isDisplayed(), "Виджет не был создан.");
        logger.info(() -> "Удаление тестового виджета.");
        dashboardPage.widgetDelete();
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


