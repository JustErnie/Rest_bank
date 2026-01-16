package com.example.bankcards.util;

import com.example.bankcards.dto.EncryptionResult;
import com.example.bankcards.exception.CryptoException;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Base64;

@Component
public class AesEncryptionService {
    public static final String TRANSFORMATION = "AES/GCM/NoPadding";
    public static final int TAG_LENGTH = 128;
    private final SecretKey secretKey;

//    @Value("${encryption.aes.key}")
//    private String base64Key;


    public AesEncryptionService(@Value("${encryption.aes.key}") String base64Key) {
        byte[] keyBytes = Base64.getDecoder().decode(base64Key);
        if (keyBytes.length != 32) {
            throw new IllegalArgumentException("Invalid key length for AES-256");
        }
        this.secretKey = new SecretKeySpec(keyBytes, "AES");
    }

    public EncryptionResult encrypt(String cardNumber) {
        try {
            byte[] iv = new byte[16];
            SecureRandom secureRandom = new SecureRandom();
            secureRandom.nextBytes(iv);

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(TAG_LENGTH, iv);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey, gcmSpec);

            byte[] ciphertext = cipher.doFinal(cardNumber.getBytes(StandardCharsets.UTF_8));

            return new EncryptionResult(
                    Base64.getEncoder().encodeToString(ciphertext),
                    Base64.getEncoder().encodeToString(iv)
            );
        } catch (Exception e) {
            throw new CryptoException("Encryption failed", e);
        }
    }

    public String decrypt(EncryptionResult encryptionResult) {
        try {
            byte[] iv = Base64.getDecoder().decode(encryptionResult.getIv());
            byte[] ciphertext = Base64.getDecoder().decode(encryptionResult.getCiphertext());

            Cipher cipher = Cipher.getInstance(TRANSFORMATION);
            GCMParameterSpec gcmSpec = new GCMParameterSpec(TAG_LENGTH, iv);
            cipher.init(Cipher.DECRYPT_MODE, secretKey, gcmSpec);

            byte[] original = cipher.doFinal(ciphertext);
            return new String(original);

        } catch (Exception e) {
            throw new CryptoException("Decryption failed", e);
        }
    }
}