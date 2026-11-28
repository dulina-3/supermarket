import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Store {

    private final String dbUrl;
    private final Scanner scanner;

    public Store(String dbPath, Scanner scanner) {
        this.dbUrl = "jdbc:sqlite:" + dbPath;
        this.scanner = scanner;
        initTable();
    }

    private void initTable() {
        String sql = "CREATE TABLE IF NOT EXISTS products (" +
                "productId TEXT PRIMARY KEY, " +
                "productName TEXT NOT NULL, " +
                "amount INTEGER NOT NULL, " +
                "price REAL NOT NULL)";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        } catch (SQLException e) {
            System.err.println("❌ Init table failed: " + e.getMessage());
        }
    }

    /** Prompt user via Scanner, then insert into SQLite. */
    public void addProduct() {
        if (scanner == null) {
            throw new IllegalStateException("No Scanner provided.");
        }
        System.out.print("Enter Product ID   : ");
        String productId = scanner.nextLine();
        System.out.print("Enter Product Name : ");
        String productName = scanner.nextLine();
        System.out.print("Enter Amount       : ");
        int amount = Integer.parseInt(scanner.nextLine());
        System.out.print("Enter Price        : ");
        double price = Double.parseDouble(scanner.nextLine());

        addProduct(new Products(productId, productName, amount, price));
    }

    /** Insert a Products object directly. */
    public void addProduct(Products p) {
        String sql = "INSERT INTO products(productId, productName, amount, price) VALUES(?,?,?,?)";
        try (Connection conn = DriverManager.getConnection(dbUrl);
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, p.getProductId());
            ps.setString(2, p.getProductname());
            ps.setInt(3, p.getAmount());
            ps.setDouble(4, p.getPrice());
            ps.executeUpdate();
            System.out.println("✅ Product saved to SQLite: " + p.getProductname());
        } catch (SQLException e) {
            System.err.println("❌ Insert failed: " + e.getMessage());
        }
    }
}