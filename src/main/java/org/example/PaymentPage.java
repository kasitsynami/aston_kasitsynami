package pages;

import org.openqa.selenium.*;
import java.util.List;

public class PaymentPage {

    WebDriver driver;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
    }

    private By amount = By.xpath("//*[contains(text(),'BYN')]");
    private By phone = By.xpath("//*[contains(text(),'297777777')]");

    private By cardFields = By.xpath("//input[contains(@placeholder,'карты')]");
    private By logos = By.xpath("//img[contains(@src,'visa') or contains(@src,'mastercard')]");

    public boolean isAmountDisplayed() {
        return driver.findElement(amount).isDisplayed();
    }

    public boolean isPhoneDisplayed() {
        return driver.findElement(phone).isDisplayed();
    }

    public boolean areCardFieldsPresent() {
        return driver.findElements(cardFields).size() > 0;
    }

    public boolean arePaymentLogosPresent() {
        return driver.findElements(logos).size() > 0;
    }
}