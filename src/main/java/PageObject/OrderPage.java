package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class OrderPage extends BasePage {

    public OrderPage(WebDriver webDriver) {
        super(webDriver);
    }

    //поле для ввода имени
    private By inputNameField = By.cssSelector("input[placeholder='* Имя']");

    //заполнения поля ввода имени
    public void getInputName(String name) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputNameField));
        field.clear();
        field.sendKeys(name);
    }

    //поле для ввода фамилии
    private By inputSurnameField = By.cssSelector("input[placeholder='* Фамилия']");

    //заполнения поля ввода фамилии
    public void getInputSurname(String surname) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputSurnameField));
        field.clear();
        field.sendKeys(surname);
    }

    //поле для ввода адреса
    private By inputAddressField = By.cssSelector("input[placeholder='* Адрес: куда привезти заказ']");

    //заполнения поля ввода адреса
    public void getInputAddress(String address) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputAddressField));
        field.clear();
        field.sendKeys(address);
    }

    //поле для ввода станции метро
    private By inputMetroStationField = By.cssSelector("input[placeholder='* Станция метро']");

    //для списка
    private  By metroInputField = By.className("select-search__input");

    private By getMetroOptionLocator(String metroName) {
        return By.xpath("//div[@role='option' and contains(text(), '" + metroName + "')]");
    }

    //заполнения поля ввода станции метро
    public void inputMetroStation(String metro) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputMetroStationField));
        field.click();
        field.sendKeys(metro);
        By optionLocator = By.xpath("//div[contains(text(), '" + metro + "')]");
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
        wait.until(ExpectedConditions.invisibilityOf(option));
    }

    //поле для ввода номера телефона
    private By inputPhoneNumberField = By.cssSelector("input[placeholder='* Телефон: на него позвонит курьер']");

    //заполнения поля ввода номера телефона
    public void inputPhoneNumber(String phone) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputPhoneNumberField));
        field.clear();
        field.sendKeys(phone);
    }

    //кнопка далее
    private By nextButton = By.cssSelector("button.Button_Button__ra12g.Button_Middle__1CSJM");

    public void clickNextButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(nextButton));
        btn.click();
    }

}
