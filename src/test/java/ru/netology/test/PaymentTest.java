package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.page.PaymentPage;
import ru.netology.page.StartPage;

import static com.codeborne.selenide.Selenide.open;

public class PaymentTest {

    @BeforeEach
    void setup() {
        Configuration.headless = false;
        open("http://localhost:8080");
    }

    @Test
    void shouldPayWithApprovedCard() {

        StartPage startPage = new StartPage();
        PaymentPage paymentPage = startPage.payByCard();
        paymentPage.fillForm(DataHelper.getApprovedCard());
        paymentPage.verifySuccessNotification();
    }
}