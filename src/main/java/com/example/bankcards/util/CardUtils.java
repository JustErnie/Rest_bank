package com.example.bankcards.util;

public class CardUtils {
    public static String maskNumber(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}
