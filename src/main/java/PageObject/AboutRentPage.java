package PageObject;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AboutRentPage extends BasePage {

    public AboutRentPage(WebDriver webDriver) {
        super(webDriver);
    }

    //поле для ввода даты
    private By inputDateField = By.cssSelector("input[placeholder='* Когда привезти самокат']");

    //выбор локатора даты из окна выбора даты после
    public By getInputDate(int day) {
        String dataString = String.format("%02d", day);
        return By.cssSelector("div.react-datepicker_day.react-datepicker_day--" + dataString);
    }

    // Ищем элемент, у которого в классе есть 'react-datepicker__day' и текст элемента равен нашему дню.
    private By getDateCellLocator(int day) {
        return By.xpath(
                "//div[contains(@class, 'react-datepicker__day') " +
                        "and not(contains(@class, '--disabled')) " +
                        "and text() = '" + day + "']"
        );
    }

    //заполнения даты по локатору
    public void setInputDate(int day) {
        WebElement dateInput = wait.until(ExpectedConditions.elementToBeClickable(inputDateField));
        dateInput.click();
        By anyActiveDay = By.xpath("//div[contains(@class, 'react-datepicker__day') and not(contains(@class, '--disabled'))]");
        wait.until(ExpectedConditions.visibilityOfElementLocated(anyActiveDay));
        By dateCellLocator = getDateCellLocator(day);
        WebElement dateCell = wait.until(ExpectedConditions.elementToBeClickable(dateCellLocator));
        dateCell.click();
        wait.until(ExpectedConditions.invisibilityOfElementLocated(dateCellLocator));
    }

    //поле для ввода срока аренды
    private By inputPriodTerm = By.className("Dropdown-placeholder");

    //выбор срока арнеды из выпадающего списка
    public By getInputPriodTerm(String text) {
        return By.xpath("//div[contains(@class, 'Dropdown-option') and @role='option' and text()='" +text+ "']");
    }

    //заполнение аренды из выпадающего списка по локатору
    public void setInputPriodTerm(String periodText){
        WebElement trigger = wait.until(ExpectedConditions.elementToBeClickable(inputPriodTerm));
        trigger.click();
        By optionLocator = getInputPriodTerm(periodText);
        WebElement option = wait.until(ExpectedConditions.elementToBeClickable(optionLocator));
        option.click();
        wait.until(ExpectedConditions.invisibilityOf(option));
    }

    //чекбокс черный
    private By blackCheckBox = By.id("black");

    //поставить черный чекбокс
    public void setBlackCheckBox() {
        WebElement cb = wait.until(ExpectedConditions.elementToBeClickable(blackCheckBox));
        if (!cb.isSelected())
            cb.click();
    }

    //чекбокс серый
    private By grayCheckBox = By.id("gray");

    //поставить серый чекбокс
    public void setGrayCheckBox() {
        WebElement cb = wait.until(ExpectedConditions.elementToBeClickable(grayCheckBox));
        if (!cb.isSelected())
            cb.click();
    }

    //поле для ввода комментария для курьера
    private By inputCommentField = By.cssSelector("input[placeholder='Комментарий для курьера']");

    //добавить комментарий
    public void setComment(String comment) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(inputCommentField));
        field.clear();
        field.sendKeys(comment);
    }

    //Кнопка заказать
    private By orderButton = By.xpath("//button[contains(@class, 'Inverted')]/following-sibling::button[1]");

    //Нажать на кнопку заказать
    public void clickOrderButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(orderButton));
            btn.click();
    }

    //Кнопка ДА
    private By yesButton = By.xpath("//button[contains(@class, 'Button_Button__ra12g') and contains(text(), 'Да')]");

    //Нажать на кнопку да
    public void clickYesButton() {
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(yesButton));
        btn.click();
    }

    //Текст в модальном окне с результатом заказа
    private By modalOrderHeader = By.className("Order_ModalHeader__3FDaJ");

    //ожидаем текст
    public String verifyOrderSuccess(String expectedText) {
        WebElement header = wait.until(ExpectedConditions.visibilityOfElementLocated(modalOrderHeader));
        String actualText = header.getText();
        String firstLine = actualText.split("\n")[0];
        return firstLine;
    }
}
