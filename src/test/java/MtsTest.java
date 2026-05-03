package MtsTest;

import org.junit.jupiter.api.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest {

    WebDriver driver;

    @BeforeEach
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.mts.by");
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testBlockTitle() {
        WebElement title = driver.findElement(
                By.xpath("//*[contains(text(),'Онлайн пополнение без комиссии')]")
        );

        assertTrue(title.isDisplayed());
    }

    @Test
    public void testPaymentLogos() {
        List<WebElement> logos = driver.findElements(
                By.xpath("//img[contains(@src,'visa') or contains(@src,'mastercard')]")
        );

        assertTrue(logos.size() > 0);
    }

    @Test
    public void testMoreInfoLink() {
        WebElement link = driver.findElement(
                By.linkText("Подробнее о сервисе")
        );

        link.click();

        assertTrue(driver.getCurrentUrl().contains("payments"));
    }

    @Test
    public void testFormSubmit() {

        // ввод номера
        WebElement phoneInput = driver.findElement(By.xpath("//input[@type='tel']"));
        phoneInput.sendKeys("297777777");

        // кнопка продолжить
        WebElement button = driver.findElement(
                By.xpath("//button[contains(text(),'Продолжить')]")
        );

        button.click();

        // простая проверка — страница изменилась
        assertTrue(driver.getPageSource().contains("Оплата"));
    }
}
