package space.dev_sys.script.service.security;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import space.dev_sys.script.infra.CustomIllegalArgumentException;
import space.dev_sys.script.utils.UTILS;

import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.awt.image.BufferedImage;
import java.nio.charset.StandardCharsets;
import java.security.*;
import java.util.Arrays;
import java.util.Base64;
import java.util.HexFormat;

@Service
public class EncryptService {
    //FAKE RANDOM KEY!
    final String RANDOM_KEY = "c62ee4fdf31b46d3b581d7a72f7e632156080034adb5cb1d3a90f3bfd05c196a";
    final int FAKE_CODE_SIZE = 700000;

    public String encrypt(String json, String key)  {

        try {
            byte[] iv = new byte[16];
            new SecureRandom().nextBytes(iv);
            IvParameterSpec ivSpec = new IvParameterSpec(iv);


            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");

            cipher.init(Cipher.ENCRYPT_MODE, makeKeyAES(key), ivSpec);

            byte[] encryptedBytes = cipher.doFinal(json.getBytes(StandardCharsets.UTF_8));

            byte[] ivAndCiphertext = new byte[iv.length + encryptedBytes.length];
            System.arraycopy(iv, 0, ivAndCiphertext, 0, iv.length);
            System.arraycopy(encryptedBytes, 0, ivAndCiphertext, iv.length, encryptedBytes.length);

            return Base64.getEncoder().encodeToString(ivAndCiphertext);

        } catch (Exception e) {
            UTILS.printErrorConsole("Error while encrypting.", e.getMessage());
            throw new RuntimeException();
        }

    }

    public String decrypt(String encryptBase64, String key)  {
        try{
            byte[] bytes = UTILS.decodeBase64ToBytes(encryptBase64);
            byte[] iv = Arrays.copyOfRange(bytes, 0, 16);
            byte[] encryptedBytes = Arrays.copyOfRange(bytes, 16, bytes.length);

            IvParameterSpec ivSpec = new IvParameterSpec(iv);

            Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
            cipher.init(Cipher.DECRYPT_MODE, makeKeyAES(key), ivSpec);

            return new String(cipher.doFinal(encryptedBytes), StandardCharsets.UTF_8);

        } catch (Exception e) {
            UTILS.printErrorConsole("Error, cant decrypt code. Send code 400", e.getMessage());
            throw new CustomIllegalArgumentException("Error", HttpStatus.BAD_REQUEST);
        }
    }

    private SecretKeySpec makeKeyAES(String key) throws NoSuchAlgorithmException {
        byte[] newKey =  HexFormat.of().parseHex(key);

        return new SecretKeySpec(newKey, "AES");
    }


    public String makeFakeCode() {
        byte[] iv = new byte[FAKE_CODE_SIZE];
        new SecureRandom().nextBytes(iv);

        String ivBase64 = Base64.getEncoder().encodeToString(iv);
        return encrypt(ivBase64, RANDOM_KEY);

    }


}
