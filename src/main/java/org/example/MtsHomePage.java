package pages;

import org.openqa.selenium.*;
import java.util.List;

public class MtsHomePage {

    WebDriver driver;

    public MtsHomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Заголовок блока
    private By blockTitle = By.xpath("//*[contains(text(),'Онлайн пополнение без комиссии')]");

    // Вкладки услуг
    private By serviceTabs = By.xpath("//ul[contains(@class,'tabs')]//li");

    // Поля ввода
    private By phoneField = By.xpath("//input[@type='tel']");
    private By sumField = By.xpath("//input[@placeholder='Сумма']");

    // Кнопка
    private By continueButton = By.xpath("//button[contains(text(),'Продолжить')]");

    // Логотипы
    private By paymentLogos = By.xpath("//img[contains(@src,'visa') or contains(@src,'mastercard')]");

    public boolean isBlockTitleDisplayed() {
        return driver.findElement(blockTitle).isDisplayed();
    }

    public List<WebElement> getServiceTabs() {
        return driver.findElements(serviceTabs);
    }

    public String getPlaceholder(By locator) {
        return driver.findElement(locator).getAttribute("placeholder");
    }

    public String getPhonePlaceholder() {
        return getPlaceholder(phoneField);
    }

    public String getSumPlaceholder() {
        return getPlaceholder(sumField);
    }

    public void enterPhone(String phone) {
        driver.findElement(phoneField).sendKeys(phone);
    }

    public void enterSum(String sum) {
        driver.findElement(sumField).sendKeys(sum);
    }

    public void clickContinue() {
        driver.findElement(continueButton).click();
    }

    public boolean areLogosDisplayed() {
        return driver.findElements(paymentLogos).size() > 0;
    }
}