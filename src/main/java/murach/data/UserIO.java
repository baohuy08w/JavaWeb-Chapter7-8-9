package murach.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.StringTokenizer;

import murach.business.User;

public class UserIO {

    public static synchronized boolean add(User user, String filepath) {
        if (user == null || filepath == null) {
            return false;
        }
        try {
            File file = new File(filepath);
            File parent = file.getParentFile();
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
            try (PrintWriter out = new PrintWriter(
                    new OutputStreamWriter(new FileOutputStream(file, true), StandardCharsets.UTF_8))) {
                out.println(sanitize(user.getEmail()) + "|"
                        + sanitize(user.getFirstName()) + "|"
                        + sanitize(user.getLastName()));
            }
            return true;
        } catch (IOException e) {
            System.err.println("UserIO.add error: " + e.getMessage());
            return false;
        }
    }

    public static synchronized User getUser(String email, String filepath) {
        if (email == null || email.isEmpty() || filepath == null) {
            return null;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
        }
        User matched = null;
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() < 3) {
                    continue;
                }
                String emailAddress = t.nextToken().trim();
                String firstName = t.nextToken().trim();
                String lastName = t.nextToken().trim();
                if (emailAddress.equalsIgnoreCase(email)) {
                    matched = new User(firstName, lastName, emailAddress);
                }
            }
        } catch (IOException e) {
            System.err.println("UserIO.getUser error: " + e.getMessage());
        }
        return matched;
    }

    public static synchronized ArrayList<User> getUsers(String filepath) {
        ArrayList<User> users = new ArrayList<>();
        if (filepath == null) {
            return users;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return users;
        }
        try (BufferedReader in = new BufferedReader(
                new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8))) {
            String line;
            while ((line = in.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }
                StringTokenizer t = new StringTokenizer(line, "|");
                if (t.countTokens() < 3) {
                    continue;
                }
                String email = t.nextToken().trim();
                String firstName = t.nextToken().trim();
                String lastName = t.nextToken().trim();
                users.add(new User(firstName, lastName, email));
            }
        } catch (IOException e) {
            System.err.println("UserIO.getUsers error: " + e.getMessage());
        }
        return users;
    }

    private static String sanitize(String s) {
        if (s == null) {
            return "";
        }
        return s.replace("|", " ").replace("\r", "").replace("\n", "").trim();
    }
}
