package ru.netology.data;

import com.github.javafaker.Faker;
import lombok.Value;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

public class DataHelper {

    private static final Faker faker = new Faker(new Locale("en"));
    private static final Faker fakerRu = new Faker(new Locale("ru"));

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

    private static String generateMonth(int monthsToAdd) {
        return LocalDate.now()
                .plusMonths(monthsToAdd)
                .format(DateTimeFormatter.ofPattern("MM"));
    }

    private static String generateYear(int yearsToAdd) {
        return LocalDate.now()
                .plusYears(yearsToAdd)
                .format(DateTimeFormatter.ofPattern("yy"));
    }

    private static String generateHolder() {
        return faker.name().fullName().toUpperCase();
    }

    private static String generateRussianHolder() {
        return fakerRu.name().fullName().toUpperCase();
    }

    private static String generateCvv() {
        return faker.number().digits(3);
    }

    public static CardInfo getApprovedCard() {
        return new CardInfo(
                "1111 2222 3333 4444",
                generateMonth(1),
                generateYear(1),
                generateHolder(),
                generateCvv()
        );
    }

    public static CardInfo getDeclinedCard() {
        return new CardInfo(
                "5555 6666 7777 8888",
                generateMonth(1),
                generateYear(1),
                generateHolder(),
                generateCvv()
        );
    }

    public static CardInfo getUnknownCard() {
        var card = getApprovedCard();

        return new CardInfo(
                "4444 4444 4444 4444",
                card.getMonth(),
                card.getYear(),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getEmptyCardNumber() {
        var card = getApprovedCard();

        return new CardInfo(
                "",
                card.getMonth(),
                card.getYear(),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getEmptyMonth() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                "",
                card.getYear(),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getZeroMonth() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                "00",
                card.getYear(),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getInvalidMonth() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                "13",
                card.getYear(),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getPastYear() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                generateYear(-1),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getFutureYear() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                generateYear(7),
                card.getHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getEmptyHolder() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                card.getYear(),
                "",
                card.getCvv()
        );
    }

    public static CardInfo getRussianHolder() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                card.getYear(),
                generateRussianHolder(),
                card.getCvv()
        );
    }

    public static CardInfo getEmptyCvv() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                card.getYear(),
                card.getHolder(),
                ""
        );
    }

    public static CardInfo getShortCvv() {
        var card = getApprovedCard();

        return new CardInfo(
                card.getNumber(),
                card.getMonth(),
                card.getYear(),
                card.getHolder(),
                "12"
        );
    }
}