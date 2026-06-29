import PageObject.AboutRentPage;
import PageObject.MainPage;
import PageObject.OrderPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class OrderTest {
    private WebDriver driver;
    private WebDriverWait wait;
    private MainPage mainPage;
    private OrderPage orderPage;
    private AboutRentPage aboutRentPage;

    @BeforeEach
    void setUp() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--no-sandbox", "--disable-dev-shm-usage"); //"--headless=new",
        driver = new ChromeDriver(options);

//        FirefoxOptions options = new FirefoxOptions();
//        driver = new FirefoxDriver(options);
        driver.get("https://qa-scooter.education-services.ru/");

        mainPage = new MainPage(driver);

        wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        //закроем банер с принятием куки
        By cookieBannerButton = By.xpath("//button[contains(text(), 'да все привыкли')]");
        WebElement acceptButton = wait.until(ExpectedConditions.elementToBeClickable(cookieBannerButton));
        acceptButton.click();

    }

    @ParameterizedTest
    @MethodSource("orderData")
    @DisplayName("Оформление заказа через кнопку заказть вверху страницы")
    void executionOrderThroudUpOrderButton(String name, String surname, String address, String metro, String phone,
                                           int deliveryDay, String rentPeriod, String expectedSuccessText){
        mainPage.clickUpOrderButton();

        orderPage = new OrderPage(driver);

        orderPage.getInputName(name);
        orderPage.getInputSurname(surname);
        orderPage.getInputAddress(address);
        orderPage.inputMetroStation(metro);
        orderPage.inputPhoneNumber(phone);

        orderPage.clickNextButton();

        aboutRentPage = new AboutRentPage(driver);

        aboutRentPage.setInputDate(deliveryDay);
        aboutRentPage.setInputPriodTerm(rentPeriod);
        aboutRentPage.setBlackCheckBox();
        aboutRentPage.setComment("-");
        aboutRentPage.clickOrderButton();
        aboutRentPage.clickYesButton();

        String actualText = aboutRentPage.verifyOrderSuccess(expectedSuccessText);
        assertEquals(expectedSuccessText, actualText, "Текст в модальном окне отличатеся от успешного заказа");
    }

    @ParameterizedTest
    @MethodSource("orderData")
    @DisplayName("Оформление заказа через кнопку заказть внизу страницы")
    void executionOrderThroudDownOrderButton(String name, String surname, String address, String metro, String phone,
                                           int deliveryDay, String rentPeriod, String expectedSuccessText){
        mainPage.clickDownOrderButton();

        orderPage = new OrderPage(driver);

        orderPage.getInputName(name);
        orderPage.getInputSurname(surname);
        orderPage.getInputAddress(address);
        orderPage.inputMetroStation(metro);
        orderPage.inputPhoneNumber(phone);

        orderPage.clickNextButton();

        aboutRentPage = new AboutRentPage(driver);

        aboutRentPage.setInputDate(deliveryDay);
        aboutRentPage.setInputPriodTerm(rentPeriod);
        aboutRentPage.setBlackCheckBox();
        aboutRentPage.setComment("-");
        aboutRentPage.clickOrderButton();
        aboutRentPage.clickYesButton();

        String actualText = aboutRentPage.verifyOrderSuccess(expectedSuccessText);
        assertEquals(expectedSuccessText, actualText, "Текст в модальном окне отличатеся от успешного заказа");
    }

    static Stream<Arguments> orderData() {
        return Stream.of(
                Arguments.of("Лео", "Месси", "Стадион в Бостоне", "Китай-город", "+79990000000", 24, "двое суток", "Заказ оформлен"),
                Arguments.of("Криштиано", "Роналду", "Стадион в Хьюстоне", "ВДНХ", "+79991112233", 25, "трое суток", "Заказ оформлен")
        );
    }


    @AfterEach
    public void tearDown() {
        driver.quit();
    }
}
