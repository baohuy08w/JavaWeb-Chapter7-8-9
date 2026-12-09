package murach.data;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.StringTokenizer;

import murach.business.Product;

public class ProductIO {

    public static Product getProduct(String code, String filepath) {
        if (code == null || filepath == null) {
            return null;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return null;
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
                String productCode = t.nextToken().trim();
                if (code.equalsIgnoreCase(productCode)) {
                    String description = t.nextToken().trim();
                    double price = Double.parseDouble(t.nextToken().trim());
                    return new Product(productCode, description, price);
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("ProductIO.getProduct error: " + e.getMessage());
        }
        return null;
    }

    public static ArrayList<Product> getProducts(String filepath) {
        ArrayList<Product> products = new ArrayList<>();
        if (filepath == null) {
            return products;
        }
        File file = new File(filepath);
        if (!file.exists()) {
            return products;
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
                String code = t.nextToken().trim();
                String description = t.nextToken().trim();
                double price = Double.parseDouble(t.nextToken().trim());
                products.add(new Product(code, description, price));
            }
        } catch (IOException | NumberFormatException e) {
            System.err.println("ProductIO.getProducts error: " + e.getMessage());
        }
        return products;
    }
}
