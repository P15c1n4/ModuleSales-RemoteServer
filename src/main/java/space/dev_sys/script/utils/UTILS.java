package space.dev_sys.script.utils;


import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import space.dev_sys.script.infra.CustomIllegalArgumentException;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Base64;

@Component
public class UTILS {

    private static boolean isLog;

    @Value("${app.log}")
    boolean logvalue;

    @PostConstruct
    public void init() {
        isLog = logvalue;
    }

    public static String decodeBase64(String base64) {
        try {
            byte[] byteKey = Base64.getDecoder().decode(base64);

            return new String(byteKey, StandardCharsets.UTF_8);

        }catch (IllegalArgumentException e){
            printErrorConsole("Invalid Base64 Key format... Error while decoding/convert Base64 Key: \nINVALID KEY ?", e.getMessage());
            throw new CustomIllegalArgumentException("Invalid Key Type", HttpStatus.BAD_REQUEST);
        }
    }

    public static byte[] decodeBase64ToBytes(String base64) {
        try {
            return Base64.getDecoder().decode(base64);
        }catch (IllegalArgumentException e){
            printErrorConsole("Error while decoding Base64 Key: \nINVALID BASE64 CONTENT ?", e.getMessage());
            throw new CustomIllegalArgumentException("Invalid Key Type", HttpStatus.BAD_REQUEST);
        }
    }

    public static String encodeBase64(String text) {
        try {
            return Base64.getEncoder().encodeToString(text.getBytes());

        }catch (Exception e){
            printErrorConsole("Error while encoding Base64 text, text: \n" + text, e.getMessage());
            throw new RuntimeException("Error while encoding Base64 text, text: \n" + text);
        }
    }

    public static void printAlertConsole(String msg){
        StringBuilder text = new StringBuilder();
        text.append("************ALERT*************\n")
            .append(getTimeNow())
            .append("\n")
            .append(msg)
            .append("\n******************************");
        System.out.println(text);

        if(isLog){
            writeLog(text.toString());
        }
    }
    public static void printErrorConsole(String msg, String error){
        StringBuilder text = new StringBuilder();
        text.append("************ERROR*************\n")
            .append(getTimeNow())
            .append("\n")
            .append(msg)
            .append("\n")
            .append("\nCheck logs file for more information *")
            .append("\n******************************");
        System.out.println(text);

        if(isLog){
            if(error != null){
                writeLog(text + "\nERROR MSG -->: " + error);
                return;
            }
            writeLog(text.toString());
        }
    }
    public static void printOkConsole(String msg){
        StringBuilder text = new StringBuilder();
        text.append("\n==============OK==============\n")
            .append(getTimeNow())
            .append("\n")
            .append(msg)
            .append("\n==============================");
        System.out.println(text);

        if(isLog){
            writeLog(text.toString());
        }
    }

    public static void printPlayerStatusConsole(String msg){
        StringBuilder text = new StringBuilder();
        text.append("------------Player------------\n")
                .append(getTimeNow())
                .append("\n")
                .append(msg)
                .append("\n------------------------------");
        System.out.println(text);

        if(isLog){
            writeLog(text.toString());
        }

    }

    public static String getTimeNow(){

        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        return "[" + now.format(formatter) + "]";
    }

    private static String getLogDataNow(){
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        return now.format(formatter);
    }

    public static void writeLog(String msg){
        Path path = Paths.get("./logs/" + getLogDataNow() + ".log");

        try {
            if (Files.notExists(path)) {
                Files.createFile(path);
            }

            Files.write(path, (msg + System.lineSeparator()).getBytes(),
                    StandardOpenOption.APPEND);

        } catch (IOException e) {
            printErrorConsole("Error while writing in log file!", e.getMessage());
        }
    }



}
