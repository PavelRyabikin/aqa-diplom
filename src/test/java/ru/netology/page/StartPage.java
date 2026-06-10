package ru.netology.page;

import static com.codeborne.selenide.Selenide.$x;

public class StartPage {

    public PaymentPage payByCard() {
        $x("//span[text()='Купить']").click();
        return new PaymentPage();
    }
}