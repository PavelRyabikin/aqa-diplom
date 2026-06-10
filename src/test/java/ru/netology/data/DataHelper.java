package ru.netology.data;

import lombok.Value;

public class DataHelper {

    private DataHelper() {
    }

    @Value
    public static class CardInfo {
        String number;
        String month;
        String year;
        String holder;
        String cvv;
    }

    public static CardInfo getApprovedCard() {
        return new CardInfo(
                "1111 2222 3333 4444",
                "12",
                "27",
                "IVAN IVANOV",
                "123"
        );
    }

    public static CardInfo getDeclinedCard() {
        return new CardInfo(
                "5555 6666 7777 8888",
                "12",
                "27",
                "IVAN IVANOV",
                "123"
        );
    }
}