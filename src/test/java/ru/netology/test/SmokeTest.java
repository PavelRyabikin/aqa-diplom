package ru.netology.test;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selenide.*;
import static com.codeborne.selenide.Condition.*;

public class SmokeTest {

    @BeforeAll
    static void setup() {
        Configuration.baseUrl = "http://localhost:8080";
        Configuration.browserSize = "1920x1080";
    }

    @Test
    void shouldOpenMainPage() {
        open("/");

        $("h2").shouldHave(text("Путешествие дня"));
    }
}