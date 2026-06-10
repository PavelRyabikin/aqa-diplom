package ru.netology.page;

import static com.codeborne.selenide.Selenide.$x;

public class StartPage {

    public PaymentPage payByCard() {
        $x("//span[text()='Купить']").click();
        return new PaymentPage();
    }

    public PaymentPage payByCredit() {
        $x("//span[text()='Купить в кредит']").click();
        return new PaymentPage();
    }
}