package ass;

import java.io.*;
import java.util.*;

public class FileHelper {

    public static void writeLine(String filename, String line) {
        try (FileWriter fw = new FileWriter(filename, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(line);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static List<String> readAll(String filename) {
        List<String> lines = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                lines.add(line);
            }
        } catch (IOException e) {
            // ignore if file not found (first time use)
        }
        return lines;
    }

    // ✅ Fix for your login check
public static boolean checkLogin(String fileName, String username, String password) {
    List<String> lines = readAll(fileName);
    for (String line : lines) {
        String[] parts = line.split(",");
        if (parts.length >= 6) {
            String fileUsername = parts[4].trim(); // username
            String filePassword = parts[5].trim(); // password
            if (fileUsername.equals(username) && filePassword.equals(password)) {
                return true;
            }
        } else if (parts.length == 2) {
            // fallback if file only has username,password
            if (parts[0].trim().equals(username) && parts[1].trim().equals(password)) {
                return true;
            }
        }
    }
    return false;
}
}
