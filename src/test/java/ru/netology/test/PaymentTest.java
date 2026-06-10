package ru.netology.test;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.page.PaymentPage;
import ru.netology.page.StartPage;
import ru.netology.utils.SQLHelper;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentTest {

    @BeforeAll
    static void setUpAll() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true));
        Configuration.headless = false;
        Configuration.browserSize = "1920x1080";
    }

    @AfterAll
    static void tearDownAll() {
        SelenideLogger.removeListener("allure");
    }

    @BeforeEach
    void setup() {
        SQLHelper.cleanDatabase();
        open("http://localhost:8080");
    }

    @Test
    void shouldPayWithApprovedCard() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getApprovedCard());
        paymentPage.verifySuccessNotification();
        assertEquals("APPROVED", SQLHelper.getPaymentStatus());
    }

    @Test
    void shouldDeclinePaymentWithDeclinedCard() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getDeclinedCard());
        paymentPage.verifyErrorNotification();
        assertEquals("DECLINED", SQLHelper.getPaymentStatus());
    }

    @Test
    void shouldFailWithEmptyCardNumber() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getEmptyCardNumber());
        paymentPage.verifyCardNumberError("Неверный формат");
    }

    @Test
    void shouldFailWithEmptyHolder() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getEmptyHolder());
        paymentPage.verifyHolderError("Поле обязательно для заполнения");
    }

    @Test
    void shouldFailWithInvalidMonth() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getInvalidMonth());
        paymentPage.verifyMonthError("Неверно указан срок действия карты");
    }

    @Test
    void shouldFailWithShortCvv() {
        PaymentPage paymentPage = new StartPage().payByCard();
        paymentPage.fillForm(DataHelper.getShortCvv());
        paymentPage.verifyCvvError("Неверный формат");
    }
}