package ru.netology.test;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.*;
import ru.netology.data.DataHelper;
import ru.netology.page.PaymentPage;
import ru.netology.page.StartPage;
import ru.netology.utils.SQLHelper;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentCreditTest {

    @BeforeAll
    static void setUpAll() {
        SelenideLogger.addListener("allure", new AllureSelenide().screenshots(true));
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
    void shouldPayCreditWithApprovedCard() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getApprovedCard());
        paymentPage.verifySuccessNotification();
        assertEquals("APPROVED", SQLHelper.getCreditStatus());
    }

    @Test
    void shouldDeclineCreditWithDeclinedCard() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getDeclinedCard());
        paymentPage.verifyErrorNotification();
        assertEquals("DECLINED", SQLHelper.getCreditStatus());
    }

    @Test
    void shouldFailCreditWithEmptyCardNumber() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getEmptyCardNumber());
        paymentPage.verifyCardNumberError("Неверный формат");
    }

    @Test
    void shouldFailCreditWithUnknownCard() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getUnknownCard());
        paymentPage.verifyErrorNotification();
    }

    @Test
    void shouldFailCreditWithEmptyMonth() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getEmptyMonth());
        paymentPage.verifyMonthError("Неверный формат");
    }

    @Test
    void shouldFailCreditWithZeroMonth() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getZeroMonth());
        paymentPage.verifyMonthError("Неверно указан срок действия карты");
    }

    @Test
    void shouldFailCreditWithInvalidMonth() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getInvalidMonth());
        paymentPage.verifyMonthError("Неверно указан срок действия карты");
    }

    @Test
    void shouldFailCreditWithPastYear() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getPastYear());
        paymentPage.verifyYearError("Истёк срок действия карты");
    }

    @Test
    void shouldFailCreditWithTooFarYear() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getFutureYear());
        paymentPage.verifyYearError("Неверно указан срок действия карты");
    }

    @Test
    void shouldFailCreditWithEmptyHolder() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getEmptyHolder());
        paymentPage.verifyHolderError("Поле обязательно для заполнения");
    }

    @Test
    void shouldFailCreditWithRussianHolder() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getRussianHolder());
        paymentPage.verifyHolderError("Неверный формат");
    }

    @Test
    void shouldFailCreditWithEmptyCvv() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getEmptyCvv());
        paymentPage.verifyCvvError("Неверный формат");
    }

    @Test
    void shouldFailCreditWithShortCvv() {
        PaymentPage paymentPage = new StartPage().payByCredit();
        paymentPage.fillForm(DataHelper.getShortCvv());
        paymentPage.verifyCvvError("Неверный формат");
    }
}