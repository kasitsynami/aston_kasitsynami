package tests;

import org.junit.jupiter.api.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.MtsHomePage;
import pages.PaymentPage;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTests {

    WebDriver driver;
    MtsHomePage homePage;

    @BeforeEach
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:\\drivers\\chromedriver.exe");
        driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
        driver.get("https://www.mts.by");

        homePage = new MtsHomePage(driver);
    }

    @AfterEach
    public void tearDown() {
        driver.quit();
    }

    @Test
    public void testPlaceholdersForAllServices() {
        assertTrue(homePage.isBlockTitleDisplayed());

        // Проверка плейсхолдеров (пример базовый)
        assertEquals("Номер телефона", homePage.getPhonePlaceholder());
        assertEquals("Сумма", homePage.getSumPlaceholder());
    }

    @Test
    public void testPaymentFlow() {
        homePage.enterPhone("297777777");
        homePage.enterSum("10");
        homePage.clickContinue();

        PaymentPage paymentPage = new PaymentPage(driver);

        assertTrue(paymentPage.isAmountDisplayed());
        assertTrue(paymentPage.isPhoneDisplayed());
        assertTrue(paymentPage.areCardFieldsPresent());
        assertTrue(paymentPage.arePaymentLogosPresent());
    }
}