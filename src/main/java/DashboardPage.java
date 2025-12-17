import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage {
    private final WebDriver driver;

    //Локатор страницы Dashboard
    public final By dashboardButton = By.cssSelector("a[href='#default_personal/dashboard']");
    //Локатор тестового дашборда
    public final By testDashboard = By.cssSelector("a.dashboardTable__name--t2a89:first-of-type");
    //Локатор кнопки Add new widget
    public final By buttonAddNewWidget = By.xpath("//span[text()='Add new widget']");
    //Локатор типа виджета "Launches table"
    public final By widgetType = By.xpath("//div[contains(@class, 'widgetTypeItem__widget-type-item-name--WYizn') and text()='Launches table']");
    //Локатор кнопки Next step
    public final By buttonNextStep = By.xpath("//span[text()='Next step']");
    //Локатор Configure
    public final By buttonConfigure = By.className("filterOptions__filter-options--OccFW");
    //Локатор ввода имени виджета
    public final By widgetName = By.xpath(".//input[@placeholder='Enter widget name']");
    //Локатор кнопки Add
    public final By buttonAdd = By.xpath("//button[@type='button' and text()='Add']");
    // Локатор кнопки удаления виджета
    public final By buttonDeleteWidget = By.xpath("//div[@class='widgetHeader__controls-block--A1dAJ']/div[contains(@class, 'widgetHeader__control--SQilp')][3]");
    // Локатор тестового виджета
    public final By testWidget = By.xpath("//div[contains(@class, 'widgetHeader__widget-name-block--AOAHS') and text()='Test Fadeeva']");
    // Локатор кнопки с подтверждением удаления
    public final By confirmDeletion = By.xpath("//button[contains(@class, 'bigButton__big-button--BmG4Q') and contains(@class, 'bigButton__color-tomato--jXOiC') and text()='Delete']");

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }

    public void clickDashboard() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(dashboardButton));
        //Нажать на раздел Dashboard
        driver.findElement(dashboardButton).click();
    }

    public void clickTestDashboard() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(testDashboard));
        //Нажать на тестовый дашборд
        driver.findElement(testDashboard).click();
    }

    public void clickButtonAddNewWidget() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(buttonAddNewWidget));
        //Нажать на кнопку добавления виджета
        driver.findElement(buttonAddNewWidget).click();
    }

    public void chooseWidgetType() {
        //Выбрать тип виджета, нажав на него
        driver.findElement(widgetType).click();
    }

    public void clickButtonNextStep() {
        // Пролистать до кнопки Next step и нажать на нее
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(buttonNextStep));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
        element.click();
    }

    public void chooseConfigure() {
        //Выбрать Configure, нажав на него
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(buttonConfigure));
        driver.findElement(buttonConfigure).click();
    }

    public void setWidgetName(String name) {
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.visibilityOfElementLocated(widgetName));
        //Найти поле ввода имени
        WebElement nameField = driver.findElement(widgetName);
        // Очистить поле
        nameField.clear();
        // Заполнить поле новым значением
        nameField.sendKeys(name);
    }

    public void clickButtonAdd() {
        //Нажать кнопку Add
        driver.findElement(buttonAdd).click();
    }

    //Создаем виджет
    public void createWidget(String name) {
        clickDashboard();
        clickTestDashboard();
        clickButtonAddNewWidget();
        chooseWidgetType();
        clickButtonNextStep();
        chooseConfigure();
        clickButtonNextStep();
        setWidgetName(name);
        clickButtonAdd();
    }

    public void checkWidget() {
        //Найти созданный виджет
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(testWidget));
        driver.findElement(testWidget);
    }

    public void widgetDelete() {
        //Выбрать тестовый виджет
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(testWidget));
        driver.findElement(testWidget).click();
        // Нажать удалить
        WebElement deleteButton = new WebDriverWait(driver, Duration.ofSeconds(20))
                .until(ExpectedConditions.visibilityOfElementLocated(buttonDeleteWidget));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", deleteButton);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", deleteButton);
        // Подтвердить удаление виджета
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(confirmDeletion));
        driver.findElement(confirmDeletion).click();
    }

}
