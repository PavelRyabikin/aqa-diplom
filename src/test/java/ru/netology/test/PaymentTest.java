package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.page.StartPage;
import ru.netology.utils.SQLHelper;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class PaymentTest {

    @BeforeEach
    void setup() {
        SQLHelper.cleanDatabase();

        Configuration.headless = false;
        open("http://localhost:8080");
    }

    @Test
    void shouldPayWithApprovedCard() {
        var startPage = new StartPage();
        var paymentPage = startPage.payByCard();

        paymentPage.fillForm(DataHelper.getApprovedCard());
        paymentPage.verifySuccessNotification();
        assertEquals("APPROVED", SQLHelper.getPaymentStatus());
    }

    @Test
    void shouldDeclinePaymentWithDeclinedCard() {
        var startPage = new StartPage();
        var paymentPage = startPage.payByCard();

        paymentPage.fillForm(DataHelper.getDeclinedCard());
        paymentPage.verifyErrorNotification();
        assertEquals("DECLINED", SQLHelper.getPaymentStatus());
    }
}