package com.example.bankcards.util;

import com.example.bankcards.dto.EncryptionResult;

public class CardUtils {
    public static String maskNumber(String cardNumber) {
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }

    public static String convertEncryptionResultToString(EncryptionResult encryptionResult) {
        return encryptionResult.getIv() + ":" + encryptionResult.getCiphertext();
    }

    public static EncryptionResult convertStringToEncryptionResult(String stringToConvert){
        String[] split = stringToConvert.split(":");
        return new EncryptionResult(split[1], split[0]);
    }

    public static String validate(String fullNumber) {
        String noSpacesStr = fullNumber.replace(" ", "");
        if (noSpacesStr.length() != 16) throw new IllegalArgumentException("Card number must be 16 digits");
        return noSpacesStr;
    }
}
