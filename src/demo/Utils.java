package demo;

import java.security.MessageDigest;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Utils {

    public static void shraniRezultat(String uporabnik, String rezultat) {
        try (FileWriter writer = new FileWriter("rezultati.txt", true)) {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write(rezultat + " - " + timestamp + System.lineSeparator());
        } catch (IOException e) {
        }
    }

    public static String md5(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("MD5");
            byte[] array = md.digest(input.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (Exception e) {
            return null;
        }
    }

    public static boolean validnoUpIme(String username) {
        if (username == null || username.isEmpty()) {
            return false;
        }
        return username.matches("[a-zA-Z0-9]{3,}");
    }

}
