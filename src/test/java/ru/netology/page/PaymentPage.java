package ru.netology.page;

import ru.netology.data.DataHelper.CardInfo;

import java.time.Duration;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$x;

public class PaymentPage {

    public void fillForm(CardInfo cardInfo) {
        $x("//input[@placeholder='0000 0000 0000 0000']").setValue(cardInfo.getNumber());
        $x("//input[@placeholder='08']").setValue(cardInfo.getMonth());
        $x("//input[@placeholder='22']").setValue(cardInfo.getYear());
        $x("//span[text()='Владелец']/..//input").setValue(cardInfo.getHolder());
        $x("//input[@placeholder='999']").setValue(cardInfo.getCvv());
        $x("//span[text()='Продолжить']").click();
    }

    public void verifySuccessNotification() {
        $x("//div[contains(@class,'notification_status_ok')]")
                .shouldBe(visible, Duration.ofSeconds(15));
    }

    public void verifyErrorNotification() {
        $x("//div[contains(@class,'notification_status_error')]")
                .shouldBe(visible, Duration.ofSeconds(15));
    }

    public void verifyCardNumberError(String expectedText) {
        $x("//span[text()='Номер карты']/..//span[@class='input__sub']")
                .shouldBe(visible)
                .shouldHave(text(expectedText));
    }

    public void verifyHolderError(String expectedText) {
        $x("//span[text()='Владелец']/..//span[@class='input__sub']")
                .shouldBe(visible)
                .shouldHave(text(expectedText));
    }

    public void verifyMonthError(String expectedText) {
        $x("//span[text()='Месяц']/..//span[@class='input__sub']")
                .shouldBe(visible)
                .shouldHave(text(expectedText));
    }

    public void verifyCvvError(String expectedText) {
        $x("//span[text()='CVC/CVV']/..//span[@class='input__sub']")
                .shouldBe(visible)
                .shouldHave(text(expectedText));
    }
}