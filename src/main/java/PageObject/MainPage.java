package PageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class MainPage extends BasePage {

    //private WebDriverWait wait;
    public MainPage(WebDriver webDriver){
        super(webDriver);
    }

    //Переменная шаблон для подстановки индекса кнопки с вопросом
    private static String questionButton = "accordion__heading-%d";

    //Локатор для списка раскрывающихся элементов "Вопросы о важном"
    public WebElement getQuestionButtonByIndex(int questionButtonIndex) {
        return webDriver.findElement(By.id(String.format(questionButton, questionButtonIndex)));
    }

    //Геттер для шаблона
    public String getQuestionButton() {
        return questionButton;
    }

    //Переменная шаблон для подстановки индекса и получения ответа
    private static String аnswer = "accordion__panel-%d";

    //Локатор для ответов раскрывающихся элементов "Вопросы о важном"
    public WebElement getАnswerByIndex(int аnswerIndex) {
        return webDriver.findElement(By.id(String.format(аnswer, аnswerIndex)));
    }

    //Геттер для шаблона
    public String getАnswerByIndex() {
        return аnswer;
    }

    //область с вопросами
    private By regionLocator = By.className("Home_FourPart__1uthg");

    public By getRegionLocator() {
        return regionLocator;
    }

    //Кнопка заказать вверху страницы
    private By upOrderButton = By.xpath("//div[contains(@class, 'Header_Nav__AGCXC')]//button[contains(@class, 'Button_Button__ra12g')]");

    public void clickUpOrderButton() {
        WebElement upButton = wait.until(ExpectedConditions.elementToBeClickable(upOrderButton));
        upButton.click();
    }

    //Кнопка заказать внизу страницы
    private WebElement downOrderButton = webDriver.findElement(By.xpath("//div[contains(@class, 'Home_FinishButton__1_cWm')]//button[normalize-space()='Заказать']"));

    public void clickDownOrderButton() {
        ((JavascriptExecutor) webDriver).executeScript("arguments[0].scrollIntoView();", downOrderButton);
        wait.until(ExpectedConditions.elementToBeClickable(downOrderButton));
        downOrderButton.click();
    }

}
